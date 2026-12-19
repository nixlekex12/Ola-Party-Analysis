package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.api.common.SampleType;
import com.ycloud.toolbox.gles.render.h;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.yuv.a;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class Yuv2RgbAsyncFilter extends AbstractYYMediaFilter implements MediaBufferQueue.OutputCallback<YYMediaSample> {
    private MediaFilterContext mFilterContext;
    protected e mFrameBuffer;
    private Handler mHandler;
    private boolean mInit;
    protected boolean mInputEndOfStream;
    private MediaBufferQueue<YYMediaSample> mInputSampleQueue;
    MediaFormat mMediaFormat;
    private h mYuvToRgbRenderer;

    Yuv2RgbAsyncFilter(MediaFilterContext r3, MediaFormat r4) {
        this.mFilterContext = r3;
        final Looper r0 = this.mFilterContext.getGLManager().getLooper();
        this.mHandler = new AnonymousClass1(this, r0);
        this.mMediaFormat = r4;
        MediaBufferQueue<YYMediaSample> r5 = new MediaBufferQueue(2, 5, SampleType.VIDEO);
        this.mInputSampleQueue = r5;
        r5.setOutputCallback(this);
        Handler r6 = this.mHandler;
        r6.sendMessage(Message.obtain(r6, 257));
    }

    static /* synthetic */ MediaBufferQueue access$000(Yuv2RgbAsyncFilter r0) {
        return r0.mInputSampleQueue;
    }

    static /* synthetic */ YYMediaSample access$100(Yuv2RgbAsyncFilter r0, YYMediaSample r1) {
        return r0.yuv2Rgb(r1);
    }

    static /* synthetic */ void access$200(Yuv2RgbAsyncFilter r0) {
        r0.doQuit();
    }

    static /* synthetic */ void access$300(Yuv2RgbAsyncFilter r0) {
        r0.init();
    }

    private void doQuit() {
        if (this.mInputSampleQueue != null) goto L5;
    L7:
        e r0 = this.mFrameBuffer;
        if (r0 == null) goto L10;
        r0.d();
        this.mFrameBuffer = null;
    L10:
        h r1 = this.mYuvToRgbRenderer;
        if (r1 == null) goto L15;
        r1.a();
        this.mYuvToRgbRenderer = null;
        return;
    L15:
        return;
    L5:
        if (((YYMediaSample) this.mInputSampleQueue.peek()) == null) goto L7;
        this.mInputSampleQueue.remove();
        goto L5
    }

    @TargetApi(16)
    private void init() {
        if (this.mInit == false) goto L5;
        return;
    L5:
        h r0 = new h();
        this.mYuvToRgbRenderer = r0;
        r0.j(true);
        this.mYuvToRgbRenderer.x(0, a.a);
        this.mFrameBuffer = new e(this.mMediaFormat.getInteger("width"), this.mMediaFormat.getInteger("height"));
        this.mInit = true;
    }

    private YYMediaSample yuv2Rgb(YYMediaSample r8) {
        if (this.mInit == true) goto L7;
        c.e(this, "Yuv2Rgb fail: not init");
        return null;
    L7:
        if (r8.mEndOfStream == false) goto L10;
        return r8;
    L10:
        if (this.mYuvToRgbRenderer == null) goto L13;
        this.mFrameBuffer.a();
        this.mYuvToRgbRenderer.w(r8.mWidth, r8.mHeight, r8.mPlanWidth, r8.mPlanHeight, r8.mDataByteBuffer);
        this.mFrameBuffer.l();
        r8.mTextureId = this.mFrameBuffer.g();
        r8.mTextureTarget = 3553;
        return r8;
    L13:
        return null;
    }

    public MediaBufferQueue<YYMediaSample> getInputSampleQueue() {
        return this.mInputSampleQueue;
    }

    /* JADX INFO: renamed from: outputMediaSample, reason: avoid collision after fix types in other method */
    public void outputMediaSample2(YYMediaSample r2) {
        Handler r3 = this.mHandler;
        if (r3 == null) goto L6;
        r3.sendMessage(Message.obtain(r3, 256));
        return;
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.OutputCallback
    public /* bridge */ /* synthetic */ void outputMediaSample(YYMediaSample r1) {
        outputMediaSample2(r1);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        MediaBufferQueue<YYMediaSample> r3 = this.mInputSampleQueue;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.add(r1);
    }

    public void quit() {
        Handler r0 = this.mHandler;
        if (r0 == null) goto L6;
        r0.sendMessage(Message.obtain(r0, 258));
        return;
    }
}
