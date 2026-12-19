package com.ycloud.toolbox.gles.core;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(17)
public final class a implements f {
    private static final String e = "a";
    private EGLDisplay a;
    private EGLContext b;
    private EGLConfig c;
    private int d;

    static {
    }

    protected a() {
        this(null, 0);
    }

    protected a(Object r10, int r11) {
        this.a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.d = -1;
        if ((r10 instanceof EGLContext) == true) goto L7;
        if (r10 == null) goto L7;
        n("shared context is not valid");
    L7:
        if (this.a == EGL14.EGL_NO_DISPLAY) goto L9;
        n("EGL already set up");
    L9:
        String r0 = e;
        com.ycloud.toolbox.log.c.l(r0, "egl core flags:" + r11);
        if (r10 != null) goto L12;
        EGLContext r12 = EGL14.EGL_NO_CONTEXT;
    L13:
        EGLDisplay r2 = EGL14.eglGetDisplay(0);
        this.a = r2;
        if (r2 != EGL14.EGL_NO_DISPLAY) goto L16;
        n("unable to get EGL14 display");
    L16:
        int[] r3 = new int[2];
        if (EGL14.eglInitialize(this.a, r3, 0, r3, 1) == true) goto L20;
        this.a = EGL14.EGL_NO_DISPLAY;
        n("unable to initialize EGL14");
    L20:
        if ((r11 & 2) == 0) goto L27;
        EGLConfig r4 = e(r11, 3);
        if (r4 == null) goto L27;
        EGLContext r6 = EGL14.eglCreateContext(this.a, r4, r12, new int[]{12440, 3, 12344}, 0);
        if (EGL14.eglGetError() != 12288) goto L27;
        this.c = r4;
        this.b = r6;
        this.d = 3;
    L27:
        if (this.b != EGL14.EGL_NO_CONTEXT) goto L32;
        EGLConfig r13 = e(r11, 2);
        if (r13 != null) goto L31;
        n("Unable to find a suitable EGLConfig");
    L31:
        EGLContext r14 = EGL14.eglCreateContext(this.a, r13, r12, new int[]{12440, 2, 12344}, 0);
        a("eglCreateContext");
        this.c = r13;
        this.b = r14;
        this.d = 2;
    L32:
        int[] r15 = new int[1];
        EGL14.eglQueryContext(this.a, this.b, 12440, r15, 0);
        com.ycloud.toolbox.log.c.l(r0, "EGLContext created, client version " + r15[0]);
        return;
    L12:
        r12 = (EGLContext) r10;
        goto L13
    }

    private void a(String r4) {
        int r0 = EGL14.eglGetError();
        if (r0 == 12288) goto L6;
        com.ycloud.toolbox.log.c.e(e, r4 + ": EGL error: 0x" + Integer.toHexString(r0));
        return;
    }

    private static String d(String r1, int r2) {
        return r1 + " failed, error:" + r2;
    }

    private EGLConfig e(int r14, int r15) {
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
        com.ycloud.toolbox.log.c.e(e, "unable to find RGB8888 / " + r15 + " EGLConfig");
        return null;
    L14:
        return r16[0];
    L5:
        r2 = 4;
        goto L6
    }

    private void n(String r2) {
        o(r2, EGL14.eglGetError());
    }

    private static void o(String r3, int r4) {
        String r5 = d(r3, r4);
        com.ycloud.toolbox.log.c.d(e, "throwEglException tid=" + Thread.currentThread().getId() + " " + r5);
    }

    protected EGLSurface b(int r4, int r5) {
        EGLSurface r6 = EGL14.eglCreatePbufferSurface(this.a, this.c, new int[]{12375, r4, 12374, r5, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (r6 != null) goto L5;
        n("surface was null");
    L5:
        return r6;
    }

    protected EGLSurface c(Object r8) {
        if ((r8 instanceof Surface) == false) goto L5;
    L7:
        int[] r2 = {12344};
        EGLSurface r3 = EGL14.EGL_NO_SURFACE;
        r3 = EGL14.eglCreateWindowSurface(this.a, this.c, r8, r2, 0);     // Catch: IllegalArgumentException -> L10
    L12:
        a("eglCreateWindowSurface");
        if (r3 != EGL14.EGL_NO_SURFACE) goto L15;
        n("surface was null");
    L15:
        return r3;
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.f(e, "eglCreateWindowSurface", new Object[]{e});
        goto L12
    L5:
        if ((r8 instanceof SurfaceTexture) == true) goto L7;
        n("invalid surface: " + r8);
        goto L7
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public g createSurfaceBase() {
        return new d(this);
    }

    public void f(g r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r2 instanceof d) == false) goto L7;
        g(((d) r2).b());
        return;
    L7:
        n("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    }

    protected void finalize() throws Throwable {
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    L3:
        if (this.a == EGL14.EGL_NO_DISPLAY) goto L5;
        com.ycloud.toolbox.log.c.v(e, "EglCore was not explicitly released -- state may be leaked");     // Catch: Throwable -> L7
        release();     // Catch: Throwable -> L7
    L5:
        super.finalize();
    }

    protected void g(EGLSurface r4) {
        EGLDisplay r0 = this.a;
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L8;
        String r5 = e;
        String r1 = "makeCurrent w/o display";
    L5:
        com.ycloud.toolbox.log.c.e(r5, r1);
        return;
    L8:
        if (r4 == EGL14.EGL_NO_SURFACE) goto L16;
        EGLContext r2 = this.b;
        if (r2 == EGL14.EGL_NO_CONTEXT) goto L16;
        if (EGL14.eglMakeCurrent(r0, r4, r4, r2) == true) goto L17;
        n("eglMakeCurrent failed");
        return;
    L17:
        return;
    L16:
        r5 = e;
        r1 = "makeCurrent error no_surface and haveContext";
        goto L5
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public Object getEglContext() {
        return this.b;
    }

    public void h() {
    }

    protected void i(EGLSurface r4) {
        EGLDisplay r0 = this.a;
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L11;
        com.ycloud.toolbox.log.c.l(e, "releaseSurface w/o display");
        return;
    L11:
        com.ycloud.toolbox.log.c.j(this, "[GlUtil] releaseSurface success? " + EGL14.eglDestroySurface(r0, r4));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(e, "eglDestroySurface exception:" + e.getMessage());
    }

    public void j(g r2, long r3) {
        if (r2 != null) goto L4;
    L6:
        if (r2 == null) goto L10;
        n("EGL version error, drawSurface is not getInstance of EglSurfaceBase");
        return;
    L10:
        return;
    L4:
        if ((r2 instanceof d) == false) goto L6;
        k(((d) r2).b(), r3);
    }

    @TargetApi(18)
    protected void k(EGLSurface r2, long r3) {
        EGLExt.eglPresentationTimeANDROID(this.a, r2, r3);
    }

    public boolean l(g r2) {
        if (r2 != null) goto L4;
    L7:
        n("EGL version error, drawSurface is not getInstance of EglSurfaceBase");
        return false;
    L4:
        if ((r2 instanceof d) == false) goto L7;
        return m(((d) r2).b());
    }

    protected boolean m(EGLSurface r3) {
        EGLDisplay r0 = this.a;
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L7;
        com.ycloud.toolbox.log.c.l(e, "releaseSurface w/o display");
        return false;
    L7:
        return EGL14.eglSwapBuffers(r0, r3);
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public void release() {
        EGLDisplay r0 = this.a;
        if (r0 == EGL14.EGL_NO_DISPLAY) goto L5;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(this.a, this.b);
        EGL14.eglTerminate(this.a);
    L5:
        this.a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.c = null;
    }
}
