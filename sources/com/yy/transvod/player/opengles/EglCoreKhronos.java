package com.yy.transvod.player.opengles;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.transvod.player.log.TLog;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes10.dex */
class EglCoreKhronos implements IEglCore {
    private static final int[] CONFIG_ARRTIBS = null;
    private static final int[] CONTEXT_ATTRIBS = null;
    private static final int[] PBUFFER_SURFACE_ARRTIBS = null;
    private static final String TAG = "EglCoreKhronos";
    private static final int[] WINDOW_SURFACE_ARRTIBS = null;
    private final AtomicBoolean mAvailable;
    private EGL10 mEgl;
    EGLConfig mEglConfig;
    private EGLContext mEglContext;
    private EGLDisplay mEglDisplay;
    private EGLSurface mEglSurface;
    private boolean mUseWindowSurface;

    static {
        CONFIG_ARRTIBS = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344};
        CONTEXT_ATTRIBS = new int[]{12440, 2, 12344};
        PBUFFER_SURFACE_ARRTIBS = new int[]{12375, 1, 12374, 1, 12344};
        WINDOW_SURFACE_ARRTIBS = new int[]{12344};
    }

    public EglCoreKhronos() {
        this.mAvailable = new AtomicBoolean(false);
        this.mEglConfig = null;
        this.mEgl = null;
        this.mEglDisplay = EGL10.EGL_NO_DISPLAY;
        this.mEglContext = EGL10.EGL_NO_CONTEXT;
        this.mEglSurface = EGL10.EGL_NO_SURFACE;
        this.mUseWindowSurface = true;
        this.mEgl = (EGL10) EGLContext.getEGL();
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean available() {
        return this.mAvailable.get();
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean createSurface(Object r8) {
        TLog.info(this, "EglCoreKhronos.createSurface enter.");
        if (this.mEglDisplay != EGL10.EGL_NO_DISPLAY) goto L5;
    L24:
        TLog.info(this, "EglCoreKhronos.createSurface leave.");
        if (this.mEglSurface == EGL10.EGL_NO_SURFACE) goto L30;
        return true;
    L30:
        return false;
    L5:
        if (this.mEglConfig == null) goto L24;
        if (r8 != null) goto L28;
    L16:
        EGLSurface r9 = this.mEgl.eglCreatePbufferSurface(this.mEglDisplay, this.mEglConfig, PBUFFER_SURFACE_ARRTIBS);     // Catch: Exception -> L22
        this.mEglSurface = r9;     // Catch: Exception -> L22
        if (r9 != EGL10.EGL_NO_SURFACE) goto L19;
        TLog.error(this, String.format("mEgl.eglCreatePbufferSurface() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(this.mEgl.eglGetError())}));     // Catch: Exception -> L22
    L19:
        this.mUseWindowSurface = false;     // Catch: Exception -> L22
        String r10 = "mEgl.eglCreatePbufferSurface() = " + this.mEglSurface;     // Catch: Exception -> L22
    L15:
        TLog.info(this, r10);     // Catch: Exception -> L22
        this.mAvailable.set(makeCurrent(true, true));     // Catch: Exception -> L22
    L22:
        e = move-exception;
        TLog.info(this, "mEgl.eglCreateWindowSurface() = " + e.toString());
        goto L24
    L28:
        if (isSurfaceValid(r8) == false) goto L16;
        EGLSurface r11 = this.mEgl.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, r8, WINDOW_SURFACE_ARRTIBS);     // Catch: Exception -> L22
        this.mEglSurface = r11;     // Catch: Exception -> L22
        if (r11 != EGL10.EGL_NO_SURFACE) goto L14;
        TLog.error(this, String.format("mEgl.eglCreateWindowSurface() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(this.mEgl.eglGetError())}));     // Catch: Exception -> L22
    L14:
        this.mUseWindowSurface = true;     // Catch: Exception -> L22
        r10 = "mEgl.eglCreateWindowSurface() = " + this.mEglSurface;     // Catch: Exception -> L22
        goto L15
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void destroySurface() {
        TLog.info(this, "EglCoreKhronos.destroySurface enter.");
        this.mAvailable.set(false);
        if (this.mEglDisplay != EGL10.EGL_NO_DISPLAY) goto L5;
    L7:
        TLog.info(this, "EglCoreKhronos.destroySurface leave.");
        return;
    L5:
        if (this.mEglSurface == EGL10.EGL_NO_SURFACE) goto L7;
        makeCurrent(false, false);
        this.mEgl.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
        this.mEglSurface = EGL10.EGL_NO_SURFACE;
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public int getDisplayHeight() {
        int[] r0 = new int[1];
        EGLDisplay r1 = this.mEglDisplay;
        if (r1 == EGL10.EGL_NO_DISPLAY) goto L10;
        EGLSurface r2 = this.mEglSurface;
        if (r2 == EGL10.EGL_NO_SURFACE) goto L10;
        if (this.mEgl.eglQuerySurface(r1, r2, 12374, r0) == false) goto L10;
        return r0[0];
    L10:
        return 0;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public int getDisplayWidth() {
        int[] r0 = new int[1];
        EGLDisplay r1 = this.mEglDisplay;
        if (r1 == EGL10.EGL_NO_DISPLAY) goto L10;
        EGLSurface r2 = this.mEglSurface;
        if (r2 == EGL10.EGL_NO_SURFACE) goto L10;
        if (this.mEgl.eglQuerySurface(r1, r2, 12375, r0) == false) goto L10;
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
    public boolean makeCurrent(boolean r5, boolean r6) {
        EGLDisplay r0 = this.mEglDisplay;
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L22;
        if (r5 == false) goto L6;
        EGLSurface r7 = this.mEglSurface;
    L7:
        if (r6 == false) goto L9;
        EGLContext r8 = this.mEglContext;
    L11:
        if (r7 == EGL10.EGL_NO_SURFACE) goto L13;
    L15:
        boolean r9 = this.mEgl.eglMakeCurrent(r0, r7, r7, r8);
        if (r9 == true) goto L21;
        int r10 = this.mEgl.eglGetError();
        if (r10 == 12288) goto L21;
        TLog.error(this, String.format("mEgl.eglMakeCurrent() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(r10)}));
    L21:
        return r9;
    L13:
        if (r8 == EGL10.EGL_NO_CONTEXT) goto L15;
        return true;
    L9:
        r8 = EGL10.EGL_NO_CONTEXT;
        goto L11
    L6:
        r7 = EGL10.EGL_NO_SURFACE;
        goto L7
    L22:
        return false;
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void release() {
        TLog.info(this, "EglCoreKhronos.release enter.");
        if (this.mEglDisplay != EGL10.EGL_NO_DISPLAY) goto L5;
    L11:
        this.mEglConfig = null;
        this.mEglDisplay = EGL10.EGL_NO_DISPLAY;
        this.mEglContext = EGL10.EGL_NO_CONTEXT;
        this.mEglSurface = EGL10.EGL_NO_SURFACE;
        this.mAvailable.set(false);
        TLog.info(this, "EglCoreKhronos.release leave.");
        return;
    L5:
        if (this.mEglSurface == EGL10.EGL_NO_SURFACE) goto L7;
        makeCurrent(false, false);
        this.mEgl.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
    L7:
        EGLContext r0 = this.mEglContext;
        if (r0 == EGL10.EGL_NO_CONTEXT) goto L10;
        this.mEgl.eglDestroyContext(this.mEglDisplay, r0);
    L10:
        this.mEgl.eglTerminate(this.mEglDisplay);
        goto L11
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public void setup(Object r12) {
        TLog.info(this, "EglCoreKhronos.setup enter.");
        if (this.mEglDisplay != EGL10.EGL_NO_DISPLAY) goto L5;
    L9:
        EGLDisplay r0 = this.mEgl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.mEglDisplay = r0;
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L25;
        TLog.info(this, "mEgl.eglGetDisplay() = " + this.mEglDisplay);
        int[] r1 = new int[2];
        if (this.mEgl.eglInitialize(this.mEglDisplay, r1) == false) goto L22;
        TLog.info(this, String.format("EGLDisplay.majoy:%d, EGLDisplay.minor:%d", new Object[]{Integer.valueOf(r1[0]), Integer.valueOf(r1[1])}));
        int[] r2 = new int[1];
        EGL10 r4 = this.mEgl;
        EGLDisplay r5 = this.mEglDisplay;
        int[] r3 = CONFIG_ARRTIBS;
        r4.eglChooseConfig(r5, r3, null, 0, r2);
        int r8 = r2[0];
        EGLConfig[] r10 = new EGLConfig[r8];
        this.mEgl.eglChooseConfig(this.mEglDisplay, r3, r10, r8, r2);
        EGLConfig r6 = r10[0];
        this.mEglConfig = r6;
        EGL10 r7 = this.mEgl;
        EGLDisplay r9 = this.mEglDisplay;
        if (r12 == null) goto L16;
        EGLContext r13 = (EGLContext) r12;
    L17:
        EGLContext r14 = r7.eglCreateContext(r9, r6, r13, CONTEXT_ATTRIBS);
        this.mEglContext = r14;
        if (r14 == EGL10.EGL_NO_CONTEXT) goto L21;
        TLog.info(this, "mEgl.eglCreateContext() = " + this.mEglContext);
        String r15 = "EglCoreKhronos.setup leave.";
    L7:
        TLog.info(this, r15);
        return;
    L21:
        throw new RuntimeException(String.format("mEgl.eglCreateContext() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(this.mEgl.eglGetError())}));
    L16:
        r13 = EGL10.EGL_NO_CONTEXT;
        goto L17
    L22:
        this.mEglDisplay = EGL10.EGL_NO_DISPLAY;
        throw new RuntimeException(String.format("mEgl.eglInitialize() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(this.mEgl.eglGetError())}));
    L25:
        throw new RuntimeException(String.format("mEgl.eglGetDisplay() failed. eglGetError() = 0x%04x", new Object[]{Integer.valueOf(this.mEgl.eglGetError())}));
    L5:
        if (this.mEglContext == EGL10.EGL_NO_CONTEXT) goto L9;
        r15 = "EglCoreKhronos.setup already created.";
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IEglCore
    public boolean swapBuffer() {
        EGLDisplay r0 = this.mEglDisplay;
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L8;
        EGLSurface r1 = this.mEglSurface;
        if (r1 != EGL10.EGL_NO_SURFACE) goto L7;
        return false;
    L7:
        return this.mEgl.eglSwapBuffers(r0, r1);
    L8:
        return false;
    }
}
