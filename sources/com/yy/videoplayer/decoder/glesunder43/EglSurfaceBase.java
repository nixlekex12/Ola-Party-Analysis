package com.yy.videoplayer.decoder.glesunder43;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes10.dex */
public class EglSurfaceBase {
    private EGLSurface mEGLSurface;
    protected EglCore mEglCore;
    private int mHeight;
    private int mWidth;

    protected EglSurfaceBase(EglCore r2) {
        this.mEGLSurface = EGL10.EGL_NO_SURFACE;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mEglCore = r2;
    }

    public void createOffscreenSurface(int r3, int r4) {
        if (this.mEGLSurface != EGL10.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createOffscreenSurface(r3, r4);
        this.mWidth = r3;
        this.mHeight = r4;
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public void createWindowSurface(Object r3) {
        if (this.mEGLSurface != EGL10.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createWindowSurface(r3);
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public int getHeight() {
        int r0 = this.mHeight;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12374);
    }

    public int getWidth() {
        int r0 = this.mWidth;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore.querySurface(this.mEGLSurface, 12375);
    }

    public void makeCurrent() {
        this.mEglCore.makeCurrent(this.mEGLSurface);
    }

    public void makeCurrentReadFrom(EglSurfaceBase r3) {
        this.mEglCore.makeCurrent(this.mEGLSurface, r3.mEGLSurface);
    }

    public void releaseEglSurface() {
        this.mEglCore.releaseSurface(this.mEGLSurface);
        this.mEGLSurface = EGL10.EGL_NO_SURFACE;
        this.mHeight = -1;
        this.mWidth = -1;
    }

    public boolean swapBuffers() {
        return this.mEglCore.swapBuffers(this.mEGLSurface);
    }
}
