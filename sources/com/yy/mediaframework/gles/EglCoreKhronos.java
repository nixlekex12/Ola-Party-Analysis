package com.yy.mediaframework.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.yy.mediaframework.utils.YMFLog;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;

/* JADX INFO: loaded from: classes8.dex */
public class EglCoreKhronos implements IEglCore {
    private EGLConfig mEGLConfig;
    private EGLContext mEGLContext;
    private EGLDisplay mEGLDisplay;
    private EGL10 mEgl;

    public EglCoreKhronos() {
        EGL10 r0 = (EGL10) EGLContext.getEGL();
        this.mEgl = r0;
        EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.mEGLDisplay = r1;
        if (r1 == EGL10.EGL_NO_DISPLAY) goto L11;
        EGL10 r2 = this.mEgl;
        if (r2.eglInitialize(r1, new int[2]) == false) goto L9;
        this.mEGLConfig = chooseConfig(this.mEgl, this.mEGLDisplay);
        return;
    L9:
        throw new RuntimeException("eglInitialize failed");
    L11:
        throw new RuntimeException("eglGetDisplay failed");
    }

    protected EglCoreKhronos(EGLContext r4) {
        EGL10 r0 = (EGL10) EGLContext.getEGL();
        this.mEgl = r0;
        EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.mEGLDisplay = r1;
        if (r1 == EGL10.EGL_NO_DISPLAY) goto L11;
        EGL10 r2 = this.mEgl;
        if (r2.eglInitialize(r1, new int[2]) == false) goto L9;
        this.mEGLConfig = chooseConfig(this.mEgl, this.mEGLDisplay, r4);
        return;
    L9:
        throw new RuntimeException("eglInitialize failed");
    L11:
        throw new RuntimeException("eglGetDisplay failed");
    }

    private void checkEglError(String r4) {
        int r0 = this.mEgl.eglGetError();
        if (r0 != 12288) goto L6;
        return;
    L6:
        throw new RuntimeException(r4 + ": EGL error: 0x" + Integer.toHexString(r0));
    }

    private int[] filterConfigSpec(int[] r5) {
        int r0 = r5.length;
        int[] r1 = new int[r0 + 2];
        int r2 = r0 - 1;
        System.arraycopy(r5, 0, r1, 0, r2);
        r1[r2] = 12352;
        r1[r0] = 4;
        r1[r0 + 1] = 12344;
        return r1;
    }

    private int findConfigAttrib(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
        int[] r0 = new int[1];
        if (r2.eglGetConfigAttrib(r3, r4, r5, r0) == true) goto L5;
        return r6;
    L5:
        return r0[0];
    }

    private EGLSurface getCurrentSurface() {
        return this.mEgl.eglGetCurrentSurface(12377);
    }

    protected boolean _isCurrent(EGLSurface r3) {
        if (this.mEGLContext.equals(this.mEgl.eglGetCurrentContext()) == true) goto L5;
    L7:
        return false;
    L5:
        if (r3.equals(this.mEgl.eglGetCurrentSurface(12377)) == false) goto L7;
        return true;
    }

    public void _makeCurrent(EGLSurface r5) {
        if (this.mEGLDisplay != EGL11.EGL_NO_DISPLAY) goto L6;
        YMFLog.info(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L6:
        if (this.mEgl.eglMakeCurrent(this.mEGLDisplay, r5, r5, this.mEGLContext) == false) goto L8;
        return;
    L8:
        YMFLog.error(this, "[Util    ]", " eglMakeCurrent:" + this.mEGLContext + " eglSurface:" + r5 + " mEGLDisplay:" + this.mEGLDisplay);
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public void _makeCurrent(EGLSurface r4, EGLSurface r5) {
        EGLDisplay r0 = this.mEgl.eglGetCurrentDisplay();
        if (r0 != EGL11.EGL_NO_DISPLAY) goto L5;
        YMFLog.debug(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L5:
        EGL10 r1 = this.mEgl;
        if (r1.eglMakeCurrent(r0, r4, r5, r1.eglGetCurrentContext()) == false) goto L9;
        return;
    L9:
        throw new RuntimeException("eglMakeCurrent(draw,read) failed");
    }

    protected int _querySurface(EGLSurface r4, int r5) {
        int[] r0 = new int[1];
        EGL10 r1 = this.mEgl;
        r1.eglQuerySurface(r1.eglGetCurrentDisplay(), r4, r5, r0);
        return r0[0];
    }

    protected void _setPresentationTime(EGLSurface r1, long r2) {
    }

    protected boolean _swapBuffers(EGLSurface r3) {
        EGL10 r0 = this.mEgl;
        return r0.eglSwapBuffers(r0.eglGetCurrentDisplay(), r3);
    }

    public EGLConfig chooseConfig(EGL10 r10, EGLDisplay r11) {
        int[] r0 = filterConfigSpec(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344});
        int[] r7 = new int[1];
        if (r10.eglChooseConfig(r11, r0, null, 0, r7) == false) goto L19;
        int r5 = r7[0];
        if (r5 <= 0) goto L17;
        EGLConfig[] r8 = new EGLConfig[r5];
        if (r10.eglChooseConfig(r11, r0, r8, r5, r7) == false) goto L15;
        EGLConfig r1 = doChooseConfig(r10, r11, r8);
        if (r1 == null) goto L13;
        EGLContext r2 = EGL10.EGL_NO_CONTEXT;
        this.mEGLContext = r10.eglCreateContext(r11, r1, r2, new int[]{12440, 2, 12344});
        return r1;
    L13:
        throw new IllegalArgumentException("No config chosen");
    L15:
        throw new IllegalArgumentException("eglChooseConfig#2 failed");
    L17:
        throw new IllegalArgumentException("No configs match configSpec");
    L19:
        throw new IllegalArgumentException("eglChooseConfig failed");
    }

    public EGLConfig chooseConfig(EGL10 r10, EGLDisplay r11, EGLContext r12) {
        int[] r0 = filterConfigSpec(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344});
        int[] r7 = new int[1];
        if (r10.eglChooseConfig(r11, r0, null, 0, r7) == false) goto L19;
        int r5 = r7[0];
        if (r5 <= 0) goto L17;
        EGLConfig[] r8 = new EGLConfig[r5];
        if (r10.eglChooseConfig(r11, r0, r8, r5, r7) == false) goto L15;
        EGLConfig r1 = doChooseConfig(r10, r11, r8);
        if (r1 == null) goto L13;
        this.mEGLContext = r10.eglCreateContext(r11, r1, r12, new int[]{12440, 2, 12344});
        return r1;
    L13:
        throw new IllegalArgumentException("No config chosen");
    L15:
        throw new IllegalArgumentException("eglChooseConfig#2 failed");
    L17:
        throw new IllegalArgumentException("No configs match configSpec");
    L19:
        throw new IllegalArgumentException("eglChooseConfig failed");
    }

    public EGLSurface createOffscreenSurface(int r4, int r5) {
        EGLSurface r6 = this.mEgl.eglCreatePbufferSurface(this.mEGLDisplay, this.mEGLConfig, new int[]{12375, r4, 12374, r5, 12344});
        checkEglError("eglCreatePbufferSurface");
        if (r6 == null) goto L6;
        return r6;
    L6:
        throw new RuntimeException("surface was null");
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IEglSurfaceBase createSurfaceBase() {
        return new EglSurfaceBaseKhronos(this);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(SurfaceTexture r2) {
        return new WindowSurfaceKhronos(this, r2);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(Surface r1, boolean r2) {
        return new WindowSurfaceKhronos(this, r1);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public IWindowSurface createWindowSurface(SurfaceHolder r2, boolean r3) {
        return new WindowSurfaceKhronos(this, r2, r3);
    }

    public EGLSurface createWindowSurface(Object r5) {
        if ((r5 instanceof Surface) == false) goto L5;
    L11:
        EGLSurface r6 = this.mEgl.eglCreateWindowSurface(this.mEGLDisplay, this.mEGLConfig, r5, null);
        checkEglError("eglCreateWindowSurface");
        if (r6 == null) goto L15;
        return r6;
    L15:
        throw new RuntimeException("surface was null");
    L5:
        if ((r5 instanceof SurfaceTexture) == true) goto L11;
        if ((r5 instanceof SurfaceHolder) == true) goto L11;
        throw new RuntimeException("invalid surface: " + r5);
    }

    public EGLConfig doChooseConfig(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
        int r0 = r15.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        EGLConfig r8 = r15[r1];
        findConfigAttrib(r13, r14, r8, 12325, 0);
        findConfigAttrib(r13, r14, r8, 12326, 0);
        int r9 = findConfigAttrib(r13, r14, r8, 12324, 0);
        int r10 = findConfigAttrib(r13, r14, r8, 12323, 0);
        int r11 = findConfigAttrib(r13, r14, r8, 12322, 0);
        int r2 = findConfigAttrib(r13, r14, r8, 12321, 0);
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

    @Override // com.yy.mediaframework.gles.IEglCore
    public /* bridge */ /* synthetic */ Object getEGLContext() {
        return getEGLContext();
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public EGLContext getEGLContext() {
        return this.mEGLContext;
    }

    public GL getGL() {
        return this.mEgl.eglGetCurrentContext().getGL();
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public int getGlVersion() {
        return 2;
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public boolean isCurrent(IEglSurfaceBase r2) {
        if (r2 != null) goto L4;
    L6:
        if (r2 != null) goto L10;
        return false;
    L10:
        throw new RuntimeException("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    L4:
        if ((r2 instanceof EglSurfaceBaseKhronos) == false) goto L6;
        _isCurrent(((EglSurfaceBaseKhronos) r2).getEGLSurface());
        return false;
    }

    public void logCurrent(String r6) {
        YMFLog.info(this, "[Util    ]", "Current EGL:" + r6 + ", display:" + this.mEgl.eglGetCurrentDisplay() + ", context:" + this.mEgl.eglGetCurrentContext() + ", surface:" + this.mEgl.eglGetCurrentSurface(12377));
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeCurrent(IEglSurfaceBase r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r2 instanceof EglSurfaceBaseKhronos) == false) goto L9;
        r2.makeCurrent();
        return;
    L9:
        throw new RuntimeException("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeCurrent(IEglSurfaceBase r4, IEglSurfaceBase r5) {
        EGLSurface r0 = null;
        if (r4 != null) goto L5;
    L7:
        if (r4 != null) goto L25;
        EGLSurface r6 = null;
    L9:
        if (r5 != null) goto L11;
    L13:
        if (r5 != null) goto L23;
    L14:
        EGLDisplay r7 = this.mEgl.eglGetCurrentDisplay();
        if (r7 != EGL11.EGL_NO_DISPLAY) goto L17;
        YMFLog.debug(this, "[Util    ]", "NOTE: makeCurrent w/o display");
    L17:
        EGL10 r1 = this.mEgl;
        if (r1.eglMakeCurrent(r7, r6, r0, r1.eglGetCurrentContext()) == false) goto L21;
        return;
    L21:
        throw new RuntimeException("eglMakeCurrent(draw,read) failed");
    L23:
        throw new RuntimeException("EGL version error,  readSurface is not getInstance of  EglSurfaceBaseKhronos");
    L11:
        if ((r5 instanceof EglSurfaceBaseKhronos) == false) goto L13;
        r0 = ((EglSurfaceBaseKhronos) r5).getEGLSurface();
        goto L14
    L25:
        throw new RuntimeException("EGL version error,  drawSurface is not getInstance of  EglSurfaceBaseKhronos");
    L5:
        if ((r4 instanceof EglSurfaceBaseKhronos) == false) goto L7;
        r6 = ((EglSurfaceBaseKhronos) r4).getEGLSurface();
        goto L9
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void makeNothingCurrent() {
        EGL10 r0 = this.mEgl;
        EGLDisplay r1 = r0.eglGetCurrentDisplay();
        EGLSurface r2 = EGL11.EGL_NO_SURFACE;
        if (r0.eglMakeCurrent(r1, r2, r2, EGL11.EGL_NO_CONTEXT) == false) goto L6;
        return;
    L6:
        throw new RuntimeException("eglMakeCurrent failed");
    }

    public String queryString(int r3) {
        EGL10 r0 = this.mEgl;
        return r0.eglQueryString(r0.eglGetCurrentDisplay(), r3);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public int querySurface(IEglSurfaceBase r2, int r3) {
        if (r2 != null) goto L4;
    L6:
        if (r2 != null) goto L10;
        return -1;
    L10:
        throw new RuntimeException("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    L4:
        if ((r2 instanceof EglSurfaceBaseKhronos) == false) goto L6;
        _querySurface(((EglSurfaceBaseKhronos) r2).getEGLSurface(), r3);
        return -1;
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void release() {
        EGLDisplay r0 = this.mEGLDisplay;
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L5;
        this.mEgl.eglDestroyContext(r0, this.mEGLContext);
        this.mEgl.eglTerminate(this.mEGLDisplay);
    L5:
        this.mEGLDisplay = EGL10.EGL_NO_DISPLAY;
        this.mEGLContext = EGL10.EGL_NO_CONTEXT;
        this.mEGLConfig = null;
    }

    public void releaseSurface(EGLSurface r3) {
        EGL10 r0 = this.mEgl;
        r0.eglDestroySurface(r0.eglGetCurrentDisplay(), r3);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public void setPresentationTime(IEglSurfaceBase r2, long r3) {
        if (r2 != null) goto L4;
    L6:
        if (r2 != null) goto L9;
        return;
    L9:
        throw new RuntimeException("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    L4:
        if ((r2 instanceof EglSurfaceBaseKhronos) == false) goto L6;
        _setPresentationTime(((EglSurfaceBaseKhronos) r2).getEGLSurface(), r3);
    }

    @Override // com.yy.mediaframework.gles.IEglCore
    public boolean swapBuffers(IEglSurfaceBase r2) {
        if (r2 != null) goto L4;
    L7:
        if (r2 != null) goto L11;
        return false;
    L11:
        throw new RuntimeException("EGL version error,  eglSurfaceBase is not EglSurfaceBaseKhronos ");
    L4:
        if ((r2 instanceof EglSurfaceBaseKhronos) == false) goto L7;
        return _swapBuffers(((EglSurfaceBaseKhronos) r2).getEGLSurface());
    }
}
