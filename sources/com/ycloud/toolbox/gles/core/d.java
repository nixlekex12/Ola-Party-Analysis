package com.ycloud.toolbox.gles.core;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLSurface;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(17)
public class d implements g {
    private static final String e = "d";
    protected a a;
    private EGLSurface b;
    private int c;
    private int d;

    static {
    }

    protected d(a r2) {
        this.b = EGL14.EGL_NO_SURFACE;
        this.c = -1;
        this.d = -1;
        this.a = r2;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void a() {
        this.a.h();
    }

    public EGLSurface b() {
        return this.b;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    @TargetApi(17)
    public void createOffscreenSurface(int r3, int r4) {
        if (this.b == EGL14.EGL_NO_SURFACE) goto L5;
        com.ycloud.toolbox.log.c.e(e, "surface already created");
        releaseEglSurface();
    L5:
        this.b = this.a.b(r3, r4);
        this.c = r3;
        this.d = r4;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    @TargetApi(17)
    public void createWindowSurface(Object r3) {
        if (this.b == EGL14.EGL_NO_SURFACE) goto L5;
        com.ycloud.toolbox.log.c.e(e, "surface already created");
        releaseEglSurface();
    L5:
        this.b = this.a.c(r3);
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void makeCurrent() {
        this.a.f(this);
    }

    @Override // com.ycloud.toolbox.gles.core.g
    @TargetApi(17)
    public void releaseEglSurface() {
        EGLSurface r0 = this.b;
        if (r0 == EGL14.EGL_NO_SURFACE) goto L5;
        this.a.i(r0);
        this.b = EGL14.EGL_NO_SURFACE;
    L5:
        this.d = -1;
        this.c = -1;
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public void setPresentationTime(long r2) {
        this.a.j(this, r2);
    }

    @Override // com.ycloud.toolbox.gles.core.g
    public boolean swapBuffers() {
        if (this.b != EGL14.EGL_NO_SURFACE) goto L6;
        com.ycloud.toolbox.log.c.e(e, "surface not created");
        return false;
    L6:
        boolean r0 = this.a.l(this);
        if (r0 == true) goto L9;
        com.ycloud.toolbox.log.c.e(e, "WARNING: swapBuffers() failed");
    L9:
        return r0;
    }
}
