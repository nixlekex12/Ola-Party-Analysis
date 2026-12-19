package com.ycloud.mediacodec;

import android.annotation.TargetApi;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ycloud.gpuimagefilter.utils.b;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractMediaCodecDecoder {
    protected MediaCodec.BufferInfo mBufferInfo;
    protected AtomicReference<Callback> mCallbacker;
    private LinkedHashMap<Integer, RectF> mClipRects;
    protected int mCodecBufferCnt;
    protected ByteBuffer[] mCodecInputBuffers;
    protected ByteBuffer[] mCodecOutputBuffers;
    protected Surface mDecoderSurface;
    boolean mFirstFrame;
    protected int mInputFrameCnt;
    protected boolean mIsInited;
    protected int mLogCounter;
    protected MediaCodec mMediaCodec;
    protected MediaFormat mMediaFomart;
    protected int mOutputBufferLimit;
    private int mOutputBufferTimeOutCount;
    protected int mOutputConsumeCnt;
    protected boolean mOutputEndOfStream;
    protected int mOutputFrameCnt;
    protected int mOutputProduceCnt;
    protected int mQueueInputBufferTimeoutCnt;

    public interface Callback {
        void onClipRectUpdate(float r1, float r2, float r3, float r4, long r5);

        void onEndOfInputStream();

        void onError(int r1, String r2);

        void onFormatChanged(MediaFormat r1);

        void onOutputBuffer(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, MediaFormat r5);

        void onOutputSurface(MediaFormat r1, long r2);
    }

    public AbstractMediaCodecDecoder() {
        this.mCallbacker = new AtomicReference(null);
        this.mOutputFrameCnt = 0;
        this.mInputFrameCnt = 0;
        this.mCodecBufferCnt = 0;
        this.mOutputProduceCnt = 0;
        this.mOutputConsumeCnt = 0;
        this.mOutputBufferLimit = 1;
        this.mQueueInputBufferTimeoutCnt = 0;
        this.mIsInited = false;
        this.mLogCounter = 0;
        this.mClipRects = new LinkedHashMap();
        this.mOutputBufferTimeOutCount = 0;
        this.mFirstFrame = true;
    }

    protected boolean checkOutputBufferLimit() {
        if ((this.mOutputProduceCnt - this.mOutputConsumeCnt) >= this.mOutputBufferLimit) goto L5;
        return true;
    L5:
        return false;
    }

    public void decodeMediaSample(YYMediaSample r1) {
        doDecodeMediaSample(r1);
    }

    @TargetApi(16)
    protected VideoDecodeResultType doDecodeMediaSample(YYMediaSample r15) {
        int r4 = this.mMediaCodec.dequeueInputBuffer(5000);     // Catch: Throwable -> L32
        if (r4 < 0) goto L30;
        ByteBuffer r1 = this.mCodecInputBuffers[r4];     // Catch: Throwable -> L32
        r1.clear();     // Catch: Throwable -> L32
        if (r15.mEndOfStream == true) goto L7;
        r1.put(r15.mDataByteBuffer);     // Catch: Throwable -> L32
        int r2 = r15.mBufferSize;     // Catch: Throwable -> L32
        this.mInputFrameCnt++;     // Catch: Throwable -> L32
        int r6 = r2;
    L9:
        if (r15.mVideoChangedType != 0) goto L21;
        Callback r7 = this.mCallbacker.get();     // Catch: Throwable -> L32
        if (r7 == null) goto L21;
        boolean r3 = this.mFirstFrame;     // Catch: Throwable -> L32
        if (r3 == false) goto L19;
        float r8 = r15.mClipInputBottom;     // Catch: Throwable -> L32
        float r9 = r15.mClipInputLeft;     // Catch: Throwable -> L32
        float r10 = r15.mClipInputTop;     // Catch: Throwable -> L32
        float r11 = r15.mClipInputRight;     // Catch: Throwable -> L32
        if (r3 == false) goto L17;
        long r5 = 0;
    L18:
        r7.onClipRectUpdate(r8, r9, r10, r11, r5);     // Catch: Throwable -> L32
        goto L19
    L17:
        r5 = r15.mYYPtsMillions;     // Catch: Throwable -> L32
    L19:
        this.mFirstFrame = false;     // Catch: Throwable -> L32
        this.mClipRects.put(Integer.valueOf((int) r15.mYYPtsMillions), new RectF(r15.mClipInputLeft, r15.mClipInputTop, r15.mClipInputRight, r15.mClipInputBottom));     // Catch: Throwable -> L32
    L21:
        if (r15.mVideoChangedType != 1) goto L24;
        this.mMediaCodec.queueInputBuffer(r4, 0, r15.mBufferSize, 0, 2);     // Catch: Throwable -> L32
        this.mClipRects.put(Integer.valueOf((int) r15.mYYPtsMillions), new RectF(r15.mClipInputLeft, r15.mClipInputTop, r15.mClipInputRight, r15.mClipInputBottom));     // Catch: Throwable -> L32
        return VideoDecodeResultType.DECODE_RESULT_SUCCESS;
    L24:
        MediaCodec r0 = this.mMediaCodec;     // Catch: Throwable -> L32
        long r12 = r15.mAndoridPtsNanos / 1000;     // Catch: Throwable -> L32
        if (r15.mEndOfStream == false) goto L27;
        int r13 = 4;
    L28:
        r0.queueInputBuffer(r4, 0, r6, r12, r13);     // Catch: Throwable -> L32
        return VideoDecodeResultType.DECODE_RESULT_SUCCESS;
    L27:
        r13 = 0;
        goto L28
    L7:
        r6 = 0;
        goto L9
    L30:
        this.mQueueInputBufferTimeoutCnt++;     // Catch: Throwable -> L32
        return VideoDecodeResultType.DECODE_RESULT_PENDING;
    L32:
        th = move-exception;
        int r14 = this.mLogCounter;
        this.mLogCounter = r14 + 1;
        if ((r14 % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L37;
        onError(-4, "mediacodec.dequeueInputBuffer error: " + th.toString());
        c.e(this, "[exception] doDecodeMediaSample: " + th.toString());
    L37:
        return VideoDecodeResultType.DECODE_RESULT_FAILED;
    }

    @TargetApi(16)
    protected void doDrainOutput(long r12) {
        if (checkOutputBufferLimit() == true) goto L57;
        c.b(this, "[decoder] AbstractMediaCodecDecoder outputBuffer limit, so don't drain output!!");
        return;
    L57:
        int r13 = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, r12);     // Catch: Exception -> L54
        if (r13 < 0) goto L23;
        ByteBuffer r1 = this.mCodecOutputBuffers[r13];     // Catch: Exception -> L54
        if (r1 == null) goto L13;
        int r2 = r1.remaining();     // Catch: Exception -> L54
        MediaCodec.BufferInfo r3 = this.mBufferInfo;     // Catch: Exception -> L54
        if (r2 == r3.size) goto L13;
        Buffer r4 = r1.position(r3.offset);     // Catch: Exception -> L54
        MediaCodec.BufferInfo r5 = this.mBufferInfo;     // Catch: Exception -> L54
        r4.limit(r5.offset + r5.size);     // Catch: Exception -> L54
    L13:
        this.mOutputFrameCnt++;     // Catch: Exception -> L54
        this.mOutputProduceCnt++;     // Catch: Exception -> L54
        if (this.mDecoderSurface != null) goto L16;
        processOutputBuffer(r1, this.mBufferInfo);     // Catch: Exception -> L54
    L18:
        if ((this.mBufferInfo.flags & 4) == 0) goto L22;
        Callback r14 = this.mCallbacker.get();     // Catch: Exception -> L54
        if (r14 == null) goto L22;
        this.mOutputEndOfStream = true;     // Catch: Exception -> L54
        r14.onEndOfInputStream();     // Catch: Exception -> L54
    L22:
        this.mOutputBufferTimeOutCount = 0;     // Catch: Exception -> L54
        return;
    L16:
        processOutputSurface(this.mBufferInfo.presentationTimeUs);     // Catch: Exception -> L54
        this.mMediaCodec.releaseOutputBuffer(r13, true);     // Catch: Exception -> L54
        goto L18
    L23:
        long r6 = 0;
        if (r13 != (-3)) goto L38;
        this.mCodecOutputBuffers = this.mMediaCodec.getOutputBuffers();     // Catch: Exception -> L54
        Callback r7 = this.mCallbacker.get();     // Catch: Exception -> L54
        if (r7 == null) goto L35;
        int r15 = ((int) this.mBufferInfo.presentationTimeUs) / 1000;     // Catch: Exception -> L54
        int r16 = b.b(this.mClipRects, r15);     // Catch: Exception -> L54
        if (r16 >= (this.mClipRects.size() - 1)) goto L30;
        r16 = r16 + 1;     // Catch: Exception -> L54
    L30:
        c.j(this, "onClipRectUpdate . index " + r16);     // Catch: Exception -> L54
        RectF r17 = (RectF) this.mClipRects.values().toArray()[r16];     // Catch: Exception -> L54
        float r8 = r17.bottom;     // Catch: Exception -> L54
        float r9 = r17.left;     // Catch: Exception -> L54
        float r10 = r17.top;     // Catch: Exception -> L54
        float r11 = r17.right;     // Catch: Exception -> L54
        if (this.mFirstFrame == true) goto L34;
        r6 = r15;
    L34:
        r7.onClipRectUpdate(r8, r9, r10, r11, r6);     // Catch: Exception -> L54
    L35:
        String r18 = "output buffers have been changed.";
    L36:
        c.j(this, r18);     // Catch: Exception -> L54
        return;
    L38:
        if (r13 != (-2)) goto L41;
        this.mCodecOutputBuffers = this.mMediaCodec.getOutputBuffers();     // Catch: Exception -> L54
        MediaFormat r19 = this.mMediaCodec.getOutputFormat();     // Catch: Exception -> L54
        c.j(this, "output format has been changed from " + this.mMediaFomart + " to " + r19);     // Catch: Exception -> L54
        this.mMediaFomart = r19;     // Catch: Exception -> L54
        processOutFormatChanged(r19);     // Catch: Exception -> L54
        return;
    L41:
        if (r13 != (-1)) goto L61;
        int r110 = this.mOutputBufferTimeOutCount + 1;     // Catch: Exception -> L54
        this.mOutputBufferTimeOutCount = r110;     // Catch: Exception -> L54
        if (r110 >= 20) goto L45;
    L52:
        r18 = " INFO_TRY_AGAIN_LATER .tryAgainTime + " + (((int) this.mBufferInfo.presentationTimeUs) / 1000);     // Catch: Exception -> L54
        goto L36
    L45:
        if (this.mBufferInfo.presentationTimeUs == 0) goto L50;
        if ((r110 % 20) != 0) goto L50;
        doReleaseDecoder(false);     // Catch: Exception -> L54
        doInitDecoder(this.mMediaFomart, this.mDecoderSurface);     // Catch: Exception -> L54
    L50:
        if (this.mOutputBufferTimeOutCount <= 40) goto L52;
        onError(-5, "mediacodec.dequeueOutputBuffer timeout");     // Catch: Exception -> L54
        goto L52
    L61:
        return;
    L54:
        e = move-exception;
        c.e(this, "doDrainOutput exception:" + e.getMessage());
    }

    @TargetApi(16)
    protected boolean doInitDecoder(MediaFormat r5, Surface r6) {
        StringBuilder r1 = new StringBuilder();
        r1.append("doInitDecoder mediaFormat=");
        if (r5 != null) goto L5;
        String r2 = "null";
    L6:
        r1.append(r2);
        c.j(this, r1.toString());
        this.mMediaFomart = r5;
        this.mDecoderSurface = r6;
        MediaCodec r3 = MediaCodec.createDecoderByType(r5.getString("mime"));     // Catch: Throwable -> L9
        this.mMediaCodec = r3;     // Catch: Throwable -> L9
        r3.configure(r5, r6, null, 0);     // Catch: Throwable -> L9
        this.mMediaCodec.start();     // Catch: Throwable -> L9
        this.mCodecInputBuffers = this.mMediaCodec.getInputBuffers();     // Catch: Throwable -> L9
        this.mCodecOutputBuffers = this.mMediaCodec.getOutputBuffers();     // Catch: Throwable -> L9
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L9
        c.j(this, String.format("createDecoderByType(%s) = %s", new Object[]{r5.getString("mime"), this.mMediaCodec.getName()}));     // Catch: Throwable -> L9
        this.mIsInited = true;     // Catch: Throwable -> L9
        return true;
    L9:
        th = move-exception;
        c.e(this, "[exception] InitDecoder: " + th.toString() + ",mediaFormat:" + r5.toString());
        StringBuilder r0 = new StringBuilder();
        r0.append("MediaCodec.doInitDecoder error: ");
        r0.append(th.toString());
        onError(-3, r0.toString());
        return false;
    L5:
        r2 = r5.toString();
        goto L6
    }

    @TargetApi(18)
    protected void doNotifyEndOfStream() {
        MediaCodec r0 = this.mMediaCodec;
        if (r0 == null) goto L6;
        r0.signalEndOfInputStream();
        return;
    }

    @TargetApi(16)
    protected void doReleaseDecoder(boolean r4) {
    L13:
        th = move-exception;
        c.e(this, "[exception] doReleaseDecoder: " + th.toString());     // Catch: Throwable -> L20
        MediaCodec r5 = this.mMediaCodec;
        if (r5 != null) goto L12;
    L18:
        this.mBufferInfo = null;
        this.mCodecInputBuffers = null;
        this.mCodecOutputBuffers = null;
        return;
    L12:
        r5.release();
        this.mMediaCodec = null;
    L20:
        th = move-exception;
        MediaCodec r1 = this.mMediaCodec;
        if (r1 == null) goto L24;
        r1.release();
        this.mMediaCodec = null;
    L24:
        throw th;
    L4:
        if (this.mMediaCodec == null) goto L10;
        if (r4 == true) goto L7;
    L9:
        this.mMediaCodec.stop();     // Catch: Throwable -> L13
        this.mMediaCodec.release();     // Catch: Throwable -> L13
        this.mMediaCodec = null;     // Catch: Throwable -> L13
        c.j(this, "MediaCodecDecoder.queueInputBuffer timeout count: " + this.mQueueInputBufferTimeoutCnt);     // Catch: Throwable -> L13
        goto L10
    L7:
        if (this.mOutputEndOfStream == true) goto L9;
        doNotifyEndOfStream();     // Catch: Throwable -> L13
    L10:
        r5 = this.mMediaCodec;
        if (r5 == null) goto L18;
        goto L12
    }

    public void notifyEndOfStream() {
        doNotifyEndOfStream();
    }

    protected void onError(int r2, String r3) {
        Callback r0 = this.mCallbacker.get();
        if (r0 == null) goto L6;
        r0.onError(r2, r3);
        return;
    }

    protected void processOutFormatChanged(MediaFormat r2) {
        Callback r3 = this.mCallbacker.get();
        if (r3 == null) goto L6;
        r3.onFormatChanged(this.mMediaFomart);
        return;
    }

    protected void processOutputBuffer(ByteBuffer r8, MediaCodec.BufferInfo r9) {
        Callback r1 = this.mCallbacker.get();
        if (r1 == null) goto L6;
        r1.onOutputBuffer(r8, r9, r9.presentationTimeUs, this.mMediaFomart);
        return;
    }

    protected void processOutputSurface(long r3) {
        Callback r0 = this.mCallbacker.get();
        if (r0 == null) goto L6;
        r0.onOutputSurface(this.mMediaFomart, r3);
        return;
    }

    public void releaseDecoder() {
        doReleaseDecoder(true);
    }

    public void setCallback(Callback r2) {
        this.mCallbacker.set(r2);
    }

    public void setmOutputBufferLimit(int r1) {
        this.mOutputBufferLimit = r1;
    }

    public void setmOutputConsumeCnt(int r1) {
        this.mOutputConsumeCnt = r1;
    }

    public void startDecode(MediaFormat r1, Surface r2) {
        doInitDecoder(r1, r2);
    }

    public void stopDecode() {
    }
}
