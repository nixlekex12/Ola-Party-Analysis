package com.yy.mediaframework.gles;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public final class EglCore implements IEglCore {
    private boolean isShared;
    private EGLConfig mEGLConfig;
    private EGLContext mEGLContext;
    private EGLDisplay mEGLDisplay;
    private int mGlVersion;

    protected EglCore() {
        this(null, 0);
    }

    protected EglCore(Object r9, int r10) {
        EGLDisplay r0 = EGL14.EGL_NO_DISPLAY;
        this.mEGLDisplay = r0;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mGlVersion = -1;
        if ((r9 instanceof EGLContext) == true) goto L9;
        if (r9 == null) goto L9;
        throw new RuntimeException("EGL already set up");
    L9:
        if (r0 != EGL14.EGL_NO_DISPLAY) goto L39;
        if (r9 != null) goto L13;
        EGLContext r11 = EGL14.EGL_NO_CONTEXT;
        this.isShared = false;
    L14:
        EGLDisplay r2 = EGL14.eglGetDisplay(0);
        this.mEGLDisplay = r2;
        if (r2 == EGL14.EGL_NO_DISPLAY) goto L37;
        int[] r4 = new int[2];
        if (EGL14.eglInitialize(r2, r4, 0, r4, 1) == true) goto L19;
        this.mEGLDisplay = null;
        throw new RuntimeException("unable to initialize EGL14");
    L19:
        if ((r10 & 2) == 0) goto L26;
        EGLConfig r3 = getConfig(r10, 3);
        if (r3 == null) goto L26;
        EGLContext r5 = EGL14.eglCreateContext(this.mEGLDisplay, r3, r11, new int[]{12440, 3, 12344}, 0);
        if (EGL14.eglGetError() != 12288) goto L26;
        this.mEGLConfig = r3;
        this.mEGLContext = r5;
        this.mGlVersion = 3;
    L26:
        if (this.mEGLContext != EGL14.EGL_NO_CONTEXT) goto L32;
        EGLConfig r12 = getConfig(r10, 2);
        if (r12 == null) goto L31;
        EGLContext r13 = EGL14.eglCreateContext(this.mEGLDisplay, r12, r11, new int[]{12440, 2, 12344}, 0);
        checkEglError("eglCreateContext");
        this.mEGLConfig = r12;
        this.mEGLContext = r13;
        this.mGlVersion = 2;
        goto L32
    L31:
        throw new RuntimeException("Unable to find a suitable EGLConfig");
    L32:
        int[] r14 = new int[1];
        EGL14.eglQueryContext(this.mEGLDisplay, this.mEGLContext, 12440, r14, 0);
        YMFLog.info(this, "[Util    ]", "EGLContext created, client version:" + r14[0]);
        return;
    L37:
        throw new RuntimeException("unable to get EGL14 display");
    L13:
        r11 = (EGLContext) r9;
        this.isShared = true;
        goto L14
    L39:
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
        YMFLog.warn(this, "[Util    ]", "unable to find EGLConfig:RGB8888/" + r15 + " ");
        return null;
    L14:
        return r16[0];
    L5:
        r2 = 4;
        goto L6
    }

    public static void logCurrent(String r5) {
        YMFLog.info(null, "[Util    ]", "Current EGL (" + r5 + ") display:" + EGL14.eglGetCurrentDisplay() + ", context:" + EGL14.eglGetCurrentContext() + ", surface:" + EGL14.eglGetCurrentSurface(12377));
    }

    public boolean _isCurrent(EGLSurface r3) {
        if (this.mEGLContext.equals(EGL14.eglGetCurrentContext()) == true) goto L5;
    L7:
        return false;
    L5:
        if (r3.equals(EGL14.eglGetCurrentSurface(12377)) == false) goto L7;
        return true;
    }

    protected void _makeCurrent(EGLSurface r3) {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
        YMFLog.info(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L5:
        boolean r4 = EGL14.eglMakeCurrent(this.mEGLDisplay, r3, r3, this.mEGLContext);
        checkEglError("_makeCurrent");
        if (r4 == false) goto L9;
        return;
    L9:
        throw new RuntimeException("eglMakeCurrent failed");
    }

    protected void _makeCurrent(EGLSurface r3, EGLSurface r4) {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) goto L6;
        YMFLog.info(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L6:
        if (EGL14.eglMakeCurrent(this.mEGLDisplay, r3, r4, this.mEGLContext) == false) goto L8;
        return;
    L8:
        YMFLog.error(this, "[Procedur]", " eglMakeCurrent:" + this.mEGLContext + " eglSurface:" + r3 + "/" + r4 + " mEGLDisplay:" + this.mEGLDisplay);
        throw new RuntimeException("eglMakeCurrent(draw,read) failed");
    }

    public int _querySurface(EGLSurface r4, int r5) {
        int[] r0 = new int[1];
        YMFLog.info(this, "[Util    ]", "query surface result:" + EGL14.eglQuerySurface(this.mEGLDisplay, r4, r5, r0, 0));
        return r0[0];
    }

    @TargetApi(18)
    public void _setPresentationTime(EGLSurface r2, long r3) {
        EGLExt.eglPresentationTimeANDROID(this.mEGLDisplay, r2, r3);
    }

    protected EGLSurface createOffscreenSurface(int r4, int r5) {
        EGLSurface r6 = EGL14.eglCreatePbufferSurface(this.mEGLDisplay, this.mEGLConfig, new int[]{12375, r4, 12374, r5, 12344}, 0);
        checkEglError("eglCreatePbufferSurface");
        if (r6 == null) goto L6;
        return r6;
    L6:
        throw new RuntimeException("surface was null");
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IEglSurfaceBase createSurfaceBase() {
        return new EglSurfaceBase(this);
    }

    protected EGLSurface createWindowSurface(Object r5) {
        if ((r5 instanceof Surface) == false) goto L5;
    L9:
        EGLSurface r6 = EGL14.eglCreateWindowSurface(this.mEGLDisplay, this.mEGLConfig, r5, new int[]{12344}, 0);
        checkEglError("eglCreateWindowSurface");
        if (r6 == null) goto L13;
        return r6;
    L13:
        throw new RuntimeException("surface was null");
    L5:
        if ((r5 instanceof SurfaceTexture) == true) goto L9;
        throw new RuntimeException("invalid surface: " + r5);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(SurfaceTexture r2) {
        return new WindowSurface(this, r2);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(Surface r2, boolean r3) {
        return new WindowSurface(this, r2, r3);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(SurfaceHolder r1, boolean r2) {
        throw new RuntimeException("EGL version error,  android.opengl.egl don't need SurfaceHolder to create window surface");
    }

    protected void finalize() throws Throwable {
    L9:
        th = move-exception;
        super.finalize();
        throw th;
    L3:
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) goto L5;
    L7:
        super.finalize();
        return;
    L5:
        if (this.isShared == true) goto L7;
        YMFLog.warn(this, "[Util    ]", "WARNING: EglCore was not explicitly released -- state may be leaked");     // Catch: Throwable -> L9
        release();     // Catch: Throwable -> L9
        goto L7
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public EGLContext getEGLContext() {
        return this.mEGLContext;
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public /* bridge */ /* synthetic */ Object getEGLContext() {
        return getEGLContext();
    }

    @Override // com.yy.mediaframework.gles.IEglCore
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

    @Override // com.yy.mediaframework.gles.IEglCore
    public boolean isCurrent(IEglSurfaceBase r2) {
        if (r2 != null) goto L4;
    L7:
        if (r2 != null) goto L11;
        return false;
    L11:
        throw new RuntimeException("EGL version error,  surface is not opengl.EGLSurface ");
    L4:
        if ((r2 instanceof EglSurfaceBase) == false) goto L7;
        return _isCurrent(((EglSurfaceBase) r2).getEGLSurface());
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeCurrent(IEglSurfaceBase r1) {
        if (r1 == null) goto L5;
        r1.makeCurrent();
        return;
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeCurrent(IEglSurfaceBase r3, IEglSurfaceBase r4) {
        EGLSurface r0 = null;
        if (r3 != null) goto L5;
    L7:
        if (r3 != null) goto L19;
        EGLSurface r5 = null;
    L9:
        if (r4 != null) goto L11;
    L13:
        if (r4 != null) goto L17;
    L14:
        _makeCurrent(r5, r0);
        return;
    L17:
        throw new RuntimeException("EGL version error,  readSurface is not getInstance of  EglSurfaceBase");
    L11:
        if ((r4 instanceof EglSurfaceBase) == false) goto L13;
        r0 = ((EglSurfaceBase) r4).getEGLSurface();
        goto L14
    L19:
        throw new RuntimeException("EGL version error,  drawSurface is not getInstance of  EglSurfaceBase");
    L5:
        if ((r3 instanceof EglSurfaceBase) == false) goto L7;
        r5 = ((EglSurfaceBase) r3).getEGLSurface();
        goto L9
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeNothingCurrent() {
        EGLDisplay r0 = this.mEGLDisplay;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        boolean r2 = EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT);
        checkEglError("makeNothingCurrent");
        if (r2 == false) goto L6;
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

    @Override // com.yy.mediaframework.gles.IEglCore
    public int querySurface(IEglSurfaceBase r2, int r3) {
        if (r2 != null) goto L4;
    L7:
        if (r2 != null) goto L11;
        return -1;
    L11:
        throw new RuntimeException("EGL version error,  surface is not opengl.EGLSurface ");
    L4:
        if ((r2 instanceof EglSurfaceBase) == false) goto L7;
        return _querySurface(((EglSurfaceBase) r2).getEGLSurface(), r3);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void release() {
        EGLDisplay r0 = this.mEGLDisplay;
        if (r0 == EGL14.EGL_NO_DISPLAY) goto L5;
        EGLSurface r1 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r0, r1, r1, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(this.mEGLDisplay);
    L5:
        this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        this.mEGLConfig = null;
    }

    protected void releaseSurface(EGLSurface r4) {
        YMFLog.info(this, "[Util    ]", "releaseSurface success?:" + EGL14.eglDestroySurface(this.mEGLDisplay, r4) + " eglSurface:" + r4);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void setPresentationTime(IEglSurfaceBase r2, long r3) {
        if (r2 != null) goto L4;
    L6:
        if (r2 != null) goto L9;
        return;
    L9:
        throw new RuntimeException("EGL version error,  drawSurface is not getInstance of  EglSurfaceBase");
    L4:
        if ((r2 instanceof EglSurfaceBase) == false) goto L6;
        _setPresentationTime(((EglSurfaceBase) r2).getEGLSurface(), r3);
    }

    public boolean swapBuffers(EGLSurface r2) {
        return EGL14.eglSwapBuffers(this.mEGLDisplay, r2);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public boolean swapBuffers(IEglSurfaceBase r2) {
        if (r2 == null) goto L8;
        if ((r2 instanceof EglSurfaceBase) == false) goto L8;
        return swapBuffers(((EglSurfaceBase) r2).getEGLSurface());
    L8:
        throw new RuntimeException("EGL version error,  drawSurface is not getInstance of  EglSurfaceBase");
    }
}
