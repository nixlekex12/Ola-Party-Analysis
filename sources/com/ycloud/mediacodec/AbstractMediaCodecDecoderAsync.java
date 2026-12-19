package com.ycloud.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import android.view.Surface;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractMediaCodecDecoderAsync extends AbstractMediaCodecDecoder implements b.InterfaceC0720b {
    b mDecoderThread;
    private boolean mInputEndOfStream;
    private AtomicBoolean mQuited;
    protected ISampleBufferQueue mSampleQueue;

    public interface ISampleBufferQueue {
        YYMediaSample peek();

        boolean remove();
    }

    public AbstractMediaCodecDecoderAsync(ISampleBufferQueue r3) {
        this.mQuited = new AtomicBoolean(false);
        this.mInputEndOfStream = false;
        this.mSampleQueue = r3;
        b r4 = new b("ymrsdk_MediaCodecDecoder");
        this.mDecoderThread = r4;
        r4.n(8);
        this.mDecoderThread.m(this);
        this.mDecoderThread.o();
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    public void decodeMediaSample(YYMediaSample r3) {
        if (r3 != null) goto L5;
        this.mDecoderThread.h(5);
    L5:
        b r4 = this.mDecoderThread;
        r4.k(Message.obtain(r4.d(), 5));
    }

    protected void decodeSampleLoop() {
        if (this.mIsInited == true) goto L5;
        return;
    L5:
        VideoDecodeResultType r0 = VideoDecodeResultType.DECODE_RESULT_SUCCESS;
    L7:
        if (this.mInputEndOfStream == true) goto L22;
        if (this.mQuited.get() == true) goto L10;
        YYMediaSample r1 = this.mSampleQueue.peek();
        c.b(this, "[decoder] video, sample queue poll finish");
        if (r1 == null) goto L20;
        r0 = doDecodeMediaSample(r1);
        if (r0 != VideoDecodeResultType.DECODE_RESULT_SUCCESS) goto L17;
        this.mInputEndOfStream = r1.mEndOfStream;
        c.b(this, "[decoder] video dequeue sample into codec successfully, mInputEndOfStream: " + this.mInputEndOfStream + " frameCnt=" + this.mInputFrameCnt + " sampleSize: " + r1.mBufferSize);
        this.mSampleQueue.remove();
    L19:
        doDrainOutput(0);
        goto L7
    L17:
        if (r0 != VideoDecodeResultType.DECODE_RESULT_PENDING) goto L22;
        decodeMediaSample(null);
        goto L19
    L20:
        c.b(this, "[decoder] video, no sample, so break");
        goto L22
    L10:
        c.j(this, "[decoder] video break with quit");
    L22:
        if (this.mQuited.get() == false) goto L24;
        return;
    L24:
        if (this.mInputEndOfStream == true) goto L26;
        return;
    L26:
        if (this.mOutputEndOfStream == false) goto L28;
        return;
    L28:
        if (r0 == VideoDecodeResultType.DECODE_RESULT_FAILED) goto L40;
        doDrainOutput(1000);
        b r2 = this.mDecoderThread;
        r2.k(Message.obtain(r2.d(), 5));
        return;
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    protected void doReleaseDecoder(boolean r1) {
        super.doReleaseDecoder(r1);
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 != 1) goto L5;
        Surface r4 = (Surface) r3.obj;
        doInitDecoder(this.mMediaFomart, r4);
        return;
    L5:
        if (r0 != 3) goto L7;
        doReleaseDecoder(true);
        return;
    L7:
        if (r0 != 4) goto L9;
        doNotifyEndOfStream();
        return;
    L9:
        if (r0 != 5) goto L19;
        decodeSampleLoop();
        return;
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    public void notifyEndOfStream() {
        b r0 = this.mDecoderThread;
        r0.k(Message.obtain(r0.d(), 4));
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onPause() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onResume() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStart() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    protected void processOutFormatChanged(MediaFormat r1) {
        super.processOutFormatChanged(r1);
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    protected void processOutputBuffer(ByteBuffer r1, MediaCodec.BufferInfo r2) {
        super.processOutputBuffer(r1, r2);
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    public void releaseDecoder() {
        this.mQuited.set(true);
        b r0 = this.mDecoderThread;
        r0.k(Message.obtain(r0.d(), 3));
        this.mDecoderThread.p();
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    public void startDecode(MediaFormat r4, Surface r5) {
        this.mQuited.set(false);
        this.mMediaFomart = r4;
        b r6 = this.mDecoderThread;
        r6.k(Message.obtain(r6.d(), 1, 0, 0, r5));
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder
    public void stopDecode() {
        b r0 = this.mDecoderThread;
        r0.k(Message.obtain(r0.d(), 2));
    }
}
