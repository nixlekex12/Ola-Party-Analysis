package com.yy.transvod.player.opengles;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] EGL_CONFIG_ATTRIBUTES = null;

    @Nullable
    private final TextureImageListener callback;

    @Nullable
    private EGLContext context;

    @Nullable
    private EGLDisplay display;
    private final Handler handler;

    @Nullable
    private EGLSurface surface;

    @Nullable
    private SurfaceTexture texture;
    private final int[] textureIdHolder;

    /* JADX INFO: renamed from: com.yy.transvod.player.opengles.EGLSurfaceTexture$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class GlException extends RuntimeException {
        private GlException(String r1) {
            super(r1);
        }

        /* synthetic */ GlException(String r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    public interface TextureImageListener {
        void onFrameAvailable();
    }

    static {
        EGL_CONFIG_ATTRIBUTES = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public EGLSurfaceTexture(Handler r2) {
        this(r2, null);
    }

    public EGLSurfaceTexture(Handler r1, @Nullable TextureImageListener r2) {
        this.handler = r1;
        this.callback = r2;
        this.textureIdHolder = new int[1];
    }

    private static EGLConfig chooseEGLConfig(EGLDisplay r11) {
        EGLConfig[] r9 = new EGLConfig[1];
        int[] r10 = new int[1];
        boolean r12 = EGL14.eglChooseConfig(r11, EGL_CONFIG_ATTRIBUTES, 0, r9, 0, 1, r10, 0);
        if (r12 == false) goto L10;
        if (r10[0] <= 0) goto L10;
        EGLConfig r2 = r9[0];
        if (r2 == null) goto L10;
        return r2;
    L10:
        throw new GlException(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(r12), Integer.valueOf(r10[0]), r9[0]}), null);
    }

    private static EGLContext createEGLContext(EGLDisplay r2, EGLConfig r3, int r4) {
        if (r4 != 0) goto L4;
        int[] r5 = {12440, 2, 12344};
    L5:
        EGLContext r6 = EGL14.eglCreateContext(r2, r3, EGL14.EGL_NO_CONTEXT, r5, 0);
        if (r6 == null) goto L8;
        return r6;
    L8:
        String r7 = "eglCreateContext failed";
        throw new GlException(r7, null);
    L4:
        r5 = new int[]{12440, 2, 12992, 1, 12344};
        goto L5
    }

    private static EGLSurface createEGLSurface(EGLDisplay r2, EGLConfig r3, EGLContext r4, int r5) {
        AnonymousClass1 r0 = null;
        if (r5 != 1) goto L6;
        EGLSurface r6 = EGL14.EGL_NO_SURFACE;
    L12:
        if (EGL14.eglMakeCurrent(r2, r6, r6, r4) == false) goto L15;
        return r6;
    L15:
        throw new GlException("eglMakeCurrent failed", r0);
    L6:
        if (r5 != 2) goto L8;
        int[] r7 = {12375, 1, 12374, 1, 12992, 1, 12344};
    L9:
        r6 = EGL14.eglCreatePbufferSurface(r2, r3, r7, 0);
        if (r6 != null) goto L12;
        throw new GlException("eglCreatePbufferSurface failed", r0);
    L8:
        r7 = new int[]{12375, 1, 12374, 1, 12344};
        goto L9
    }

    private void dispatchOnFrameAvailable() {
        TextureImageListener r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onFrameAvailable();
        return;
    }

    private static void generateTextureIds(int[] r2) {
        GLES20.glGenTextures(1, r2, 0);
        GlUtil.checkGlError();
    }

    private static EGLDisplay getDefaultDisplay() {
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        AnonymousClass1 r2 = null;
        if (r1 == null) goto L10;
        int[] r3 = new int[2];
        if (EGL14.eglInitialize(r1, r3, 0, r3, 1) == false) goto L8;
        return r1;
    L8:
        throw new GlException("eglInitialize failed", r2);
    L10:
        throw new GlException("eglGetDisplay failed", r2);
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.texture;
    }

    public void init(int r4) {
        EGLDisplay r0 = getDefaultDisplay();
        this.display = r0;
        EGLConfig r1 = chooseEGLConfig(r0);
        EGLContext r2 = createEGLContext(this.display, r1, r4);
        this.context = r2;
        this.surface = createEGLSurface(this.display, r1, r2, r4);
        generateTextureIds(this.textureIdHolder);
        SurfaceTexture r5 = new SurfaceTexture(this.textureIdHolder[0]);
        this.texture = r5;
        r5.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r1) {
        this.handler.post(this);
    }

    public void release() {
        this.handler.removeCallbacks(this);
        SurfaceTexture r1 = this.texture;     // Catch: Throwable -> L26
        if (r1 == null) goto L6;
        r1.release();     // Catch: Throwable -> L26
        GLES20.glDeleteTextures(1, this.textureIdHolder, 0);     // Catch: Throwable -> L26
    L6:
        EGLDisplay r2 = this.display;
        if (r2 != null) goto L9;
    L11:
        EGLSurface r3 = this.surface;
        if (r3 != null) goto L14;
    L16:
        EGLContext r4 = this.context;
        if (r4 == null) goto L19;
        EGL14.eglDestroyContext(this.display, r4);
    L19:
        EGL14.eglReleaseThread();
        EGLDisplay r5 = this.display;
        if (r5 != null) goto L22;
    L24:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        return;
    L22:
        if (r5.equals(EGL14.EGL_NO_DISPLAY) == true) goto L24;
        EGL14.eglTerminate(this.display);
        goto L24
    L14:
        if (r3.equals(EGL14.EGL_NO_SURFACE) == true) goto L16;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L16
    L9:
        if (r2.equals(EGL14.EGL_NO_DISPLAY) == true) goto L11;
        EGLDisplay r6 = this.display;
        EGLSurface r7 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r6, r7, r7, EGL14.EGL_NO_CONTEXT);
    L26:
        th = move-exception;
        EGLDisplay r8 = this.display;
        if (r8 != null) goto L30;
    L32:
        EGLSurface r9 = this.surface;
        if (r9 != null) goto L35;
    L37:
        EGLContext r10 = this.context;
        if (r10 == null) goto L40;
        EGL14.eglDestroyContext(this.display, r10);
    L40:
        EGL14.eglReleaseThread();
        EGLDisplay r11 = this.display;
        if (r11 != null) goto L43;
    L45:
        this.display = null;
        this.context = null;
        this.surface = null;
        this.texture = null;
        throw th;
    L43:
        if (r11.equals(EGL14.EGL_NO_DISPLAY) == true) goto L45;
        EGL14.eglTerminate(this.display);
        goto L45
    L35:
        if (r9.equals(EGL14.EGL_NO_SURFACE) == true) goto L37;
        EGL14.eglDestroySurface(this.display, this.surface);
        goto L37
    L30:
        if (r8.equals(EGL14.EGL_NO_DISPLAY) == true) goto L32;
        EGLDisplay r12 = this.display;
        EGLSurface r13 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r12, r13, r13, EGL14.EGL_NO_CONTEXT);
        goto L32
    }

    @Override // java.lang.Runnable
    public void run() {
        dispatchOnFrameAvailable();
        SurfaceTexture r0 = this.texture;
        if (r0 == null) goto L9;
        r0.updateTexImage();     // Catch: RuntimeException -> L6
        return;
    L10:
        return;
    }
}
