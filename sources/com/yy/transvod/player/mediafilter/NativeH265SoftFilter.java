package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import android.os.Message;
import com.facebook.ads.AdError;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.opengles.IVideoRender;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
abstract class NativeH265SoftFilter extends CodecFilter {
    protected final TreeMap<String, Object> mFrameInfoMap;
    protected ByteBuffer mInputBuffer;
    protected boolean mIsCodecAvailable;
    protected ByteBuffer mOutputBuffer;
    protected int mOutputBufferCapacity;
    protected int mPlayTaskID;
    private long mStartDecodeTimeMs;

    NativeH265SoftFilter(IVideoRender r2, QualityMonitor r3) {
        this.mFrameInfoMap = new TreeMap();
        this.mThread.setPriority(-16);
        this.mQualityMonitor = new WeakReference(r3);
    }

    private int onProcessInput(MediaSample r15) {
        if (r15 == null) goto L48;
        AVframe r1 = r15.avFrame;
        if (r1 == null) goto L48;
        MediaInfo r2 = r15.info;
        if (r2 == null) goto L48;
        if (r1.idx != r1.endSeq) goto L13;
        this.mThread.sendEmptyMessage(AdError.CACHE_ERROR_CODE);
        freeSample(r15);
        return -1;
    L13:
        ByteBuffer r3 = this.mInputBuffer;
        if (r3 != null) goto L16;
    L47:
        return -1;
    L16:
        if (this.mOutputBuffer == null) goto L47;
        if (r2.data == null) goto L47;
        int r4 = r1.playTaskID;
        int r5 = this.mPlayTaskID;
        if (r4 <= r5) goto L24;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d > mPlayTaskID %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mPlayTaskID)}));
        freeSample(r15);
        return 0;
    L24:
        if (r4 >= r5) goto L27;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d < mPlayTaskID %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mPlayTaskID)}));
        freeSample(r15);
        return -1;
    L27:
        r3.clear();
        this.mOutputBuffer.clear();
        if (this.mInputBuffer.capacity() < r15.info.data.capacity()) goto L46;
        this.mVideoGopFilter.pushSample(r15);
        if (this.mDisableVideoDecode == false) goto L34;
        TransVodStatistic.plant(r15, 10);
        statisticReport(r15, true);
        return -7;
    L34:
        if (this.mResumeVideoDecode == false) goto L39;
        this.mResumeVideoDecode = false;
        if (this.mVideoGopFilter.fastDecodeTo(r15.dts) == true) goto L39;
        TLog.error(this, "resumeVideoDecode : fastDecodeTo error " + r15.dts);
        return -2;
    L39:
        MediaUtils.avccToAnnexbCopy(r15.info.data, this.mInputBuffer);
        this.mInputBuffer.flip();
        ByteBuffer r6 = null;
        if (r15.keyFrame == false) goto L42;
        r6 = ByteBuffer.allocateDirect(r15.avFrame.spsPps.length);
        r6.put(r15.avFrame.spsPps);
        r6.flip();
    L42:
        addToMediaSampleTreeMap(r15.pts, r15);
        this.mFrameInfoMap.clear();
        this.mStartDecodeTimeMs = System.currentTimeMillis();
        int r7 = nativeDecode(this.mInputBuffer, r15.keyFrame, r6, r15.pts, this.mOutputBuffer, this.mFrameInfoMap);
        if (r7 >= 0) goto L46;
        TLog.error(this, "ittiam decode error.maybe : " + r7 + " sample info : keyFrame = " + r15.keyFrame + " pts " + r15.pts + " mOutputBuffer.size = " + this.mOutputBuffer.capacity());
        return -1;
    L46:
        return 1;
    L48:
        freeSample(r15);
        return -1;
    }

    private int onProcessOutput() {
        Object r0 = this.mFrameInfoMap.get("pts");
        if (r0 != null) goto L5;
        return -1;
    L5:
        MediaSample r1 = pollOutputMediaSample(((Long) r0).longValue());
        if (r1 != null) goto L8;
        return -1;
    L8:
        TransVodStatistic.plant(r1, 6);
        long r2 = r1.afterDecodeTick;
        r1.beforeDecodeTick = r2 - (r2 - this.mStartDecodeTimeMs);
        if (TLog.isDebug() == false) goto L11;
        TLog.traceLog(this, "[trace-decode-time]", "hevc ittiamProcessOutput : diffDecodeTick = " + (r1.afterDecodeTick - r1.beforeDecodeTick));
    L11:
        r1.info.copy(this.mMediaInfo);
        r1.info.data = this.mOutputBuffer;
        this.mOutputFrameCount++;
        long r3 = System.currentTimeMillis();
        long r4 = r3 - this.mVideoFpsStaticsTimeStart;
        if (r4 < 5000) goto L16;
        float r5 = this.mOutputFrameCount / (r4 / 1000.0f);
        this.mVideoFpsStaticsTimeStart = r3;
        this.mOutputFrameCount = 0;
        TLog.info(this, "NativeIttiamFilter decode fps = " + r5);
        QualityMonitor r6 = this.mQualityMonitor.get();
        if (r6 == null) goto L16;
        r6.setDecodeFps(r5);
    L16:
        QualityMonitor r7 = this.mQualityMonitor.get();
        if (r7 == null) goto L19;
        r7.addReceiveVideoDataSizeInCycle((int) r1.avFrame.length);
    L19:
        MediaInfo r8 = this.mMediaInfo;
        r1.decodeInWidth = r8.planeWidth;
        r1.decodeInHeight = r8.planeHeight;
        TransVodStatistic.plant(r1, 0, 3);
        processAVExtraInfo(r1);
        this.mDownStream.processMediaSample(r1);
        return 1;
    }

    private void stopCodec() {
        TLog.info(this, "NativeIttiamFilter.stopCodec enter.");
        nativeDestroy();
        ByteBuffer r0 = this.mOutputBuffer;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        ByteBuffer r1 = this.mInputBuffer;
        if (r1 == null) goto L8;
        r1.clear();
    L8:
        this.mInputBuffer = null;
        this.mOutputBuffer = null;
        this.mOutputBufferCapacity = 0;
        releaseInputQueue();
        releaseOutputQueue();
        releaseMediaSampleMap();
        this.mMediaInfo.reset();
        this.mVideoGopFilter.flush();
        TLog.info(this, "NativeIttiamFilter.stopCodec leave.");
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleCreateDecoder(MediaFormat r3, int r4) {
        this.mPlayTaskID = r4;
        String r5 = r3.getString("mime");
        if (r5.compareTo("video/hevc") != 0) goto L5;
        int r0 = 7;
    L7:
        if (nativeCreate(r0, r3) != 0) goto L9;
        this.mIsCodecAvailable = true;
    L10:
        onFormatChanged(MediaInfo.alloc(2, r3.getInteger("width"), r3.getInteger("height")));
        return;
    L9:
        errorReport(50);
        TLog.info(this, "createDecoder failed mine: " + r5);
        goto L10
    L5:
        r0 = 0;
        goto L7
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleEndOfStream() {
        this.mStartDecodeTimeMs = System.currentTimeMillis();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void handleMessage(Message r3) {
        if (r3.what != 1002) goto L5;
        stopCodec();
        return;
    L5:
        super.handleMessage(r3);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public int internalProcessInput(MediaSample r3) {
        int r0 = onProcessInput(r3);
        this.mInputQueue.remove(r3);
        if (r0 != 1) goto L5;
        onProcessOutput();
    L5:
        return r0;
    }

    abstract int nativeCreate(int r1, MediaFormat r2);

    abstract int nativeDecode(ByteBuffer r1, boolean r2, ByteBuffer r3, long r4, ByteBuffer r6, TreeMap<String, Object> r7);

    abstract void nativeDestroy();

    public void onFormatChanged(MediaInfo r5) {
        TLog.error(this, "onSizeChanged :" + r5.toString());
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.mMediaInfo.isChanged(r5) == false) goto L9;
        MediaInfo r0 = this.mMediaInfo;     // Catch: Throwable -> L19
        checkVideoSizeChanged(r0.width, r0.height, r5);     // Catch: Throwable -> L19
        this.mMediaInfo.copy(r5);     // Catch: Throwable -> L19
        IMediaFilter r6 = this.mDownStream;     // Catch: Throwable -> L19
        if (r6 == null) goto L9;
        r6.config("updateMediaInfo", this.mMediaInfo, this.mPlayTaskID, false);     // Catch: Throwable -> L19
    L9:
        ByteBuffer r7 = this.mInputBuffer;     // Catch: Throwable -> L19
        if (r7 != null) goto L12;
    L13:
        this.mInputBuffer = ByteBuffer.allocateDirect(this.mMediaInfo.planeSize);     // Catch: Throwable -> L19
    L14:
        int r8 = ((((int) MediaUtils.roundup(this.mMediaInfo.planeWidth, 16)) * ((int) MediaUtils.roundup(this.mMediaInfo.planeHeight, 16))) * 3) >> 1;     // Catch: Throwable -> L19
        if (r8 <= this.mOutputBufferCapacity) goto L17;
        this.mOutputBufferCapacity = r8;     // Catch: Throwable -> L19
        this.mOutputBuffer = ByteBuffer.allocateDirect(r8);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L12:
        if (r7.capacity() >= this.mMediaInfo.planeSize) goto L14;
        goto L13
    }
}
