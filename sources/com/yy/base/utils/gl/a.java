package com.yy.base.utils.gl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private EGLDisplay a;
    private EGLContext b;
    private EGLConfig c;
    private int d;

    public a(EGLContext r9, int r10) {
        EGLDisplay r0 = EGL14.EGL_NO_DISPLAY;
        this.a = r0;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.d = -1;
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L31;
        if (r9 != null) goto L6;
        r9 = EGL14.EGL_NO_CONTEXT;
    L6:
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        this.a = r1;
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L29;
        int[] r3 = new int[2];
        if (EGL14.eglInitialize(r1, r3, 0, r3, 1) == true) goto L11;
        this.a = null;
        throw new RuntimeException("unable to initialize EGL14");
    L11:
        if ((r10 & 2) == 0) goto L18;
        EGLConfig r2 = c(r10, 3);
        if (r2 == null) goto L18;
        EGLContext r5 = EGL14.eglCreateContext(this.a, r2, r9, new int[]{12440, 3, 12344}, 0);
        if (EGL14.eglGetError() != 12288) goto L18;
        this.c = r2;
        this.b = r5;
        this.d = 3;
    L18:
        if (this.b != EGL14.EGL_NO_CONTEXT) goto L24;
        EGLConfig r11 = c(r10, 2);
        if (r11 == null) goto L23;
        EGLContext r12 = EGL14.eglCreateContext(this.a, r11, r9, new int[]{12440, 2, 12344}, 0);
        a("eglCreateContext");
        this.c = r11;
        this.b = r12;
        this.d = 2;
        goto L24
    L23:
        throw new RuntimeException("Unable to find a suitable EGLConfig");
    L24:
        int[] r13 = new int[1];
        EGL14.eglQueryContext(this.a, this.b, 12440, r13, 0);
        com.yy.base.a.l("EglCore", "EGLContext created, client version " + r13[0], new Object[0]);
        return;
    L29:
        throw new RuntimeException("unable to get EGL14 display");
    L31:
        throw new RuntimeException("EGL already set up");
    }

    private void a(String r4) {
        int r0 = EGL14.eglGetError();
        if (r0 != 12288) goto L6;
        return;
    L6:
        throw new RuntimeException(r4 + ": EGL error: 0x" + Integer.toHexString(r0));
    }

    private EGLConfig c(int r14, int r15) {
        if (r15 < 3) goto L5;
        int r2 = 68;
    L6:
        int[] r5 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, r2, 12344, 0, 12344};
        if ((r14 & 1) == 0) goto L9;
        r5[10] = 12610;
        r5[11] = 1;
    L9:
        EGLConfig[] r16 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.a, r5, 0, r16, 0, 1, new int[1], 0) == true) goto L14;
        com.yy.base.a.q("EglCore", "unable to find RGB8888 / " + r15 + " EGLConfig", new Object[0]);
        return null;
    L14:
        return r16[0];
    L5:
        r2 = 4;
        goto L6
    }

    public EGLSurface b(int r4, int r5) {
        EGLSurface r6 = EGL14.eglCreatePbufferSurface(this.a, this.c, new int[]{12375, r4, 12374, r5, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (r6 == null) goto L6;
        return r6;
    L6:
        throw new RuntimeException("surface was null");
    }

    public void d(EGLSurface r4) {
        if (this.a != EGL14.EGL_NO_DISPLAY) goto L6;
        com.yy.base.a.l("EglCore", "NOTE: makeCurrent w/o display", new Object[0]);
    L6:
        if (EGL14.eglMakeCurrent(this.a, r4, r4, this.b) == false) goto L9;
        return;
    L9:
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public void e() {
        EGLDisplay r0 = this.a;
        if (r0 == EGL14.EGL_NO_DISPLAY) goto L5;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(this.a, this.b);
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(this.a);
    L5:
        this.a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.c = null;
    }

    public void f(EGLSurface r2) {
        EGL14.eglDestroySurface(this.a, r2);
    }

    protected void finalize() throws Throwable {
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    L3:
        if (this.a == EGL14.EGL_NO_DISPLAY) goto L5;
        com.yy.base.a.q("EglCore", "WARNING: EglCore was not explicitly released -- state may be leaked", new Object[0]);     // Catch: Throwable -> L7
        e();     // Catch: Throwable -> L7
    L5:
        super.finalize();
    }
}
