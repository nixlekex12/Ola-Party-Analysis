package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzex implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    private static final int[] zza = null;
    private final Handler zzb;
    private final int[] zzc;

    @Nullable
    private EGLDisplay zzd;

    @Nullable
    private EGLContext zze;

    @Nullable
    private EGLSurface zzf;

    @Nullable
    private SurfaceTexture zzg;

    static {
        zza = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public zzex(Handler r1, @Nullable zzew r2) {
        this.zzb = r1;
        this.zzc = new int[1];
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture r1) {
        this.zzb.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture r0 = this.zzg;
        if (r0 == null) goto L9;
        r0.updateTexImage();     // Catch: RuntimeException -> L6
        return;
    L10:
        return;
    }

    public final SurfaceTexture zza() {
        SurfaceTexture r0 = this.zzg;
        r0.getClass();
        return r0;
    }

    public final void zzb(int r14) throws zzey {
        EGLDisplay r1 = EGL14.eglGetDisplay(0);
        if (r1 == null) goto L5;
        boolean r2 = true;
    L6:
        zzez.zza(r2, "eglGetDisplay failed");
        int[] r3 = new int[2];
        zzez.zza(EGL14.eglInitialize(r1, r3, 0, r3, 1), "eglInitialize failed");
        this.zzd = r1;
        EGLConfig[] r11 = new EGLConfig[1];
        int[] r12 = new int[1];
        boolean r4 = EGL14.eglChooseConfig(r1, zza, 0, r11, 0, 1, r12, 0);
        if (r4 == true) goto L9;
    L13:
        boolean r5 = false;
    L14:
        zzez.zza(r5, String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r12[0]), r11[0]}));
        EGLConfig r6 = r11[0];
        EGLDisplay r7 = this.zzd;
        if (r14 != 0) goto L17;
        int[] r8 = {12440, 2, 12344};
    L18:
        EGLContext r9 = EGL14.eglCreateContext(r7, r6, EGL14.EGL_NO_CONTEXT, r8, 0);
        if (r9 == null) goto L21;
        boolean r10 = true;
    L22:
        zzez.zza(r10, "eglCreateContext failed");
        this.zze = r9;
        EGLDisplay r13 = this.zzd;
        if (r14 != 1) goto L25;
        EGLSurface r15 = EGL14.EGL_NO_SURFACE;
    L33:
        zzez.zza(EGL14.eglMakeCurrent(r13, r15, r15, r9), "eglMakeCurrent failed");
        this.zzf = r15;
        GLES20.glGenTextures(1, this.zzc, 0);
        StringBuilder r16 = new StringBuilder();
        boolean r17 = false;
    L34:
        int r18 = GLES20.glGetError();
        if (r18 == 0) goto L42;
        if (r17 == false) goto L38;
        r16.append('\n');
    L38:
        String r19 = GLU.gluErrorString(r18);
        if (r19 != null) goto L41;
        r19 = "error code: 0x".concat(String.valueOf(Integer.toHexString(r18)));
    L41:
        r16.append("glError: ");
        r16.append(r19);
        r17 = true;
        goto L34
    L42:
        if (r17 == true) goto L46;
        SurfaceTexture r20 = new SurfaceTexture(this.zzc[0]);
        this.zzg = r20;
        r20.setOnFrameAvailableListener(this);
        return;
    L46:
        throw new zzey(r16.toString());
    L25:
        if (r14 != 2) goto L27;
        int[] r110 = {12375, 1, 12374, 1, 12992, 1, 12344};
    L28:
        r15 = EGL14.eglCreatePbufferSurface(r13, r6, r110, 0);
        if (r15 == null) goto L31;
        boolean r21 = true;
    L32:
        zzez.zza(r21, "eglCreatePbufferSurface failed");
        goto L33
    L31:
        r21 = false;
        goto L32
    L27:
        r110 = new int[]{12375, 1, 12374, 1, 12344};
        goto L28
    L21:
        r10 = false;
        goto L22
    L17:
        r8 = new int[]{12440, 2, 12992, 1, 12344};
        goto L18
    L9:
        if (r12[0] <= 0) goto L13;
        if (r11[0] == null) goto L13;
        r5 = true;
        goto L14
    L5:
        r2 = false;
        goto L6
    }

    public final void zzc() {
        this.zzb.removeCallbacks(this);
        SurfaceTexture r1 = this.zzg;     // Catch: Throwable -> L26
        if (r1 == null) goto L6;
        r1.release();     // Catch: Throwable -> L26
        GLES20.glDeleteTextures(1, this.zzc, 0);     // Catch: Throwable -> L26
    L6:
        EGLDisplay r2 = this.zzd;
        if (r2 != null) goto L9;
    L11:
        EGLSurface r3 = this.zzf;
        if (r3 != null) goto L14;
    L16:
        EGLContext r4 = this.zze;
        if (r4 == null) goto L19;
        EGL14.eglDestroyContext(this.zzd, r4);
    L19:
        EGL14.eglReleaseThread();
        EGLDisplay r5 = this.zzd;
        if (r5 != null) goto L22;
    L24:
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        return;
    L22:
        if (r5.equals(EGL14.EGL_NO_DISPLAY) == true) goto L24;
        EGL14.eglTerminate(this.zzd);
        goto L24
    L14:
        if (r3.equals(EGL14.EGL_NO_SURFACE) == true) goto L16;
        EGL14.eglDestroySurface(this.zzd, this.zzf);
        goto L16
    L9:
        if (r2.equals(EGL14.EGL_NO_DISPLAY) == true) goto L11;
        EGLDisplay r6 = this.zzd;
        EGLSurface r7 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r6, r7, r7, EGL14.EGL_NO_CONTEXT);
    L26:
        th = move-exception;
        EGLDisplay r8 = this.zzd;
        if (r8 != null) goto L30;
    L32:
        EGLSurface r9 = this.zzf;
        if (r9 != null) goto L35;
    L37:
        EGLContext r10 = this.zze;
        if (r10 == null) goto L40;
        EGL14.eglDestroyContext(this.zzd, r10);
    L40:
        EGL14.eglReleaseThread();
        EGLDisplay r11 = this.zzd;
        if (r11 != null) goto L43;
    L46:
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        throw th;
    L43:
        if (r11.equals(EGL14.EGL_NO_DISPLAY) == true) goto L46;
        EGL14.eglTerminate(this.zzd);
        goto L46
    L35:
        if (r9.equals(EGL14.EGL_NO_SURFACE) == true) goto L37;
        EGL14.eglDestroySurface(this.zzd, this.zzf);
        goto L37
    L30:
        if (r8.equals(EGL14.EGL_NO_DISPLAY) == true) goto L32;
        EGLDisplay r12 = this.zzd;
        EGLSurface r13 = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(r12, r13, r13, EGL14.EGL_NO_CONTEXT);
        goto L32
    }
}
