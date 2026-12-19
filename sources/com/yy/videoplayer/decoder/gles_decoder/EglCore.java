package com.yy.videoplayer.decoder.gles_decoder;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
public final class EglCore {
    private EGLConfig mEGLConfig;
    private EGLContext mEGLContext;
    private EGLDisplay mEGLDisplay;
    private int mGlVersion;

    public EglCore() {
        this(null, 0);
    }

    public EglCore(EGLContext r9, int r10) {
        EGLDisplay r0 = EGL14.EGL_NO_DISPLAY;
        this.mEGLDisplay = r0;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mGlVersion = -1;
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L31;
        if (r9 != null) goto L6;
        r9 = EGL14.EGL_NO_CONTEXT;
    L6:
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        this.mEGLDisplay = r1;
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L29;
        int[] r3 = new int[2];
        if (EGL14.eglInitialize(r1, r3, 0, r3, 1) == true) goto L11;
        this.mEGLDisplay = null;
        throw new RuntimeException("unable to initialize EGL14");
    L11:
        if ((r10 & 2) == 0) goto L18;
        EGLConfig r2 = getConfig(r10, 3);
        if (r2 == null) goto L18;
        EGLContext r5 = EGL14.eglCreateContext(this.mEGLDisplay, r2, r9, new int[]{12440, 3, 12344}, 0);
        if (EGL14.eglGetError() != 12288) goto L18;
        this.mEGLConfig = r2;
        this.mEGLContext = r5;
        this.mGlVersion = 3;
    L18:
        if (this.mEGLContext != EGL14.EGL_NO_CONTEXT) goto L24;
        EGLConfig r11 = getConfig(r10, 2);
        if (r11 == null) goto L23;
        EGLContext r12 = EGL14.eglCreateContext(this.mEGLDisplay, r11, r9, new int[]{12440, 2, 12344}, 0);
        checkEglError("eglCreateContext");
        this.mEGLConfig = r11;
        this.mEGLContext = r12;
        this.mGlVersion = 2;
        goto L24
    L23:
        throw new RuntimeException("Unable to find a suitable EGLConfig");
    L24:
        int[] r13 = new int[1];
        EGL14.eglQueryContext(this.mEGLDisplay, this.mEGLContext, 12440, r13, 0);
        n.e(this, "[Util    ]", "EGLContext created, client version:" + r13[0]);
        return;
    L29:
        throw new RuntimeException("unable to get EGL14 display");
    L31:
        throw new RuntimeException("EGL already set up");
    }

    private void checkEglError(String r4) {
        int r0 = EGL14.eglGetError();
        if (r0 != 12288) goto L6;
        return;
    L6:
        throw new RuntimeException(r4 + ": EGL error: 0x" + Integer.toHexString(r0));
    }

    private EGLConfig getConfig(int r14, int r15) {
        if (r15 < 3) goto L5;
        int r2 = 68;
    L6:
        int[] r5 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, r2, 12344, 0, 12344};
        if ((r14 & 1) == 0) goto L9;
        r5[10] = 12610;
        r5[11] = 1;
    L9:
        EGLConfig[] r16 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.mEGLDisplay, r5, 0, r16, 0, 1, new int[1], 0) == true) goto L14;
        n.p(this, "[Util    ]", "unable to find RGB8888 / " + r15 + " EGLConfig");
        return null;
    L14:
        return r16[0];
    L5:
        r2 = 4;
        goto L6
    }

    public static void logCurrent(String r5) {
        n.e(null, "[Util    ]", "Current EGL (" + r5 + "), display:" + EGL14.eglGetCurrentDisplay() + ", context:" + EGL14.eglGetCurrentContext() + ", surface:" + EGL14.eglGetCurrentSurface(12377));
    }

    public boolean checkCurrentEgl(EGLSurface r5) {
        EGLDisplay r0 = EGL14.eglGetCurrentDisplay();
        EGLContext r1 = EGL14.eglGetCurrentContext();
        EGLSurface r2 = EGL14.eglGetCurrentSurface(12377);
        if (this.mEGLDisplay.equals(r0) == true) goto L5;
    L11:
        logCurrent("used:" + r5);
        return false;
    L5:
        if (this.mEGLContext.equals(r1) == false) goto L11;
        if (r5.equals(r2) == false) goto L11;
        return true;
    }

    public EGLSurface createOffscreenSurface(int r4, int r5) {
        EGLSurface r6 = EGL14.eglCreatePbufferSurface(this.mEGLDisplay, this.mEGLConfig, new int[]{12375, r4, 12374, r5, 12344}, 0);
        checkEglError("eglCreatePbufferSurface");
        if (r6 == null) goto L7;
        n.e(this, "[Util    ]", "createOffscreenSurface:" + r6);
        return r6;
    L7:
        throw new RuntimeException("surface was null");
    }

    public EGLSurface createWindowSurface(Object r5) {
        if ((r5 instanceof Surface) == false) goto L5;
    L9:
        EGLSurface r6 = EGL14.eglCreateWindowSurface(this.mEGLDisplay, this.mEGLConfig, r5, new int[]{12344}, 0);
        checkEglError("eglCreateWindowSurface");
        if (r6 == null) goto L14;
        n.e(this, "[Util    ]", "createWindowSurface:" + r6);
        return r6;
    L14:
        throw new RuntimeException("surface was null");
    L5:
        if ((r5 instanceof SurfaceTexture) == true) goto L9;
        throw new RuntimeException("invalid surface: " + r5);
    }

    protected void finalize() throws Throwable {
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    L3:
        if (this.mEGLDisplay == EGL14.EGL_NO_DISPLAY) goto L5;
        n.p(this, "[Util    ]", "WARNING: EglCore was not explicitly released -- state may be leaked");     // Catch: Throwable -> L7
        release();     // Catch: Throwable -> L7
    L5:
        super.finalize();
    }

    public int getGlVersion() {
        return this.mGlVersion;
    }

    public boolean isCurrent(EGLSurface r3) {
        if (this.mEGLContext.equals(EGL14.eglGetCurrentContext()) == true) goto L5;
    L7:
        return false;
    L5:
        if (r3.equals(EGL14.eglGetCurrentSurface(12377)) == false) goto L7;
        return true;
    }

    public void makeCurrent(EGLSurface r3) {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
        n.e(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L5:
        checkEglError("eglMakeCurrent");
        if (EGL14.eglMakeCurrent(this.mEGLDisplay, r3, r3, this.mEGLContext) == false) goto L8;
        return;
    L8:
        EGL14.eglGetError();
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public void makeCurrent(EGLSurface r3, EGLSurface r4) {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) goto L6;
        n.e(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L6:
        if (EGL14.eglMakeCurrent(this.mEGLDisplay, r3, r4, this.mEGLContext) == false) goto L9;
        return;
    L9:
        throw new RuntimeException("eglMakeCurrent(draw,read) failed");
    }

    public void makeNothingCurrent() {
        EGLDisplay r0 = this.mEGLDisplay;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        if (EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT) == false) goto L6;
        return;
    L6:
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public String queryString(int r2) {
        return EGL14.eglQueryString(this.mEGLDisplay, r2);
    }

    public int querySurface(EGLSurface r4, int r5) {
        int[] r0 = new int[1];
        EGL14.eglQuerySurface(this.mEGLDisplay, r4, r5, r0, 0);
        return r0[0];
    }

    public void release() {
        EGLDisplay r0 = this.mEGLDisplay;
        if (r0 == EGL14.EGL_NO_DISPLAY) goto L5;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
        EGL14.eglTerminate(this.mEGLDisplay);
    L5:
        this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mEGLConfig = null;
    }

    public void releaseSurface(EGLSurface r2) {
        EGL14.eglDestroySurface(this.mEGLDisplay, r2);
    }

    public void setPresentationTime(EGLSurface r2, long r3) {
        EGLExt.eglPresentationTimeANDROID(this.mEGLDisplay, r2, r3);
    }

    public boolean swapBuffers(EGLSurface r2) {
        return EGL14.eglSwapBuffers(this.mEGLDisplay, r2);
    }
}
