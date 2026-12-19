package org.twebrtc;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class EglBase14Impl implements EglBase14 {

    @Nullable
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public EGLSurface eglSurface;

    public static class Context implements EglBase14.Context {
        public final EGLContext egl14Context;

        public Context(EGLContext r1) {
            this.egl14Context = r1;
        }

        @Override // org.twebrtc.EglBase.Context
        public long getNativeEglContext() {
            return this.egl14Context.getNativeHandle();
        }

        @Override // org.twebrtc.EglBase14.Context
        public EGLContext getRawContext() {
            return this.egl14Context;
        }
    }

    public EglBase14Impl(EGLContext r3, int[] r4) {
        this.eglSurface = EGL14.EGL_NO_SURFACE;
        EGLDisplay r0 = getEglDisplay();
        this.eglDisplay = r0;
        this.eglConfig = getEglConfig(r0, r4);
        int r5 = g.k(r4);
        Logging.d("EglBase14Impl", "Using OpenGL ES version " + r5);
        this.eglContext = createEglContext(r3, this.eglDisplay, this.eglConfig, r5);
    }

    private void checkIsNotReleased() {
        if (this.eglDisplay == EGL14.EGL_NO_DISPLAY) goto L10;
        if (this.eglContext == EGL14.EGL_NO_CONTEXT) goto L10;
        if (this.eglConfig == null) goto L10;
        return;
    L10:
        throw new RuntimeException("This object has been released");
    }

    public static EGLContext createEglContext(@Nullable EGLContext r3, EGLDisplay r4, EGLConfig r5, int r6) {
        if (r3 != null) goto L4;
    L8:
        int[] r0 = {12440, r6, 12344};
        if (r3 != null) goto L11;
        r3 = EGL14.EGL_NO_CONTEXT;
    L11:
        Object r7 = EglBase.lock;
        monitor-enter(r7);
        EGLContext r8 = EGL14.eglCreateContext(r4, r5, r3, r0, 0);     // Catch: Throwable -> L20
        monitor-exit(r7);     // Catch: Throwable -> L20
        if (r8 == EGL14.EGL_NO_CONTEXT) goto L18;
        return r8;
    L18:
        int r9 = EGL14.eglGetError();
        StringBuilder r10 = com.android.tools.r8.a.a("Failed to create EGL context: 0x");
        r10.append(Integer.toHexString(EGL14.eglGetError()));
        throw new GLException(r9, r10.toString());
    L20:
        th = move-exception;
        throw th;
    L4:
        if (r3 != EGL14.EGL_NO_CONTEXT) goto L8;
        throw new RuntimeException("Invalid sharedContext");
    }

    private void createSurfaceInternal(Object r5) {
        if ((r5 instanceof Surface) == false) goto L5;
    L9:
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) goto L17;
        EGLSurface r6 = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, r5, new int[]{12344}, 0);
        this.eglSurface = r6;
        if (r6 == EGL14.EGL_NO_SURFACE) goto L14;
        return;
    L14:
        int r0 = EGL14.eglGetError();
        StringBuilder r1 = com.android.tools.r8.a.a("Failed to create window surface: 0x");
        r1.append(Integer.toHexString(EGL14.eglGetError()));
        throw new GLException(r0, r1.toString());
    L17:
        throw new RuntimeException("Already has an EGLSurface");
    L5:
        if ((r5 instanceof SurfaceTexture) == true) goto L9;
        throw new IllegalStateException("Input must be either a Surface or SurfaceTexture");
    }

    public static EGLConfig getEglConfig(EGLDisplay r10, int[] r11) {
        EGLConfig[] r9 = new EGLConfig[1];
        int[] r0 = new int[1];
        if (EGL14.eglChooseConfig(r10, r11, 0, r9, 0, 1, r0, 0) == true) goto L5;
        int r12 = EGL14.eglGetError();
        StringBuilder r1 = com.android.tools.r8.a.a("eglChooseConfig failed: 0x");
        r1.append(Integer.toHexString(EGL14.eglGetError()));
        throw new GLException(r12, r1.toString());
    L5:
        if (r0[0] <= 0) goto L12;
        EGLConfig r13 = r9[0];
        if (r13 == null) goto L10;
        return r13;
    L10:
        throw new RuntimeException("eglChooseConfig returned null");
    L12:
        throw new RuntimeException("Unable to find any matching EGL config");
    }

    public static EGLDisplay getEglDisplay() {
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        if (r1 == EGL14.EGL_NO_DISPLAY) goto L9;
        int[] r2 = new int[2];
        if (EGL14.eglInitialize(r1, r2, 0, r2, 1) == false) goto L7;
        return r1;
    L7:
        int r3 = EGL14.eglGetError();
        StringBuilder r4 = com.android.tools.r8.a.a("Unable to initialize EGL14: 0x");
        r4.append(Integer.toHexString(EGL14.eglGetError()));
        throw new GLException(r3, r4.toString());
    L9:
        int r5 = EGL14.eglGetError();
        StringBuilder r6 = com.android.tools.r8.a.a("Unable to get EGL14 display: 0x");
        r6.append(Integer.toHexString(EGL14.eglGetError()));
        throw new GLException(r5, r6.toString());
    }

    @Override // org.twebrtc.EglBase
    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    @Override // org.twebrtc.EglBase
    public void createPbufferSurface(int r5, int r6) {
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) goto L10;
        EGLSurface r0 = EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, r5, 12374, r6, 12344}, 0);
        this.eglSurface = r0;
        if (r0 == EGL14.EGL_NO_SURFACE) goto L8;
        return;
    L8:
        throw new GLException(EGL14.eglGetError(), "Failed to create pixel buffer surface with size " + r5 + "x" + r6 + ": 0x" + Integer.toHexString(EGL14.eglGetError()));
    L10:
        throw new RuntimeException("Already has an EGLSurface");
    }

    @Override // org.twebrtc.EglBase
    public void createSurface(SurfaceTexture r1) {
        createSurfaceInternal(r1);
    }

    @Override // org.twebrtc.EglBase
    public void createSurface(Surface r1) {
        createSurfaceInternal(r1);
    }

    @Override // org.twebrtc.EglBase
    public void detachCurrent() {
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGLDisplay r1 = this.eglDisplay;     // Catch: Throwable -> L10
        EGLSurface r2 = EGL14.EGL_NO_SURFACE;     // Catch: Throwable -> L10
        if (EGL14.eglMakeCurrent(r1, r2, r2, EGL14.EGL_NO_CONTEXT) == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L9:
        throw new GLException(EGL14.eglGetError(), "eglDetachCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.EglBase
    public /* bridge */ /* synthetic */ EglBase.Context getEglBaseContext() {
        return getEglBaseContext();
    }

    @Override // org.twebrtc.EglBase
    public Context getEglBaseContext() {
        return new Context(this.eglContext);
    }

    @Override // org.twebrtc.EglBase
    public boolean hasSurface() {
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // org.twebrtc.EglBase
    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) goto L16;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGLDisplay r1 = this.eglDisplay;     // Catch: Throwable -> L12
        EGLSurface r2 = this.eglSurface;     // Catch: Throwable -> L12
        if (EGL14.eglMakeCurrent(r1, r2, r2, this.eglContext) == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L11:
        throw new GLException(EGL14.eglGetError(), "eglMakeCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));     // Catch: Throwable -> L12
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
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(this.eglDisplay);
        this.eglContext = EGL14.EGL_NO_CONTEXT;
        this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        this.eglConfig = null;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.EglBase
    public void releaseSurface() {
        EGLSurface r0 = this.eglSurface;
        if (r0 == EGL14.EGL_NO_SURFACE) goto L6;
        EGL14.eglDestroySurface(this.eglDisplay, r0);
        this.eglSurface = EGL14.EGL_NO_SURFACE;
        return;
    }

    @Override // org.twebrtc.EglBase
    public int surfaceHeight() {
        int[] r0 = new int[1];
        EGL14.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, r0, 0);
        return r0[0];
    }

    @Override // org.twebrtc.EglBase
    public int surfaceWidth() {
        int[] r0 = new int[1];
        EGL14.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, r0, 0);
        return r0[0];
    }

    @Override // org.twebrtc.EglBase
    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) goto L13;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }

    @Override // org.twebrtc.EglBase
    public void swapBuffers(long r4) {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) goto L13;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        EGLExt.eglPresentationTimeANDROID(this.eglDisplay, this.eglSurface, r4);     // Catch: Throwable -> L9
        EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }
}
