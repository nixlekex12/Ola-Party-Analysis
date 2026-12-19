package com.ycloud.toolbox.gles.core;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes5.dex */
public class e implements g {
    private static final String e = "e";
    protected c a;
    protected EGLSurface b;
    private int c;
    private int d;

    static {
    }

    protected e(c r2) {
        this.b = EGL10.EGL_NO_SURFACE;
        this.c = -1;
        this.d = -1;
        this.a = r2;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void a() {
        this.a.k();
    }

    public EGLSurface b() {
        return this.b;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void createOffscreenSurface(int r3, int r4) {
        if (this.b == EGL10.EGL_NO_SURFACE) goto L5;
        com.ycloud.toolbox.log.c.e(e, "surface already created");
        releaseEglSurface();
    L5:
        this.b = this.a.c(r3, r4);
        this.c = r3;
        this.d = r4;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void createWindowSurface(Object r3) {
        if (this.b == EGL10.EGL_NO_SURFACE) goto L5;
        com.ycloud.toolbox.log.c.e(e, "surface already created");
        releaseEglSurface();
    L5:
        this.b = this.a.d(r3);
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void makeCurrent() {
        this.a.i(this);
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void releaseEglSurface() {
        EGLSurface r0 = this.b;
        if (r0 == EGL10.EGL_NO_SURFACE) goto L5;
        this.a.l(r0);
        this.b = EGL10.EGL_NO_SURFACE;
    L5:
        this.d = -1;
        this.c = -1;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void setPresentationTime(long r1) {
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public boolean swapBuffers() {
        boolean r0 = this.a.m(this);
        if (r0 == true) goto L5;
        com.ycloud.toolbox.log.c.e(e, "WARNING: swapBuffers() failed");
    L5:
        return r0;
    }
}
