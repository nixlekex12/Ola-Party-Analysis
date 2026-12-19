package com.yy.base.utils.gl;

import android.opengl.EGL14;
import android.opengl.EGLSurface;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    protected a a;
    private EGLSurface b;
    private int c;
    private int d;

    protected b(a r2) {
        this.b = EGL14.EGL_NO_SURFACE;
        this.c = -1;
        this.d = -1;
        this.a = r2;
    }

    public void a(int r3, int r4) {
        if (this.b != EGL14.EGL_NO_SURFACE) goto L7;
        this.b = this.a.b(r3, r4);
        this.c = r3;
        this.d = r4;
        return;
    L7:
        throw new IllegalStateException("surface already created");
    }

    public void b() {
        this.a.d(this.b);
    }

    public void c() {
        this.a.f(this.b);
        this.b = EGL14.EGL_NO_SURFACE;
        this.d = -1;
        this.c = -1;
    }
}
