package com.applovin.impl;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class l7 implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] h = null;
    private final Handler a;
    private final int[] b;
    private EGLDisplay c;
    private EGLContext d;
    private EGLSurface f;
    private SurfaceTexture g;

    static /* synthetic */ class a {
    }

    public static final class b extends RuntimeException {
        private b(String r1) {
            super(r1);
        }

        /* synthetic */ b(String r1, a r2) {
            this(r1);
        }
    }

    public interface c {
    }

    static {
        h = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public l7(Handler r2) {
        this(r2, null);
    }

    public l7(Handler r1, c r2) {
        this.a = r1;
        this.b = new int[1];
    }

    private static EGLConfig a(EGLDisplay r11) {
        EGLConfig[] r9 = new EGLConfig[1];
        int[] r10 = new int[1];
        boolean r12 = EGL14.eglChooseConfig(r11, h, 0, r9, 0, 1, r10, 0);
        if (r12 == false) goto L10;
        if (r10[0] <= 0) goto L10;
        EGLConfig r2 = r9[0];
        if (r2 == null) goto L10;
        return r2;
    L10:
        throw new b(yp.a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(r12), Integer.valueOf(r10[0]), r9[0]}), null);
    }

    private static EGLContext a(EGLDisplay r2, EGLConfig r3, int r4) {
        if (r4 != 0) goto L4;
        int[] r5 = {12440, 2, 12344};
    L5:
        EGLContext r6 = EGL14.eglCreateContext(r2, r3, EGL14.EGL_NO_CONTEXT, r5, 0);
        if (r6 == null) goto L8;
        return r6;
    L8:
        String r7 = "eglCreateContext failed";
        throw new b(r7, null);
    L4:
        r5 = new int[]{12440, 2, 12992, 1, 12344};
        goto L5
    }

    private static EGLSurface a(EGLDisplay r2, EGLConfig r3, EGLContext r4, int r5) {
        a r0 = null;
        if (r5 != 1) goto L6;
        EGLSurface r6 = EGL14.EGL_NO_SURFACE;
    L12:
        if (EGL14.eglMakeCurrent(r2, r6, r6, r4) == false) goto L15;
        return r6;
    L15:
        throw new b("eglMakeCurrent failed", r0);
    L6:
        if (r5 != 2) goto L8;
        int[] r7 = {12375, 1, 12374, 1, 12992, 1, 12344};
    L9:
        r6 = EGL14.eglCreatePbufferSurface(r2, r3, r7, 0);
        if (r6 != null) goto L12;
        throw new b("eglCreatePbufferSurface failed", r0);
    L8:
        r7 = new int[]{12375, 1, 12374, 1, 12344};
        goto L9
    }

    private void a() {
    }

    private static void a(int[] r2) {
        GLES20.glGenTextures(1, r2, 0);
        z9.a();
    }

    private static EGLDisplay b() {
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        a r2 = null;
        if (r1 == null) goto L10;
        int[] r3 = new int[2];
        if (EGL14.eglInitialize(r1, r3, 0, r3, 1) == false) goto L8;
        return r1;
    L8:
        throw new b("eglInitialize failed", r2);
    L10:
        throw new b("eglGetDisplay failed", r2);
    }

    public void a(int r4) {
        EGLDisplay r0 = b();
        this.c = r0;
        EGLConfig r1 = a(r0);
        EGLContext r2 = a(this.c, r1, r4);
        this.d = r2;
        this.f = a(this.c, r1, r2, r4);
        a(this.b);
        SurfaceTexture r5 = new SurfaceTexture(this.b[0]);
        this.g = r5;
        r5.setOnFrameAvailableListener(this);
    }

    public SurfaceTexture c() {
        return (SurfaceTexture) a1.a(this.g);
    }

    public void d() {
        this.a.removeCallbacks(this);
        SurfaceTexture r2 = this.g;     // Catch: Throwable -> L29
        if (r2 == null) goto L6;
        r2.release();     // Catch: Throwable -> L29
        GLES20.glDeleteTextures(1, this.b, 0);     // Catch: Throwable -> L29
    L6:
        EGLDisplay r3 = this.c;
        if (r3 != null) goto L9;
    L11:
        EGLSurface r4 = this.f;
        if (r4 != null) goto L14;
    L16:
        EGLContext r5 = this.d;
        if (r5 == null) goto L20;
        EGL14.eglDestroyContext(this.c, r5);
    L20:
        if (yp.a < 19) goto L22;
        EGL14.eglReleaseThread();
    L22:
        EGLDisplay r0 = this.c;
        if (r0 != null) goto L25;
    L27:
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = null;
        return;
    L25:
        if (r0.equals(EGL14.EGL_NO_DISPLAY) == true) goto L27;
        EGL14.eglTerminate(this.c);
        goto L27
    L14:
        if (r4.equals(EGL14.EGL_NO_SURFACE) == true) goto L16;
        EGL14.eglDestroySurface(this.c, this.f);
        goto L16
    L9:
        if (r3.equals(EGL14.EGL_NO_DISPLAY) == true) goto L11;
        EGLDisplay r6 = this.c;
        EGLSurface r7 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r6, r7, r7, EGL14.EGL_NO_CONTEXT);
    L29:
        th = move-exception;
        EGLDisplay r8 = this.c;
        if (r8 != null) goto L33;
    L35:
        EGLSurface r9 = this.f;
        if (r9 != null) goto L38;
    L40:
        EGLContext r10 = this.d;
        if (r10 == null) goto L44;
        EGL14.eglDestroyContext(this.c, r10);
    L44:
        if (yp.a < 19) goto L46;
        EGL14.eglReleaseThread();
    L46:
        EGLDisplay r1 = this.c;
        if (r1 != null) goto L49;
    L51:
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = null;
        throw th;
    L49:
        if (r1.equals(EGL14.EGL_NO_DISPLAY) == true) goto L51;
        EGL14.eglTerminate(this.c);
        goto L51
    L38:
        if (r9.equals(EGL14.EGL_NO_SURFACE) == true) goto L40;
        EGL14.eglDestroySurface(this.c, this.f);
        goto L40
    L33:
        if (r8.equals(EGL14.EGL_NO_DISPLAY) == true) goto L35;
        EGLDisplay r11 = this.c;
        EGLSurface r12 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r11, r12, r12, EGL14.EGL_NO_CONTEXT);
        goto L35
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r1) {
        this.a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
        SurfaceTexture r0 = this.g;
        if (r0 == null) goto L9;
        r0.updateTexImage();     // Catch: RuntimeException -> L6
        return;
    L10:
        return;
    }
}
