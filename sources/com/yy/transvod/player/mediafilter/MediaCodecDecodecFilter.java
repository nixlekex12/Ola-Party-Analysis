package com.yy.transvod.player.mediafilter;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import android.view.Surface;
import com.facebook.ads.AdError;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaConst;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(16)
abstract class MediaCodecDecodecFilter extends CodecFilter {
    private int failedCount;
    private long lastPts;
    protected MediaCodec.BufferInfo mBufferInfo;
    protected MediaCodec mCodec;
    protected ByteBuffer[] mCodecInputBuffers;
    protected ByteBuffer[] mCodecOutputBuffers;
    protected boolean mIsHDRStream;
    private long mLastDts;
    protected int mPlayTaskID;
    private final String tag;

    MediaCodecDecodecFilter() {
        this.tag = MediaCodecDecodecFilter.class.getSimpleName();
        this.mIsHDRStream = false;
        this.mPlayTaskID = 0;
        this.mCodec = null;
        this.mBufferInfo = null;
        this.mCodecInputBuffers = null;
        this.mCodecOutputBuffers = null;
        this.failedCount = 0;
        this.lastPts = 0;
        this.mLastDts = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3 */
    private int mediaCodecProcessInput(MediaSample r19) {
        boolean r2 = !r19.isAudio;
        if (r2 == true) goto L5;
    L12:
        MediaInfo r6 = r19.info;
        int r7 = r6.type;
        if (r7 != 11) goto L16;
        long r8 = 4;
    L15:
        TransVodStatistic.plant(r19, 0, r8);
    L18:
        boolean r9 = r19.keyFrame;
        AVframe r10 = r19.avFrame;
        long r11 = r10.idx;
        ?? r12 = r9;
        if (r11 != r10.endSeq) goto L21;
        TLog.info(this, String.format(Locale.ENGLISH, "mediaCodecProcessInput : mCodec.flush() idx=%d endSeq=%d", new Object[]{Long.valueOf(r11), Long.valueOf(r19.avFrame.endSeq)}));
        int r13 = (r9 ? 1 : 0) | 4;
        this.mThread.sendEmptyMessage(AdError.CACHE_ERROR_CODE);
        r12 = r13;
    L21:
        ?? r17 = r12;
        if (r2 == false) goto L34;
        this.mVideoGopFilter.pushSample(r19);
        if (this.mDisableVideoDecode == false) goto L28;
        TransVodStatistic.plant(r19, 10);
        statisticReport(r19, true);
        return -7;
    L28:
        if (this.mResumeVideoDecode == false) goto L34;
        this.mResumeVideoDecode = false;
        if (this.mVideoGopFilter.fastDecodeTo(r19.dts) == true) goto L34;
        StringBuilder r3 = new StringBuilder();
        r3.append("resumeVideoDecode : fastDecodeTo error ");
        r3.append(r19.dts);
    L32:
        handleHWDecoderSwitch(r3.toString());
        return -5;
    L34:
        ByteBuffer r14 = r6.data;
        if (r14 == null) goto L37;
        int r15 = r14.remaining();
    L73:
        int r16 = this.mCodec.dequeueInputBuffer(50000);     // Catch: IllegalStateException -> L71
        if (r16 < 0) goto L62;
        ByteBuffer r18 = this.mCodecInputBuffers[r16];
        r18.clear();
        if (r15 <= 0) goto L57;
        if (r2 == false) goto L45;
        MediaUtils.avccToAnnexbCopy(r6.data, r18);
    L47:
        if (TLog.isDebug() == false) goto L49;
        TLog.traceLog(this, "[trace-pts]", "meidacodec queueInputBuffer, pts = " + r19.pts + " dts = " + r19.dts);
    L49:
        this.mCodec.queueInputBuffer(r16, 0, r15, r19.pts * 1000, r17 == true ? 1 : 0);
        addToMediaSampleTreeMap(r19.pts, r19);
        long r4 = this.lastPts;
        if (r4 == 0) goto L54;
        if (Math.abs(r19.pts - r4) <= 1000) goto L54;
    L55:
        TLog.info(this, String.format(Locale.getDefault(), "decodeInput pts[%1$d] lastPts[%2$d] diff[%3$d]", new Object[]{Long.valueOf(r19.pts), Long.valueOf(this.lastPts), Long.valueOf(r19.pts - this.lastPts)}));
    L56:
        this.lastPts = r19.pts;
        this.mLastDts = r19.dts;
        this.failedCount = 0;
    L60:
        return 0;
    L54:
        if (this.lastPts != r19.pts) goto L56;
    L45:
        r6.data.mark();
        r18.put(r6.data);
        r6.data.reset();
        goto L47
    L57:
        AVframe r5 = r19.avFrame;
        if (r5.idx != r5.endSeq) goto L60;
        this.mCodec.queueInputBuffer(r16, 0, 0, r19.pts * 1000, r17 == true ? 1 : 0);
        addToMediaSampleTreeMap(r19.pts, r19);
        goto L60
    L62:
        if (this.failedCount >= 10) goto L64;
        TLog.error(this, String.format(Locale.getDefault(), "decodeInput failed result[%1$d] frameType[%2$s] lastPts[%3$d] pts[%4$d]", new Object[]{Integer.valueOf(r16), MediaConst.FRAME_TYPE_TEXT[this.mMediaInfo.type], Long.valueOf(this.lastPts), Long.valueOf(r19.pts)}));
    L64:
        int r20 = this.failedCount + 1;
        this.failedCount = r20;
        if (r20 > 24) goto L67;
        return -6;
    L67:
        if (r19.isAudio == true) goto L76;
        handleHWDecoderSwitch("dequeueInputBuffer failedCount > 24");
        return -6;
    L76:
        return -6;
    L71:
        e = move-exception;
        r3 = new StringBuilder();
        r3.append("dequeueInputBuffer ");
        r3.append(e.toString());
        goto L32
    L37:
        r15 = 0;
        goto L73
    L16:
        if (r7 != 10) goto L18;
        r8 = 1;
        goto L15
    L5:
        if (r19.keyFrame == false) goto L12;
        this.mIsHDRStream = r19.avFrame.isHdrStream;
        if (isExtraDataChange(r19) == false) goto L9;
        TLog.info(this, "reCreateDecoder mOutputQueue.size = " + this.mOutputQueue.size() + " isHdrStream = " + r19.avFrame.isHdrStream);
        MediaFormat r21 = createVideoMediaFormat(r19);
        setDirectRenderToSurface(r19.avFrame.isHdrStream);
        handleCreateDecoder(r21, r19.avFrame.playTaskID);
        this.mOutputQueue.clear();
        goto L12
    L9:
        long r22 = r19.dts;
        if (r22 >= this.mLastDts) goto L12;
        TLog.info(this, String.format(Locale.ENGLISH, "mediaCodecProcessInput : mCodec.flush() dts=%d mLastDts=%d", new Object[]{Long.valueOf(r22), Long.valueOf(this.mLastDts)}));
        this.mCodec.flush();
        goto L12
    }

    protected void addToOutputQueue(MediaSample r2) {
        this.mOutputQueue.add(r2);
    }

    protected final MediaCodec createDecoder(Surface r6, MediaFormat r7) {
        String r0 = r7.getString("mime");
        MediaCodec r2 = MediaCodec.createDecoderByType(r0);     // Catch: Exception -> L5
        r2.configure(r7, r6, null, 0);     // Catch: Exception -> L5
        r2.start();     // Catch: Exception -> L5
        this.mCodecInputBuffers = r2.getInputBuffers();     // Catch: Exception -> L5
        this.mCodecOutputBuffers = r2.getOutputBuffers();     // Catch: Exception -> L5
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Exception -> L5
        TLog.info(this, String.format("createDecoderByType(%s) = %s", new Object[]{r0, r2.getName()}));     // Catch: Exception -> L5
        return r2;
    L5:
        e = move-exception;
        e.printStackTrace();
        errorReport(50);
        TLog.info(this, "createDecoder failed mine " + r0 + " e = " + e.getMessage());
        return null;
    }

    protected MediaSample getFromOutputQueue(long r1) {
        return this.mOutputQueue.poll();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleEndOfStream() {
        if (this.mCodec != null) goto L5;
        return;
    L5:
        if (this.mOutputQueue.isEmpty() == true) goto L14;
        int r0 = this.mOutputQueue.size();
        mediaCodecProcessOutput(null, 0);
        if (r0 <= 1) goto L15;
        int r1 = this.mController.getVideoFrameRate();
        if (r1 != 0) goto L11;
        r1 = 25;
    L11:
        this.mThread.sendEmptyMessageDelayed(AdError.CACHE_ERROR_CODE, 1000 / r1);
        return;
    L15:
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleFlushDecoder() {
        MediaCodec r0 = this.mCodec;
        if (r0 == null) goto L6;
        r0.flush();
        releaseMediaSamples();
        return;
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
    public int internalProcessInput(MediaSample r9) {
        if (this.mCodec != null) goto L6;
        this.mInputQueue.remove(r9);
        freeSample(r9);
        return -3;
    L6:
        AVframe r0 = r9.avFrame;
        int r2 = 1;
        if (r0 == null) goto L13;
        int r4 = r0.playTaskID;
        if (r4 <= this.mPlayTaskID) goto L13;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d > mPlayTaskID %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mPlayTaskID)}));
        this.mInputQueue.remove(r9);
        freeSample(r9);
        return 0;
    L13:
        if (r0 == null) goto L41;
        int r1 = r0.playTaskID;
        if (r1 >= this.mPlayTaskID) goto L41;
        TLog.error(this, String.format("sample.avFrame.playTaskID: %d < mPlayTaskID %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(this.mPlayTaskID)}));
        this.mInputQueue.remove(r9);
        freeSample(r9);
        return -1;
    L41:
        long r5 = System.currentTimeMillis();     // Catch: Exception -> L38
        int r3 = mediaCodecProcessInput(r9);     // Catch: Exception -> L38
        if (r3 != (-7)) goto L24;
        this.mInputQueue.remove(r9);     // Catch: Exception -> L38
        freeSample(r9);     // Catch: Exception -> L38
        return -1;
    L24:
        if (r3 != 0) goto L26;
        this.mInputQueue.remove(r9);     // Catch: Exception -> L38
    L28:
        if (r3 != 0) goto L31;
    L36:
        mediaCodecProcessOutput(r9, r5);     // Catch: Exception -> L38
        return r2;
    L31:
        if (r3 != (-6)) goto L33;
    L32:
        r2 = -1;
        goto L36
    L33:
        if (r3 == (-5)) goto L32;
        r2 = -2;
        goto L36
    L26:
        if (r3 != (-5)) goto L28;
        this.mInputQueue.remove(r9);     // Catch: Exception -> L38
        freeSample(r9);     // Catch: Exception -> L38
    L38:
        e = move-exception;
        TLog.error(this, "internalProcessInput error:" + e);
        errorReport(51);
        handleDecoderError();
        return -2;
    }

    public abstract int mediaCodecProcessOutput(MediaSample r1, long r2);

    protected void setDirectRenderToSurface(boolean r1) {
    }

    public void stopCodec() {
        this.lastPts = 0;
        this.mLastDts = -1;
        this.failedCount = 0;
        TLog.info(this, "MediaCodecFilter.stopCodec enter.");
        MediaCodec r3 = this.mCodec;     // Catch: Throwable -> L9 Exception -> L11
        if (r3 == null) goto L6;
        r3.stop();     // Catch: Throwable -> L9 Exception -> L11
        this.mCodec.release();     // Catch: Throwable -> L9 Exception -> L11
        this.mCodec = null;     // Catch: Throwable -> L9 Exception -> L11
    L6:
        MediaCodec r4 = this.mCodec;
        if (r4 == null) goto L16;
    L8:
        r4.release();
        this.mCodec = null;
    L16:
        this.mBufferInfo = null;
        this.mCodecInputBuffers = null;
        this.mCodecOutputBuffers = null;
        this.mOutputFrameCount = 0;
        this.mVideoFpsStaticsTimeStart = 0;
        releaseInputQueue();
        releaseOutputQueue();
        releaseMediaSampleMap();
        TLog.info(this, "MediaCodecFilter.stopCodec leave.");
        return;
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L9
        errorReport(52);     // Catch: Throwable -> L9
        r4 = this.mCodec;
        if (r4 == null) goto L16;
    L9:
        th = move-exception;
        MediaCodec r1 = this.mCodec;
        if (r1 == null) goto L21;
        r1.release();
        this.mCodec = null;
    L21:
        throw th;
    }
}
