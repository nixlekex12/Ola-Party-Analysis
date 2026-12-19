package com.yy.mediaframework.encoder;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.GlManager;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.FullFrameRect;
import com.yy.mediaframework.gles.IWindowSurface;
import com.yy.mediaframework.utils.YMFLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class TextureMoiveEncoderAsync extends AbstractTextureMoiveEncoder implements Runnable {
    private Thread mEncodeThread;
    private volatile EncoderHandler mHandler;
    private boolean mReady;
    private Object mReadyFence;
    private boolean mRunning;

    private static class EncoderHandler extends Handler {
        private WeakReference<TextureMoiveEncoderAsync> mWeakEncoder;

        public EncoderHandler(TextureMoiveEncoderAsync r2) {
            this.mWeakEncoder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            int r0 = r4.what;
            TextureMoiveEncoderAsync r1 = this.mWeakEncoder.get();
            if (r1 != null) goto L7;
            YMFLog.warn(this, "[Encoder ]", "handleMessage: encoder is null");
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
            r1.handleFrameAvailable(r4.arg1);
            return;
        L12:
            throw new RuntimeException("Unhandled msg what=" + r0);
        }
    }

    public TextureMoiveEncoderAsync(VideoLiveFilterContext r3, GlManager r4, HardEncodeListner r5) {
        super(r3, r4, r5);
        Object r6 = new Object();
        this.mReadyFence = r6;
        this.mEncodeThread = null;
        monitor-enter(r6);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L9;
        YMFLog.warn(this, "[Encoder ]", "Encoder thread already running");     // Catch: Throwable -> L16
        monitor-exit(r6);     // Catch: Throwable -> L16
        return;
    L9:
        this.mRunning = true;     // Catch: Throwable -> L16
        f r7 = new f(this, "YY_yyvideolib_TextureMovieEncoder_Thread", "\u200bcom.yy.mediaframework.encoder.TextureMoiveEncoderAsync", "com.yy.mediaframework.encoder.TextureMoiveEncoderAsync#<init>");     // Catch: Throwable -> L16
        this.mEncodeThread = r7;     // Catch: Throwable -> L16
        f.h(r7, "\u200bcom.yy.mediaframework.encoder.TextureMoiveEncoderAsync").start();     // Catch: Throwable -> L16
    L11:
        if (this.mReady == true) goto L14;
        this.mReadyFence.wait();     // Catch: InterruptedException -> L19 Throwable -> L16
        goto L11
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L16
    }

    public void handleFrameAvailable(int r4) {
        this.mVideoEncoderImpl.drainEncoder(r4, false);
    }

    public void handleStopRecording() {
        YMFLog.info(this, "[Encoder ]", "handleStopRecording");
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.drainEncoder(0, true);
        this.mVideoEncoderImpl.deInit();
        this.mVideoEncoderImpl = null;
        return;
    }

    @Override // com.yy.mediaframework.encoder.AbstractTextureMoiveEncoder
    public void onEncodedFrameFinished(long r4) {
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
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, Long.valueOf(r4)));
    }

    @Override // com.yy.mediaframework.encoder.AbstractTextureMoiveEncoder
    public void releaseEncoder() {
        IWindowSurface r0 = this.mInputWindowSurface;
        if (r0 == null) goto L5;
        r0.release();
        this.mInputWindowSurface = null;
    L5:
        FullFrameRect r1 = this.mFullScreen;
        if (r1 == null) goto L8;
        r1.release(true);
        this.mFullScreen = null;
    L8:
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));
        Thread r2 = this.mEncodeThread;
        if (r2 == null) goto L18;
        r2.join();     // Catch: InterruptedException -> L12
    L14:
        this.mEncodeThread = null;
        return;
    L12:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "releaseEncoder exception:" + e.toString());
        goto L14
    }

    @Override // java.lang.Runnable
    public void run() {
        YMFLog.info(this, "[Encoder ]", "run before prepare");
        Looper.prepare();
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        this.mHandler = new EncoderHandler(this);     // Catch: Throwable -> L15
        this.mReady = true;     // Catch: Throwable -> L15
        this.mReadyFence.notify();     // Catch: Throwable -> L15
        YMFLog.info(this, "[Encoder ]", "run notify ready");     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        Looper.loop();
        YMFLog.info(this, "[Encoder ]", "Encoder thread exiting");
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

    @Override // com.yy.mediaframework.encoder.AbstractTextureMoiveEncoder
    public void stopEncoder() {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));
    }
}
