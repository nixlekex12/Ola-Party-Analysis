package com.yy.transvod.player.opengles;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.transvod.player.log.TLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(17)
final class EglCore implements IEglCore {
    private static final int[] CONFIG_ARRTIBS = null;
    private static final int[] CONTEXT_ATTRIBS = null;
    private static final int[] PBUFFER_SURFACE_ARRTIBS = null;
    private static final String TAG = "EglCore";
    private static final int[] WINDOW_SURFACE_ARRTIBS = null;
    private final AtomicBoolean mAvailable;
    private EGLConfig mEglConfig;
    private EGLContext mEglContext;
    private EGLDisplay mEglDisplay;
    private EGLSurface mEglSurface;
    private boolean mUseWindowSurface;

    static {
        CONFIG_ARRTIBS = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};
        CONTEXT_ATTRIBS = new int[]{12440, 2, 12344};
        PBUFFER_SURFACE_ARRTIBS = new int[]{12375, 1, 12374, 1, 12417, 12380, 12416, 12380, 12344};
        WINDOW_SURFACE_ARRTIBS = new int[]{12344};
    }

    EglCore() {
        this.mAvailable = new AtomicBoolean(false);
        this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEglContext = EGL14.EGL_NO_CONTEXT;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mEglConfig = null;
        this.mUseWindowSurface = true;
    }

    private boolean shouldReleaseThread() {
        return false;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean available() {
        return this.mAvailable.get();
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean createSurface(Object r7) {
        TLog.info(this, "EglCore.createSurface enter.");
        if (this.mEglDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
    L24:
        TLog.info(this, "EglCore.createSurface leave.");
        if (this.mEglSurface != EGL14.EGL_NO_SURFACE) goto L31;
        return false;
    L31:
        return true;
    L5:
        if (this.mEglConfig == null) goto L24;
        if (r7 != null) goto L29;
    L16:
        EGLSurface r8 = EGL14.eglCreatePbufferSurface(this.mEglDisplay, this.mEglConfig, PBUFFER_SURFACE_ARRTIBS, 0);     // Catch: Exception -> L22
        this.mEglSurface = r8;     // Catch: Exception -> L22
        if (r8 != EGL14.EGL_NO_SURFACE) goto L19;
        TLog.error(this, String.format("EGL14.eglCreatePbufferSurface() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(EGL14.eglGetError())}));     // Catch: Exception -> L22
    L19:
        this.mUseWindowSurface = false;     // Catch: Exception -> L22
        String r9 = "EGL14.eglCreatePbufferSurface() = " + this.mEglSurface;     // Catch: Exception -> L22
    L15:
        TLog.info(this, r9);     // Catch: Exception -> L22
        this.mAvailable.set(makeCurrent(true, true));     // Catch: Exception -> L22
    L22:
        e = move-exception;
        TLog.info(this, "EGL14.eglCreateWindowSurface() = " + e.toString());
        goto L24
    L29:
        if (isSurfaceValid(r7) == false) goto L16;
        EGLSurface r10 = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, r7, WINDOW_SURFACE_ARRTIBS, 0);     // Catch: Exception -> L22
        this.mEglSurface = r10;     // Catch: Exception -> L22
        if (r10 != EGL14.EGL_NO_SURFACE) goto L14;
        TLog.error(this, String.format("EGL14.eglCreateWindowSurface() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(EGL14.eglGetError())}));     // Catch: Exception -> L22
    L14:
        this.mUseWindowSurface = true;     // Catch: Exception -> L22
        r9 = "EGL14.eglCreateWindowSurface() = " + this.mEglSurface;     // Catch: Exception -> L22
        goto L15
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void destroySurface() {
        TLog.info(this, "EglCore.destroySurface enter. mEglDisplay = " + this.mEglDisplay + " mEglSurface = " + this.mEglSurface);
        this.mAvailable.set(false);
        if (this.mEglDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
    L7:
        TLog.info(this, "EglCore.destroySurface  leave.");
        return;
    L5:
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) goto L7;
        makeCurrent(false, false);
        EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public int getDisplayHeight() {
        int[] r0 = new int[1];
        EGLDisplay r1 = this.mEglDisplay;
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L10;
        EGLSurface r2 = this.mEglSurface;
        if (r2 == EGL14.EGL_NO_SURFACE) goto L10;
        if (EGL14.eglQuerySurface(r1, r2, 12374, r0, 0) == false) goto L10;
        return r0[0];
    L10:
        return 0;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public int getDisplayWidth() {
        int[] r0 = new int[1];
        EGLDisplay r1 = this.mEglDisplay;
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L10;
        EGLSurface r2 = this.mEglSurface;
        if (r2 == EGL14.EGL_NO_SURFACE) goto L10;
        if (EGL14.eglQuerySurface(r1, r2, 12375, r0, 0) == false) goto L10;
        return r0[0];
    L10:
        return 0;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public Object getEglContext() {
        return this.mEglContext;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public int getSurfaceType() {
        return !this.mUseWindowSurface ? 1 : 0;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean isSurfaceValid(Object r2) {
        if ((r2 instanceof SurfaceHolder) == false) goto L7;
        return ((SurfaceHolder) r2).getSurface().isValid();
    L7:
        if ((r2 instanceof SurfaceView) == false) goto L11;
        return ((SurfaceView) r2).getHolder().getSurface().isValid();
    L11:
        if ((r2 instanceof Surface) == true) goto L13;
        TLog.error(this, "param surface is invalid.");
        return false;
    L13:
        return ((Surface) r2).isValid();
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean makeCurrent(boolean r6, boolean r7) {
        if (this.mEglDisplay == EGL14.EGL_NO_DISPLAY) goto L22;
        if (r6 == false) goto L6;
        EGLSurface r0 = this.mEglSurface;
    L7:
        if (r7 == false) goto L9;
        EGLContext r1 = this.mEglContext;
    L11:
        if (r0 == EGL14.EGL_NO_SURFACE) goto L13;
    L15:
        TLog.info(this, String.format("EGL14.eglMakeCurrent() surface(%s) = %s, context(%s) = %s", new Object[]{Boolean.valueOf(r6), r0, Boolean.valueOf(r7), r1}));
        boolean r8 = EGL14.eglMakeCurrent(this.mEglDisplay, r0, r0, r1);
        if (r8 == true) goto L21;
        int r9 = EGL14.eglGetError();
        if (r9 == 12288) goto L21;
        TLog.error(this, String.format("EGL14.eglMakeCurrent() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(r9)}));
    L21:
        return r8;
    L13:
        if (r1 == EGL14.EGL_NO_CONTEXT) goto L15;
        return true;
    L9:
        r1 = EGL14.EGL_NO_CONTEXT;
        goto L11
    L6:
        r0 = EGL14.EGL_NO_SURFACE;
        goto L7
    L22:
        return false;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void release() {
        TLog.info(this, "EglCore.release enter.");
        if (this.mEglDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
    L20:
        this.mEglConfig = null;
        this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEglContext = EGL14.EGL_NO_CONTEXT;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mAvailable.set(false);
        TLog.info(this, "EglCore.release leave.");
        return;
    L5:
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) goto L9;
        makeCurrent(false, false);
        if (EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface) == true) goto L9;
        TLog.error(this, "EGL14.eglDestroySurface");
    L9:
        EGLContext r0 = this.mEglContext;
        if (r0 == EGL14.EGL_NO_CONTEXT) goto L15;
        if (EGL14.eglDestroyContext(this.mEglDisplay, r0) == true) goto L15;
        TLog.error(this, "EGL14.eglDestroyContext");
    L15:
        if (shouldReleaseThread() == false) goto L18;
        EGL14.eglReleaseThread();
    L18:
        if (EGL14.eglTerminate(this.mEglDisplay) == true) goto L20;
        TLog.error(this, "EGL14.eglTerminate");
        goto L20
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void setup(Object r13) {
        if (this.mEglDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
    L9:
        TLog.info(this, "EglCore.setup enter.");
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        this.mEglDisplay = r1;
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L25;
        TLog.info(this, "EGL14.eglGetDisplay() = " + this.mEglDisplay);
        int[] r2 = new int[2];
        if (EGL14.eglInitialize(this.mEglDisplay, r2, 0, r2, 1) == false) goto L22;
        TLog.info(this, String.format("EGLDisplay.majoy:%d, EGLDisplay.minor:%d", new Object[]{Integer.valueOf(r2[0]), Integer.valueOf(r2[1])}));
        EGLConfig[] r3 = new EGLConfig[1];
        EGL14.eglChooseConfig(this.mEglDisplay, CONFIG_ARRTIBS, 0, r3, 0, 1, new int[1], 0);
        EGLConfig r4 = r3[0];
        this.mEglConfig = r4;
        EGLDisplay r5 = this.mEglDisplay;
        if (r13 == null) goto L16;
        EGLContext r6 = (EGLContext) r13;
    L17:
        EGLContext r7 = EGL14.eglCreateContext(r5, r4, r6, CONTEXT_ATTRIBS, 0);
        this.mEglContext = r7;
        if (r7 == EGL14.EGL_NO_CONTEXT) goto L21;
        TLog.info(this, "EGL14.eglCreateContext() = " + this.mEglContext + " shareContext = " + r13);
        EGL14.eglQueryContext(this.mEglDisplay, this.mEglContext, 12440, r2, 0);
        TLog.info(this, String.format("EGLContext.version:%d", new Object[]{Integer.valueOf(r2[0])}));
        String r14 = "EglCore.setup leave.";
    L7:
        TLog.info(this, r14);
        return;
    L21:
        throw new RuntimeException(String.format("EGL14.eglCreateContext() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(EGL14.eglGetError())}));
    L16:
        r6 = EGL14.EGL_NO_CONTEXT;
        goto L17
    L22:
        this.mEglDisplay = EGL14.EGL_NO_DISPLAY;
        throw new RuntimeException(String.format("EGL14.eglInitialize() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(EGL14.eglGetError())}));
    L25:
        throw new RuntimeException(String.format("EGL14.eglGetDisplay() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(EGL14.eglGetError())}));
    L5:
        if (this.mEglContext == EGL14.EGL_NO_CONTEXT) goto L9;
        r14 = "already created.";
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean swapBuffer() {
        EGLDisplay r0 = this.mEglDisplay;
        if (r0 == EGL14.EGL_NO_DISPLAY) goto L8;
        EGLSurface r1 = this.mEglSurface;
        if (r1 == EGL14.EGL_NO_SURFACE) goto L8;
        return EGL14.eglSwapBuffers(r0, r1);
    L8:
        TLog.error("GLThread", "egl context lost : " + EGL14.eglGetError());
        return false;
    }
}
