package com.tencent.monet.a;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class d {
    public static int a(EGLDisplay r2, @NonNull EGLSurface r3, int r4) {
        if (r2 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "querySurface failed, no init!");
        return 0;
    L6:
        int[] r0 = new int[1];
        if (EGL14.eglQuerySurface(r2, r3, r4, r0, 0) == true) goto L9;
        return 0;
    L9:
        return r0[0];
    }

    @Nullable
    private static EGLConfig b(@NonNull EGLDisplay r2) {
        EGLConfig r0 = a.a(r2, 3);
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.g("MonetEGL14Utils", "create openGL ES 3.0 failed, try 2.0");
        return a.a(r2, 2);
    L6:
        return r0;
    }

    @Nullable
    private static EGLContext c(@NonNull EGLDisplay r2, @NonNull EGLConfig r3, @Nullable EGLContext r4) {
        if (r4 != null) goto L4;
        r4 = EGL14.EGL_NO_CONTEXT;
    L4:
        EGLContext r0 = d(r2, r3, r4, 3);
        if (r0 != EGL14.EGL_NO_CONTEXT) goto L8;
        com.tencent.monet.e.b.g("MonetEGL14Utils", "eglCreateContext OpenGL ES 3.0 failed! try OpenGL ES 2.0");
        return d(r2, r3, r4, 2);
    L8:
        return r0;
    }

    private static EGLContext d(EGLDisplay r4, @NonNull EGLConfig r5, EGLContext r6, int r7) {
        if (r4 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "create createEglContext failed!");
        return null;
    L6:
        EGLContext r8 = EGL14.eglCreateContext(r4, r5, r6, new int[]{12440, r7, 12344}, 0);
        com.tencent.monet.e.b.f("MonetEGL14Utils", "create createEglContext!");
        return r8;
    }

    @Nullable
    private static EGLDisplay e() {
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        if (r1 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "eglGetDisplay failed!");
        return null;
    L6:
        int[] r2 = new int[2];
        if (EGL14.eglInitialize(r1, r2, 0, r2, 1) == true) goto L10;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "eglInitialize failed!");
        EGL14.eglTerminate(r1);
        return null;
    L10:
        com.tencent.monet.e.b.f("MonetEGL14Utils", "gl version major:" + r2[0] + ":minor:" + r2[1]);
        return r1;
    }

    @Nullable
    public static EGLSurface f(@NonNull EGLDisplay r3, @NonNull EGLConfig r4) {
        if (r3 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "create eglCreatePbufferSurface failed!");
        return null;
    L6:
        EGLSurface r5 = EGL14.eglCreatePbufferSurface(r3, r4, new int[]{12375, TJ.FLAG_FORCESSE3, 12374, TJ.FLAG_FORCESSE3, 12344}, 0);
        com.tencent.monet.e.b.f("MonetEGL14Utils", "create createOffScreenEglSurface!");
        return r5;
    }

    @Nullable
    public static EGLSurface g(EGLDisplay r4, @NonNull EGLConfig r5, @NonNull Surface r6) {
        if (r4 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "create createWindowSurface failed!");
        return null;
    L6:
        EGLSurface r7 = EGL14.eglCreateWindowSurface(r4, r5, r6, new int[]{12344}, 0);
        com.tencent.monet.e.b.f("MonetEGL14Utils", "create createWindowSurface!");
        return r7;
    }

    @Nullable
    public static b h(EGLContext r6) {
        EGL14.eglBindAPI(12448);
        EGLDisplay r0 = e();
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "initEGLDisplay failed!");
        return null;
    L6:
        EGLConfig r3 = b(r0);
        if (r3 != null) goto L10;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "getEglConfig failed! err=" + EGL14.eglGetError());
        EGL14.eglTerminate(r0);
        return null;
    L10:
        EGLContext r7 = c(r0, r3, r6);
        if (r7 != EGL14.EGL_NO_CONTEXT) goto L14;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "eglCreateContext create failed! err=" + EGL14.eglGetError());
        EGL14.eglTerminate(r0);
        return null;
    L14:
        EGLSurface r4 = f(r0, r3);
        if (r4 != EGL14.EGL_NO_SURFACE) goto L19;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "createOffScreenEglSurface failed! err=" + EGL14.eglGetError());
        EGL14.eglDestroyContext(r0, r7);
        EGL14.eglTerminate(r0);
        return null;
    L19:
        if (EGL14.eglMakeCurrent(r0, r4, r4, r7) == true) goto L22;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "eglMadeCurrent failed!err=" + EGL14.eglGetError());
        EGL14.eglDestroySurface(r0, r4);
        EGL14.eglDestroyContext(r0, r7);
        EGL14.eglTerminate(r0);
        return null;
    L22:
        com.tencent.monet.e.b.f("MonetEGL14Utils", "eglContext init success!");
        b r1 = new b(r0, r7, r3);
        r1.b(r4);
        return r1;
    }

    public static void i(EGLDisplay r1, @NonNull EGLSurface r2) {
        if (r1 != EGL14.EGL_NO_DISPLAY) goto L6;
        com.tencent.monet.e.b.c("MonetEGL14Utils", "swapEglBuffer failed!");
        return;
    L6:
        EGL14.eglSwapBuffers(r1, r2);
    }

    public static void j(@NonNull b r4) {
        com.tencent.monet.e.b.f("MonetEGL14Utils", "releaseEglContext start!");
        EGLDisplay r1 = r4.d();
        EGLSurface r2 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r1, r2, r2, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(r4.d(), r4.e());
        EGL14.eglDestroyContext(r4.d(), r4.c());
        EGL14.eglTerminate(r4.d());
        EGL14.eglReleaseThread();
        com.tencent.monet.e.b.f("MonetEGL14Utils", "releaseEglContext end");
    }

    public static boolean k(EGLDisplay r3, EGLContext r4, @NonNull EGLSurface r5, EGLSurface r6) {
        if (r3 != EGL14.EGL_NO_DISPLAY) goto L7;
        String r7 = "switchElgContext failed, no init!";
    L5:
        com.tencent.monet.e.b.c("MonetEGL14Utils", r7);
        return false;
    L7:
        EGLSurface r0 = EGL14.EGL_NO_SURFACE;
        if (r6 != r0) goto L10;
        r7 = "switchElgContext failed, eglSurface invalid!";
        goto L5
    L10:
        EGL14.eglMakeCurrent(r3, r0, r0, r4);
        EGL14.eglDestroySurface(r3, r5);
        EGL14.eglMakeCurrent(r3, r6, r6, r4);
        return true;
    }
}
