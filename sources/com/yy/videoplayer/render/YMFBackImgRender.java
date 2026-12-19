package com.yy.videoplayer.render;

import android.graphics.SurfaceTexture;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.util.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.decoder.gles_decoder.EglCore;
import com.yy.videoplayer.decoder.gles_decoder.GlUtil;
import com.yy.videoplayer.decoder.gles_decoder.WindowSurface;
import com.yy.videoplayer.utils.n;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes10.dex */
public class YMFBackImgRender {
    private EglCore mBackImgEglCore;
    private Handler mHandler;
    private EGLSurface mOffScreenEGLSurface;
    private Surface mOffScreenSurface;
    private SurfaceTexture mOffScreenSurfaceTexture;
    private int mOffScreenTextureId;
    private boolean mReady;
    private boolean mUseExHandle;

    public YMFBackImgRender() {
        this.mOffScreenTextureId = -1;
    }

    static /* synthetic */ void access$000(YMFBackImgRender r0) {
        r0.handleInit();
    }

    static /* synthetic */ void access$100(YMFBackImgRender r0, Surface r1) {
        r0.handleRendBackImg(r1);
    }

    static /* synthetic */ void access$200(YMFBackImgRender r0) {
        r0.handleMakeOffScreenCurrent();
    }

    static /* synthetic */ void access$300(YMFBackImgRender r0) {
        r0.handleRelease();
    }

    private int genExtTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(36197, r1[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GlUtil.checkGlError("genExtTexture OES");
        return r1[0];
    }

    private void handleInit() {
        EglCore r0 = new EglCore(null, 0);
        this.mBackImgEglCore = r0;
        initOffScreenSurface(r0);
        n.e(this, "[Render  ]", "handleInit : " + this.mUseExHandle);
    }

    private void handleMakeOffScreenCurrent() {
        EglCore r0 = this.mBackImgEglCore;
        if (r0 == null) goto L6;
        r0.makeCurrent(this.mOffScreenEGLSurface);
        return;
    }

    private void handleRelease() {
        this.mBackImgEglCore.makeNothingCurrent();
        releaseOffScreenSurface();
        this.mBackImgEglCore.release();
        n.e(this, "[Render  ]", "handleRelease : done");
    }

    private void handleRendBackImg(Surface r7) {
        WindowSurface r2 = new WindowSurface(this.mBackImgEglCore, r7, false);     // Catch: Exception -> L5
        r2.makeCurrent();     // Catch: Exception -> L5
        GLES20.glViewport(0, 0, r2.getWidth(), r2.getHeight());     // Catch: Exception -> L5
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Exception -> L5
        GLES20.glClear(16384);     // Catch: Exception -> L5
        r2.swapBuffers();     // Catch: Exception -> L5
        r2.release();     // Catch: Exception -> L5
        n.e(this, "[Render  ]", "handleRendBackImg : " + r7);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        n.c(this, "[Render  ]", "handleRendBackImg : " + e.getMessage());
    }

    private void initOffScreenSurface(EglCore r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mOffScreenEGLSurface = r3.createOffscreenSurface(240, 360);
        this.mOffScreenTextureId = genExtTexture();
        this.mOffScreenSurfaceTexture = new SurfaceTexture(this.mOffScreenTextureId);
        this.mOffScreenSurface = new Surface(this.mOffScreenSurfaceTexture);
    }

    private boolean isCurrentThread() {
        Handler r0 = this.mHandler;
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = Build.VERSION.SDK_INT;
        Looper r1 = r0.getLooper();
        if (r2 < 23) goto L10;
        return a.a(r1);
    L10:
        if (r1 != Looper.myLooper()) goto L13;
        return true;
    L13:
        return false;
    }

    private int releaseExtTexture(int r4) {
        if (r4 <= 0) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r4}, 0);
        GlUtil.checkGlError("releaseExtTexture");
        return -1;
    L6:
        return -1;
    }

    private void releaseOffScreenSurface() {
        Surface r0 = this.mOffScreenSurface;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.release();
        this.mOffScreenSurface = null;
        this.mOffScreenSurfaceTexture.setOnFrameAvailableListener(null);
        this.mOffScreenSurfaceTexture.release();
        this.mOffScreenSurfaceTexture = null;
        this.mOffScreenTextureId = releaseExtTexture(this.mOffScreenTextureId);
        this.mBackImgEglCore.releaseSurface(this.mOffScreenEGLSurface);
        this.mOffScreenEGLSurface = null;
    }

    public void drawBackImg(final Surface r4) {
        if (this.mReady == true) goto L6;
        return;
    L6:
        if (isCurrentThread() == true) goto L12;
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass2(this, r4, r0));
        r0.await();     // Catch: InterruptedException -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L12:
        handleRendBackImg(r4);
    }

    public Surface getEglOffScreenSurface() {
        return this.mOffScreenSurface;
    }

    public void init(@Nullable Handler r5) {
        if (this.mReady == false) goto L6;
        return;
    L6:
        if (r5 != null) goto L8;
        b r6 = new b("YMFBackImgRender thread", "\u200bcom.yy.videoplayer.render.YMFBackImgRender", "com.yy.videoplayer.render.YMFBackImgRender#init");
        f.h(r6, "\u200bcom.yy.videoplayer.render.YMFBackImgRender").start();
        this.mHandler = new Handler(r6.getLooper());
        this.mUseExHandle = false;
    L10:
        if (isCurrentThread() == false) goto L12;
        handleInit();
    L13:
        this.mReady = true;
        return;
    L12:
        this.mHandler.post(new AnonymousClass1(this));
        goto L13
    L8:
        this.mHandler = r5;
        this.mUseExHandle = true;
        goto L10
    }

    public void makeOffScreenCurrent() {
        if (this.mReady == true) goto L6;
        return;
    L6:
        if (isCurrentThread() == true) goto L12;
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass3(this, r0));
        r0.await();     // Catch: InterruptedException -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L12:
        handleMakeOffScreenCurrent();
    }

    public void release() {
        if (this.mReady == true) goto L6;
        return;
    L6:
        if (isCurrentThread() == false) goto L8;
        handleRelease();
    L10:
        if (this.mUseExHandle == true) goto L12;
        this.mHandler.getLooper().quitSafely();
    L12:
        this.mReady = false;
        return;
    L8:
        this.mHandler.post(new AnonymousClass4(this));
        goto L10
    }
}
