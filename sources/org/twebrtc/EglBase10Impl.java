package org.twebrtc;

import android.graphics.SurfaceTexture;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes12.dex */
public class EglBase10Impl implements EglBase10 {
    public final EGL10 egl;

    @Nullable
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public EGLSurface eglSurface;

    public static class Context implements EglBase10.Context {
        public final EGL10 egl;
        public final EGLContext eglContext;
        public final EGLConfig eglContextConfig;

        public Context(EGL10 r1, EGLContext r2, EGLConfig r3) {
            this.egl = r1;
            this.eglContext = r2;
            this.eglContextConfig = r3;
        }

        @Override // org.twebrtc.EglBase.Context
        public long getNativeEglContext() {
            EGLContext r0 = this.egl.eglGetCurrentContext();
            EGLDisplay r1 = this.egl.eglGetCurrentDisplay();
            EGLSurface r2 = this.egl.eglGetCurrentSurface(12377);
            EGLSurface r3 = this.egl.eglGetCurrentSurface(12378);
            if (r1 != EGL10.EGL_NO_DISPLAY) goto L5;
            r1 = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        L5:
            EGLSurface r4 = null;
        L17:
            th = move-exception;
            if (0 == 0) goto L20;
            this.egl.eglMakeCurrent(r1, r2, r3, r0);
            this.egl.eglDestroySurface(r1, null);
        L20:
            throw th;
        L7:
            if (r0 == this.eglContext) goto L13;
            r4 = this.egl.eglCreatePbufferSurface(r1, this.eglContextConfig, new int[]{12375, 1, 12374, 1, 12344});     // Catch: Throwable -> L17
            if (this.egl.eglMakeCurrent(r1, r4, r4, this.eglContext) == true) goto L13;
            throw new GLException(this.egl.eglGetError(), "Failed to make temporary EGL surface active: " + this.egl.eglGetError());     // Catch: Throwable -> L17
        L13:
            long r5 = EglBase10Impl.access$000();     // Catch: Throwable -> L17
            if (r4 == null) goto L16;
            this.egl.eglMakeCurrent(r1, r2, r3, r0);
            this.egl.eglDestroySurface(r1, r4);
        L16:
            return r5;
        }

        @Override // org.twebrtc.EglBase10.Context
        public EGLContext getRawContext() {
            return this.eglContext;
        }
    }

    public EglBase10Impl(EGLContext r3, int[] r4) {
        this.eglSurface = EGL10.EGL_NO_SURFACE;
        EGL10 r0 = (EGL10) EGLContext.getEGL();
        this.egl = r0;
        EGLDisplay r1 = getEglDisplay();
        this.eglDisplay = r1;
        this.eglConfig = getEglConfig(r0, r1, r4);
        int r5 = g.k(r4);
        Logging.d("EglBase10Impl", "Using OpenGL ES version " + r5);
        this.eglContext = createEglContext(r3, this.eglDisplay, this.eglConfig, r5);
    }

    public static /* synthetic */ long access$000() {
        return nativeGetCurrentNativeEGLContext();
    }

    private void checkIsNotReleased() {
        if (this.eglDisplay == EGL10.EGL_NO_DISPLAY) goto L10;
        if (this.eglContext == EGL10.EGL_NO_CONTEXT) goto L10;
        if (this.eglConfig == null) goto L10;
        return;
    L10:
        throw new RuntimeException("This object has been released");
    }

    private EGLContext createEglContext(@Nullable EGLContext r4, EGLDisplay r5, EGLConfig r6, int r7) {
        if (r4 != null) goto L4;
    L8:
        int[] r0 = {12440, r7, 12344};
        if (r4 != null) goto L11;
        r4 = EGL10.EGL_NO_CONTEXT;
    L11:
        Object r8 = EglBase.lock;
        monitor-enter(r8);
        EGLContext r9 = this.egl.eglCreateContext(r5, r6, r4, r0);     // Catch: Throwable -> L20
        monitor-exit(r8);     // Catch: Throwable -> L20
        if (r9 == EGL10.EGL_NO_CONTEXT) goto L18;
        return r9;
    L18:
        int r10 = this.egl.eglGetError();
        StringBuilder r11 = com.android.tools.r8.a.a("Failed to create EGL context: 0x");
        r11.append(Integer.toHexString(this.egl.eglGetError()));
        throw new GLException(r10, r11.toString());
    L20:
        th = move-exception;
        throw th;
    L4:
        if (r4 != EGL10.EGL_NO_CONTEXT) goto L8;
        throw new RuntimeException("Invalid sharedContext");
    }

    private void createSurfaceInternal(Object r5) {
        if ((r5 instanceof SurfaceHolder) == false) goto L5;
    L9:
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) goto L17;
        EGLSurface r6 = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, r5, new int[]{12344});
        this.eglSurface = r6;
        if (r6 == EGL10.EGL_NO_SURFACE) goto L14;
        return;
    L14:
        int r0 = this.egl.eglGetError();
        StringBuilder r1 = com.android.tools.r8.a.a("Failed to create window surface: 0x");
        r1.append(Integer.toHexString(this.egl.eglGetError()));
        throw new GLException(r0, r1.toString());
    L17:
        throw new RuntimeException("Already has an EGLSurface");
    L5:
        if ((r5 instanceof SurfaceTexture) == true) goto L9;
        throw new IllegalStateException("Input must be either a SurfaceHolder or SurfaceTexture");
    }

    public static EGLConfig getEglConfig(EGL10 r8, EGLDisplay r9, int[] r10) {
        EGLConfig[] r7 = new EGLConfig[1];
        int[] r0 = new int[1];
        if (r8.eglChooseConfig(r9, r10, r7, 1, r0) == true) goto L5;
        int r11 = r8.eglGetError();
        StringBuilder r1 = com.android.tools.r8.a.a("eglChooseConfig failed: 0x");
        r1.append(Integer.toHexString(r8.eglGetError()));
        throw new GLException(r11, r1.toString());
    L5:
        if (r0[0] <= 0) goto L12;
        EGLConfig r12 = r7[0];
        if (r12 == null) goto L10;
        return r12;
    L10:
        throw new RuntimeException("eglChooseConfig returned null");
    L12:
        throw new RuntimeException("Unable to find any matching EGL config");
    }

    private EGLDisplay getEglDisplay() {
        EGLDisplay r0 = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (r0 == EGL10.EGL_NO_DISPLAY) goto L9;
        EGL10 r2 = this.egl;
        if (r2.eglInitialize(r0, new int[2]) == false) goto L7;
        return r0;
    L7:
        int r1 = this.egl.eglGetError();
        StringBuilder r3 = com.android.tools.r8.a.a("Unable to initialize EGL10: 0x");
        r3.append(Integer.toHexString(this.egl.eglGetError()));
        throw new GLException(r1, r3.toString());
    L9:
        int r4 = this.egl.eglGetError();
        StringBuilder r5 = com.android.tools.r8.a.a("Unable to get EGL10 display: 0x");
        r5.append(Integer.toHexString(this.egl.eglGetError()));
        throw new GLException(r4, r5.toString());
    }

    public static native long nativeGetCurrentNativeEGLContext();

    @Override // org.twebrtc.EglBase
    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    @Override // org.twebrtc.EglBase
    public void createPbufferSurface(int r5, int r6) {
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) goto L10;
        EGLSurface r0 = this.egl.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, r5, 12374, r6, 12344});
        this.eglSurface = r0;
        if (r0 == EGL10.EGL_NO_SURFACE) goto L8;
        return;
    L8:
        throw new GLException(this.egl.eglGetError(), "Failed to create pixel buffer surface with size " + r5 + "x" + r6 + ": 0x" + Integer.toHexString(this.egl.eglGetError()));
    L10:
        throw new RuntimeException("Already has an EGLSurface");
    }

    @Override // org.twebrtc.EglBase
    public void createSurface(SurfaceTexture r1) {
        createSurfaceInternal(r1);
    }

    @Override // org.twebrtc.EglBase
    public void createSurface(final Surface r2) {
        createSurfaceInternal(new C1FakeSurfaceHolder(this, r2));
    }

    @Override // org.twebrtc.EglBase
    public void detachCurrent() {
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGL10 r1 = this.egl;     // Catch: Throwable -> L10
        EGLDisplay r2 = this.eglDisplay;     // Catch: Throwable -> L10
        EGLSurface r3 = EGL10.EGL_NO_SURFACE;     // Catch: Throwable -> L10
        if (r1.eglMakeCurrent(r2, r3, r3, EGL10.EGL_NO_CONTEXT) == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L9:
        throw new GLException(this.egl.eglGetError(), "eglDetachCurrent failed: 0x" + Integer.toHexString(this.egl.eglGetError()));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.EglBase
    public EglBase.Context getEglBaseContext() {
        return new Context(this.egl, this.eglContext, this.eglConfig);
    }

    @Override // org.twebrtc.EglBase
    public boolean hasSurface() {
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // org.twebrtc.EglBase
    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) goto L16;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGL10 r1 = this.egl;     // Catch: Throwable -> L12
        EGLDisplay r2 = this.eglDisplay;     // Catch: Throwable -> L12
        EGLSurface r3 = this.eglSurface;     // Catch: Throwable -> L12
        if (r1.eglMakeCurrent(r2, r3, r3, this.eglContext) == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L11:
        throw new GLException(this.egl.eglGetError(), "eglMakeCurrent failed: 0x" + Integer.toHexString(this.egl.eglGetError()));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new RuntimeException("No EGLSurface - can't make current");
    }

    @Override // org.twebrtc.EglBase
    public void release() {
        checkIsNotReleased();
        releaseSurface();
        detachCurrent();
        this.egl.eglDestroyContext(this.eglDisplay, this.eglContext);
        this.egl.eglTerminate(this.eglDisplay);
        this.eglContext = EGL10.EGL_NO_CONTEXT;
        this.eglDisplay = EGL10.EGL_NO_DISPLAY;
        this.eglConfig = null;
    }

    @Override // org.twebrtc.EglBase
    public void releaseSurface() {
        EGLSurface r0 = this.eglSurface;
        if (r0 == EGL10.EGL_NO_SURFACE) goto L6;
        this.egl.eglDestroySurface(this.eglDisplay, r0);
        this.eglSurface = EGL10.EGL_NO_SURFACE;
        return;
    }

    @Override // org.twebrtc.EglBase
    public int surfaceHeight() {
        int[] r0 = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, r0);
        return r0[0];
    }

    @Override // org.twebrtc.EglBase
    public int surfaceWidth() {
        int[] r0 = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, r0);
        return r0[0];
    }

    @Override // org.twebrtc.EglBase
    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) goto L13;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        this.egl.eglSwapBuffers(this.eglDisplay, this.eglSurface);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }

    @Override // org.twebrtc.EglBase
    public void swapBuffers(long r1) {
        swapBuffers();
    }
}
