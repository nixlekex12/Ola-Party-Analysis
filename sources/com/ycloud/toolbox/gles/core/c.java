package com.ycloud.toolbox.gles.core;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes5.dex */
public class c implements f {
    private static final String e = "c";
    private EGL10 a;
    private EGLContext b;
    private EGLDisplay c;
    private EGLConfig d;

    static {
    }

    protected c() {
        EGL10 r0 = (EGL10) EGLContext.getEGL();
        this.a = r0;
        EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c = r1;
        if (r1 != EGL10.EGL_NO_DISPLAY) goto L5;
        o("eglGetDisplay failed");
    L5:
        EGL10 r2 = this.a;
        EGLDisplay r3 = this.c;
        if (r2.eglInitialize(r3, new int[2]) == true) goto L8;
        o("eglInitialize failed");
    L8:
        this.d = b(this.a, this.c);
        com.ycloud.toolbox.log.c.l(e, "EGLContext khronos created");
    }

    private void a(String r3) {
        int r0 = this.a.eglGetError();
        if (r0 == 12288) goto L6;
        o(r3 + ": EGL error: 0x" + Integer.toHexString(r0));
        return;
    }

    private int[] f(int[] r5) {
        int r0 = r5.length;
        int[] r1 = new int[r0 + 2];
        int r2 = r0 - 1;
        System.arraycopy(r5, 0, r1, 0, r2);
        r1[r2] = 12352;
        r1[r0] = 4;
        r1[r0 + 1] = 12344;
        return r1;
    }

    private int g(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
        int[] r0 = new int[1];
        if (r2.eglGetConfigAttrib(r3, r4, r5, r0) == true) goto L5;
        return r6;
    L5:
        return r0[0];
    }

    private static String h(String r1, int r2) {
        return r1 + " failed, error:" + r2;
    }

    private void o(String r2) {
        p(r2, this.a.eglGetError());
    }

    private static void p(String r3, int r4) {
        String r5 = h(r3, r4);
        com.ycloud.toolbox.log.c.d(e, "throwEglException tid=" + Thread.currentThread().getId() + " " + r5);
    }

    public EGLConfig b(EGL10 r10, EGLDisplay r11) {
        int[] r0 = f(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344});
        int[] r7 = new int[1];
        if (r10.eglChooseConfig(r11, r0, null, 0, r7) == true) goto L5;
        o("eglChooseConfig failed");
    L5:
        int r5 = r7[0];
        if (r5 > 0) goto L8;
        o("No configs match configSpec");
    L8:
        EGLConfig[] r8 = new EGLConfig[r5];
        if (r10.eglChooseConfig(r11, r0, r8, r5, r7) == true) goto L11;
        o("eglChooseConfig#2 failed");
    L11:
        EGLConfig r1 = e(r10, r11, r8);
        if (r1 != null) goto L14;
        o("No config chosen");
    L14:
        EGLContext r2 = EGL10.EGL_NO_CONTEXT;
        this.b = r10.eglCreateContext(r11, r1, r2, new int[]{12440, 2, 12344});
        return r1;
    }

    protected EGLSurface c(int r4, int r5) {
        EGLSurface r6 = this.a.eglCreatePbufferSurface(this.c, this.d, new int[]{12375, r4, 12374, r5, 12344});
        a("eglCreatePbufferSurface");
        if (r6 != null) goto L5;
        o("surface was null");
    L5:
        return r6;
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public g createSurfaceBase() {
        return new e(this);
    }

    protected EGLSurface d(Object r7) {
        if ((r7 instanceof Surface) == false) goto L5;
    L9:
        EGLSurface r1 = EGL10.EGL_NO_SURFACE;
        r1 = this.a.eglCreateWindowSurface(this.c, this.d, r7, null);     // Catch: IllegalArgumentException -> L12
    L14:
        a("eglCreateWindowSurface");
        if (r1 != EGL10.EGL_NO_SURFACE) goto L17;
        o("surface was null");
    L17:
        return r1;
    L12:
        e = move-exception;
        com.ycloud.toolbox.log.c.f("DefaultWindow", "eglCreateWindowSurface", new Object[]{e});
        goto L14
    L5:
        if ((r7 instanceof SurfaceTexture) == true) goto L9;
        if ((r7 instanceof SurfaceHolder) == true) goto L9;
        o("invalid surface: " + r7);
        goto L9
    }

    public EGLConfig e(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
        int r0 = r15.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        EGLConfig r8 = r15[r1];
        int r9 = g(r13, r14, r8, 12324, 0);
        int r10 = g(r13, r14, r8, 12323, 0);
        int r11 = g(r13, r14, r8, 12322, 0);
        int r2 = g(r13, r14, r8, 12321, 0);
        if (r9 != 8) goto L10;
        if (r10 != 8) goto L10;
        if (r11 != 8) goto L10;
        if (r2 != 8) goto L10;
        return r8;
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return null;
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public Object getEglContext() {
        return this.b;
    }

    public void i(g r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r2 instanceof e) == false) goto L7;
        j(((e) r2).b());
        return;
    L7:
        o("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    }

    protected void j(EGLSurface r4) {
        EGLDisplay r0 = this.c;
        if (r0 != EGL10.EGL_NO_DISPLAY) goto L7;
        com.ycloud.toolbox.log.c.e(this, "NOTE: makeCurrent w/o display");
        return;
    L7:
        if (r4 == EGL10.EGL_NO_SURFACE) goto L15;
        EGLContext r1 = this.b;
        if (r1 == EGL10.EGL_NO_CONTEXT) goto L15;
        if (this.a.eglMakeCurrent(r0, r4, r4, r1) == true) goto L17;
        o("eglMakeCurrent failed");
        return;
    L17:
        return;
    L15:
        com.ycloud.toolbox.log.c.e(e, "makeCurrent error no_surface and haveContext");
    }

    public void k() {
    }

    protected void l(EGLSurface r3) {
        EGL10 r0 = this.a;
        r0.eglDestroySurface(r0.eglGetCurrentDisplay(), r3);
    }

    public boolean m(g r2) {
        if (r2 != null) goto L4;
    L7:
        if (r2 == null) goto L11;
        o("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
        return false;
    L11:
        return false;
    L4:
        if ((r2 instanceof e) == false) goto L7;
        return n(((e) r2).b());
    }

    protected boolean n(EGLSurface r3) {
        if (r3 != EGL10.EGL_NO_SURFACE) goto L6;
        return false;
    L6:
        EGL10 r0 = this.a;
        return r0.eglSwapBuffers(r0.eglGetCurrentDisplay(), r3);
    }

    @Override // com.ycloud.toolbox.gles.core.f
    public void release() {
        EGLDisplay r0 = this.c;
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L5;
        EGL10 r1 = this.a;
        EGLSurface r2 = EGL10.EGL_NO_SURFACE;
        r1.eglMakeCurrent(r0, r2, r2, EGL10.EGL_NO_CONTEXT);
        this.a.eglDestroyContext(this.c, this.b);
        this.a.eglTerminate(this.c);
    L5:
        this.c = EGL10.EGL_NO_DISPLAY;
        this.b = EGL10.EGL_NO_CONTEXT;
        this.d = null;
    }
}
