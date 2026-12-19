package com.yy.mediaframework.gles;

import com.yy.mediaframework.utils.YMFLog;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes8.dex */
public class EglSurfaceBaseKhronos implements IEglSurfaceBase {
    protected EGLSurface mEGLSurface;
    protected EglCoreKhronos mEglCore;
    private int mHeight;
    private int mWidth;

    protected EglSurfaceBaseKhronos(EglCoreKhronos r2) {
        this.mEGLSurface = EGL10.EGL_NO_SURFACE;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mEglCore = r2;
    }

    private void makeCurrentReadFrom(EglSurfaceBaseKhronos r3) {
        this.mEglCore._makeCurrent(this.mEGLSurface, r3.mEGLSurface);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void createOffscreenSurface(int r3, int r4) {
        if (this.mEGLSurface != EGL10.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createOffscreenSurface(r3, r4);
        this.mWidth = r3;
        this.mHeight = r4;
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void createWindowSurface(Object r3) {
        if (this.mEGLSurface != EGL10.EGL_NO_SURFACE) goto L7;
        this.mEGLSurface = this.mEglCore.createWindowSurface(r3);
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public EGLSurface getEGLSurface() {
        return this.mEGLSurface;
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public int getHeight() {
        int r0 = this.mHeight;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore._querySurface(this.mEGLSurface, 12374);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public int getWidth() {
        int r0 = this.mWidth;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return this.mEglCore._querySurface(this.mEGLSurface, 12375);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public boolean isCurrent() {
        return this.mEglCore._isCurrent(this.mEGLSurface);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void makeCurrent() {
        this.mEglCore._makeCurrent(this.mEGLSurface);
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void makeCurrentReadFrom(Object r3) {
        if ((r3 instanceof EglSurfaceBaseKhronos) == false) goto L7;
        this.mEglCore._makeCurrent(this.mEGLSurface, ((EglSurfaceBaseKhronos) r3).mEGLSurface);
        return;
    L7:
        throw new RuntimeException("makeCurrentReadFrom readSurface is not getInstance of  EglSurfaceBaseKhronos");
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void releaseEglSurface() {
        this.mEglCore.releaseSurface(this.mEGLSurface);
        this.mEGLSurface = EGL10.EGL_NO_SURFACE;
        this.mHeight = -1;
        this.mWidth = -1;
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public void setPresentationTime(long r1) {
    }

    @Override // com.yy.mediaframework.gles.IEglSurfaceBase
    public boolean swapBuffers() {
        boolean r0 = this.mEglCore._swapBuffers(this.mEGLSurface);
        if (r0 == true) goto L5;
        YMFLog.debug(this, "[Util    ]", "WARNING: swapBuffers() failed");
    L5:
        return r0;
    }
}
