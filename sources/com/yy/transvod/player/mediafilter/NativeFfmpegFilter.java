package com.yy.transvod.player.mediafilter;

import android.os.Message;
import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AudioSendStamp;
import com.yy.transvod.player.core.MediaStampBuffer;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.mediacodec.NativeFfmpeg;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
abstract class NativeFfmpegFilter extends CodecFilter {
    protected NativeFfmpeg mCodec;
    protected TreeMap<String, Object> mFFAVFrameInfoMap;
    protected ByteBuffer mInputBuffer;
    protected boolean mIsCodecAvailable;
    protected MediaStampBuffer mMediaCapStampBuffer;
    protected ByteBuffer mOutputBuffer;
    protected int mOutputBufferCapacity;
    protected int mPlayTaskID;
    protected TreeMap<Integer, Object> mSideDataMap;
    private long mStartDecodeTimeMs;
    private final String tag;

    NativeFfmpegFilter() {
        this.tag = NativeFfmpegFilter.class.getSimpleName();
        this.mCodec = new NativeFfmpeg();
        this.mPlayTaskID = 0;
        this.mInputBuffer = null;
        this.mOutputBuffer = null;
        this.mSideDataMap = new TreeMap();
        this.mFFAVFrameInfoMap = new TreeMap();
        this.mOutputBufferCapacity = 0;
        this.mIsCodecAvailable = false;
        this.mMediaCapStampBuffer = new MediaStampBuffer(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    private int ffmpegProcessInput(MediaSample r15) {
        if (r15 == null) goto L50;
        AVframe r1 = r15.avFrame;
        if (r1 == null) goto L50;
        MediaInfo r2 = r15.info;
        if (r2 == null) goto L50;
        if (r1.idx != r1.endSeq) goto L13;
        this.mThread.sendEmptyMessage(AdError.CACHE_ERROR_CODE);
        freeSample(r15);
        return -1;
    L13:
        ByteBuffer r3 = this.mInputBuffer;
        if (r3 != null) goto L16;
    L49:
        return -1;
    L16:
        if (r2.data == null) goto L49;
        int r4 = r1.playTaskID;
        int r5 = this.mPlayTaskID;
        if (r4 <= r5) goto L22;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d > mPlayTaskID %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mPlayTaskID)}));
        freeSample(r15);
        return 0;
    L22:
        if (r4 >= r5) goto L25;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d < mPlayTaskID %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mPlayTaskID)}));
        freeSample(r15);
        return -1;
    L25:
        r3.clear();
        if (this.mInputBuffer.capacity() < r15.info.data.capacity()) goto L46;
        if (r15.info.isVideo() == false) goto L40;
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
        ByteBuffer r6 = this.mInputBuffer;
    L41:
        r6.flip();
        addToMediaSampleTreeMap(r15.pts, r15);
        this.mStartDecodeTimeMs = System.currentTimeMillis();
        int r7 = this.mCodec.send_packet(this.mInputBuffer, r15.keyFrame, r15.avFrame.spsPps, r15.pts, r15.dts);
        if (r7 >= 0) goto L46;
        TLog.error(this, "mCodec.send_packet() failed :" + r7 + " sample info : keyFrame = " + r15.keyFrame + " pts " + r15.pts);
        errorReport(51);
        return -1;
    L40:
        r6 = this.mInputBuffer.put(r15.info.data);
    L46:
        if (r15.isAudio == false) goto L48;
        this.mMediaCapStampBuffer.push(r15.capStamp);
    L48:
        return 1;
    L50:
        freeSample(r15);
        return -1;
    }

    private int ffmpegProcessOutput() {
        ByteBuffer r0 = this.mOutputBuffer;
        if (r0 == null) goto L46;
        r0.clear();
        this.mSideDataMap.clear();
        this.mFFAVFrameInfoMap.clear();
        if (this.mCodec.receive_frame(this.mOutputBuffer, this.mSideDataMap, this.mFFAVFrameInfoMap) <= 0) goto L46;
        Object r1 = this.mFFAVFrameInfoMap.get("pts");
        if (r1 != null) goto L9;
        return -1;
    L9:
        MediaSample r2 = pollOutputMediaSample(((Long) r1).longValue());
        if (r2 != null) goto L12;
        return -1;
    L12:
        TransVodStatistic.plant(r2, 6);
        long r3 = r2.afterDecodeTick;
        r2.beforeDecodeTick = r3 - (r3 - this.mStartDecodeTimeMs);
        if (TLog.isDebug() == true) goto L15;
    L17:
        r2.info.copy(this.mMediaInfo);
        r2.info.data = this.mOutputBuffer;
        this.mOutputFrameCount++;
        QualityMonitor r4 = this.mQualityMonitor.get();
        if (r2.isAudio == true) goto L21;
        if (r4 == null) goto L24;
        r4.addReceiveVideoDataSizeInCycle((int) r2.avFrame.length);
    L24:
        if (r2.isAudio == true) goto L32;
        long r5 = System.currentTimeMillis();
        long r6 = r5 - this.mVideoFpsStaticsTimeStart;
        if (r6 < 5000) goto L30;
        float r8 = this.mOutputFrameCount / (r6 / 1000.0f);
        this.mVideoFpsStaticsTimeStart = r5;
        this.mOutputFrameCount = 0;
        TLog.info(this, "NativeFfmpegFilter decode fps = " + r8);
        if (r4 == null) goto L30;
        r4.setDecodeFps(r8);
    L30:
        MediaInfo r7 = this.mMediaInfo;
        r2.decodeInWidth = r7.planeWidth;
        r2.decodeInHeight = r7.planeHeight;
        TransVodStatistic.plant(r2, 0, 2);
    L32:
        if (r2.isAudio == false) goto L41;
        r2.mAudioExtraInfoList = NativeFfmpeg.fetchMixAudioExtraInfo(this.mSideDataMap);
        ArrayList<Long> r9 = NativeFfmpeg.fetchSendStamp(this.mSideDataMap);
        if (r9 == null) goto L41;
        if (r9.isEmpty() == true) goto L41;
        r2.mSendStampsList = new ArrayList();
        Iterator<Long> r10 = r9.iterator();
    L39:
        if (r10.hasNext() == false) goto L41;
        r2.mSendStampsList.add(new AudioSendStamp(this.mMediaCapStampBuffer.pop(), r10.next().longValue()));
    L41:
        processAVExtraInfo(r2);
        TransVodStatistic.plant(r2, 6);
        IMediaFilter r11 = this.mDownStream;
        if (r11 == null) goto L48;
        r11.processMediaSample(r2);
        return 1;
    L48:
        return 1;
    L21:
        if (r4 == null) goto L24;
        r4.addReceiveAudioDataSizeInCycle((int) r2.avFrame.length);
        goto L24
    L15:
        if (r2.isAudio == true) goto L17;
        TLog.traceLog(this, "[trace-decode-time]", "avc ffmpegProcessOutput : diffDecodeTick = " + (r2.afterDecodeTick - r2.beforeDecodeTick));
    L46:
        return 0;
    }

    private void stopCodec() {
        TLog.info(this, "NativeFfmpegFilter.stopCodec enter.");
        this.mCodec.destroy();
        this.mInputBuffer = null;
        this.mOutputBuffer = null;
        this.mOutputBufferCapacity = 0;
        releaseInputQueue();
        releaseOutputQueue();
        releaseMediaSampleMap();
        this.mMediaInfo.reset();
        VideoGopFilter r0 = this.mVideoGopFilter;
        if (r0 == null) goto L5;
        r0.flush();
    L5:
        TLog.info(this, "NativeFfmpegFilter.stopCodec leave.");
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleEndOfStream() {
        this.mStartDecodeTimeMs = System.currentTimeMillis();
        this.mCodec.send_packet(null, false, null, 0, 0);
    L4:
        if (ffmpegProcessOutput() == 1) goto L4;
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void handleMessage(Message r3) {
        if (r3.what == 1002) goto L5;
        super.handleMessage(r3);
        return;
    L5:
        stopCodec();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public int internalProcessInput(MediaSample r3) {
        int r0 = ffmpegProcessInput(r3);
        this.mInputQueue.remove(r3);
        if (r0 != 1) goto L5;
        ffmpegProcessOutput();
    L5:
        return r0;
    }
}
