package com.ycloud.mediacodec.videocodec;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediafilters.GlManager;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.gles.render.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.EncodeMediaSample;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class TextureMoiveEncoderAsync extends AbstractTextureMoiveEncoder implements Runnable {
    private static final String TAG = null;
    private Thread mEncodeThread;
    private volatile EncoderHandler mHandler;
    private boolean mReady;
    private Object mReadyFence;
    private boolean mRunning;

    private static class EncoderHandler extends Handler {
        private WeakReference<TextureMoiveEncoderAsync> mWeakEncoder;

        EncoderHandler(TextureMoiveEncoderAsync r2) {
            this.mWeakEncoder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            int r0 = r4.what;
            Object r5 = r4.obj;
            TextureMoiveEncoderAsync r1 = this.mWeakEncoder.get();
            if (r1 != null) goto L7;
            c.v(this, "[Encoder]EncoderHandler.handleMessage: encoder is null");
            return;
        L7:
            if (r0 != 1) goto L9;
            r1.handleStopRecording();
            if (Looper.myLooper() == null) goto L18;
            Looper.myLooper().quit();
            return;
        L18:
            return;
        L9:
            if (r0 != 2) goto L12;
            r1.handleFrameAvailable((EncodeMediaSample) r5);
            return;
        L12:
            throw new RuntimeException("Unhandled msg what=" + r0);
        }
    }

    static {
        TAG = TextureMoiveEncoderAsync.class.getSimpleName();
    }

    public TextureMoiveEncoderAsync(GlManager r4, HardEncodeListner r5) {
        super(r4, r5);
        Object r6 = new Object();
        this.mReadyFence = r6;
        this.mEncodeThread = null;
        monitor-enter(r6);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L9;
        c.v(this, "[Encoder]Encoder thread already running");     // Catch: Throwable -> L16
        monitor-exit(r6);     // Catch: Throwable -> L16
        return;
    L9:
        this.mRunning = true;     // Catch: Throwable -> L16
        f r7 = new f(this, "ymrsdk_" + TAG, "\u200bcom.ycloud.mediacodec.videocodec.TextureMoiveEncoderAsync", "com.ycloud.mediacodec.videocodec.TextureMoiveEncoderAsync#<init>");     // Catch: Throwable -> L16
        this.mEncodeThread = r7;     // Catch: Throwable -> L16
        f.h(r7, "\u200bcom.ycloud.mediacodec.videocodec.TextureMoiveEncoderAsync").start();     // Catch: Throwable -> L16
    L11:
        if (this.mReady == true) goto L14;
        this.mReadyFence.wait();     // Catch: InterruptedException -> L19 Throwable -> L16
        goto L11
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L16
    }

    public void handleFrameAvailable(EncodeMediaSample r3) {
        this.mVideoEncoderImpl.drainEncoder(r3, false);
    }

    public void handleStopRecording() {
        c.j(this, "[Encoder]handleStopRecording");
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.drainEncoder(null, true);
        this.mVideoEncoderImpl.deInit();
        this.mVideoEncoderImpl = null;
        return;
    }

    @Override // com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder
    public void onEncodedFrameFinished(EncodeMediaSample r4) {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mReady == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, r4));
    }

    @Override // com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder
    public synchronized void releaseEncoder() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.mHandler != null) goto L8;
        c.v(TAG, "encoder has been released before");     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L8:
        e r0 = this.mTextureRenderer;     // Catch: Throwable -> L23
        if (r0 == null) goto L12;
        r0.a();     // Catch: Throwable -> L23
        this.mTextureRenderer = null;     // Catch: Throwable -> L23
    L12:
        if (this.mInputWindowSurface == null) goto L14;
        this.mGlManager.resetContext();     // Catch: Throwable -> L23
        this.mInputWindowSurface.b(true);     // Catch: Throwable -> L23
        this.mInputWindowSurface = null;     // Catch: Throwable -> L23
    L14:
        this.mInputWidth = 0;     // Catch: Throwable -> L23
        this.mInputHeight = 0;     // Catch: Throwable -> L23
        this.mClipWidth = 0;     // Catch: Throwable -> L23
        this.mClipHeight = 0;     // Catch: Throwable -> L23
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));     // Catch: Throwable -> L23
        Thread r1 = this.mEncodeThread;     // Catch: Throwable -> L23
        if (r1 != null) goto L26;
    L21:
        monitor-exit(this);
        return;
    L26:
        r1.join();     // Catch: InterruptedException -> L18 Throwable -> L23
    L20:
        this.mEncodeThread = null;     // Catch: Throwable -> L23
        this.mHandler = null;     // Catch: Throwable -> L23
        goto L21
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L23
        c.e(this, "[Encoder][exception] releaseEncoder: " + e.toString());     // Catch: Throwable -> L23
        goto L20
    }

    @Override // java.lang.Runnable
    public void run() {
        c.j(this, "[Encoder]run before prepare");
        Looper.prepare();
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        this.mHandler = new EncoderHandler(this);     // Catch: Throwable -> L15
        this.mReady = true;     // Catch: Throwable -> L15
        this.mReadyFence.notify();     // Catch: Throwable -> L15
        c.j(this, "[Encoder]run notify ready");     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        Looper.loop();
        c.j(this, "[Encoder] Video Encoder thread exiting");
        Object r1 = this.mReadyFence;
        monitor-enter(r1);
        this.mRunning = false;     // Catch: Throwable -> L12
        this.mReady = false;     // Catch: Throwable -> L12
        this.mHandler = null;     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder
    public long startEncode(VideoEncoderConfig r1, RecordConfig r2) {
        return super.startEncode(r1, r2);
    }

    @Override // com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder
    public void stopEncoder() {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));
    }

    @Override // com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder
    public void switchEncoder() {
        e r0 = this.mTextureRenderer;
        if (r0 == null) goto L5;
        r0.a();
        this.mTextureRenderer = null;
    L5:
        b r1 = this.mInputWindowSurface;
        if (r1 == null) goto L9;
        r1.b(false);
        this.mInputWindowSurface = null;
        return;
    }
}
