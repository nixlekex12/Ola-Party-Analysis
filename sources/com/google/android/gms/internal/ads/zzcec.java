package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcec extends Thread implements SurfaceTexture.OnFrameAvailableListener, zzcea {
    private static final float[] zza = null;
    private volatile boolean zzA;
    private volatile boolean zzB;
    private final zzceb zzb;
    private final float[] zzc;
    private final float[] zzd;
    private final float[] zze;
    private final float[] zzf;
    private final float[] zzg;
    private final float[] zzh;
    private final float[] zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;
    private int zzn;
    private SurfaceTexture zzo;
    private SurfaceTexture zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private final FloatBuffer zzt;
    private final CountDownLatch zzu;
    private final Object zzv;
    private EGL10 zzw;
    private EGLDisplay zzx;
    private EGLContext zzy;
    private EGLSurface zzz;

    static {
        zza = new float[]{-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    }

    public zzcec(Context r4) {
        super(com.yy.base.taskexecutor.hook.f.f("SphericalVideoProcessor", "\u200bcom.google.android.gms.internal.ads.zzcec"));
        float[] r0 = zza;
        int r1 = r0.length;
        FloatBuffer r2 = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.zzt = r2;
        r2.put(r0).position(0);
        this.zzc = new float[9];
        this.zzd = new float[9];
        this.zze = new float[9];
        this.zzf = new float[9];
        this.zzg = new float[9];
        this.zzh = new float[9];
        this.zzi = new float[9];
        this.zzj = Float.NaN;
        zzceb r3 = new zzceb(r4);
        this.zzb = r3;
        r3.zzb(this);
        this.zzu = new CountDownLatch(1);
        this.zzv = new Object();
    }

    private static final void zzh(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L6;
        Log.e("SphericalVideoRenderer", r2 + ": glError " + r0);
        return;
    }

    private static final void zzi(float[] r19, float[] r20, float[] r21) {
        float r1 = r20[0] * r21[0];
        float r3 = r20[1];
        float r5 = r21[3];
        float r8 = r20[2];
        float r10 = r21[6];
        float r2 = r1 + (r3 * r5);
        r19[0] = r2 + (r8 * r10);
        float r4 = r20[0];
        float r6 = r21[1] * r4;
        float r12 = r21[4];
        float r14 = r21[7];
        float r7 = r6 + (r3 * r12);
        r19[1] = r7 + (r8 * r14);
        float r9 = r4 * r21[2];
        float r11 = r20[1];
        float r15 = r21[5];
        float r17 = r21[8];
        float r13 = r9 + (r11 * r15);
        r19[2] = r13 + (r8 * r17);
        float r16 = r20[3];
        float r0 = r21[0];
        float r18 = r20[4];
        float r22 = r20[5];
        float r23 = (r16 * r0) + (r5 * r18);
        r19[3] = r23 + (r22 * r10);
        float r24 = r20[3];
        float r25 = r21[1];
        float r26 = r18 * r12;
        float r27 = (r24 * r25) + r26;
        r19[4] = r27 + (r22 * r14);
        float r28 = r21[2];
        float r29 = (r24 * r28) + (r20[4] * r15);
        r19[5] = r29 + (r22 * r17);
        float r30 = r20[6] * r0;
        float r31 = r20[7];
        float r32 = r21[3] * r31;
        float r33 = r20[8];
        float r34 = r30 + r32;
        r19[6] = r34 + (r10 * r33);
        float r35 = r20[6];
        r19[7] = ((r25 * r35) + (r31 * r21[4])) + (r14 * r33);
        float r36 = (r35 * r28) + (r20[7] * r21[5]);
        r19[8] = r36 + (r33 * r17);
    }

    private static final void zzj(float[] r6, float r7) {
        r6[0] = 1.0f;
        r6[1] = 0.0f;
        r6[2] = 0.0f;
        r6[3] = 0.0f;
        double r2 = r7;
        r6[4] = (float) Math.cos(r2);
        r6[5] = (float) (-Math.sin(r2));
        r6[6] = 0.0f;
        r6[7] = (float) Math.sin(r2);
        r6[8] = (float) Math.cos(r2);
    }

    private static final void zzk(float[] r5, float r6) {
        double r0 = r6;
        r5[0] = (float) Math.cos(r0);
        r5[1] = (float) (-Math.sin(r0));
        r5[2] = 0.0f;
        r5[3] = (float) Math.sin(r0);
        r5[4] = (float) Math.cos(r0);
        r5[5] = 0.0f;
        r5[6] = 0.0f;
        r5[7] = 0.0f;
        r5[8] = 1.0f;
    }

    private static final int zzl(int r3, String r4) {
        int r0 = GLES20.glCreateShader(r3);
        zzh("createShader");
        if (r0 == 0) goto L8;
        GLES20.glShaderSource(r0, r4);
        zzh("shaderSource");
        GLES20.glCompileShader(r0);
        zzh("compileShader");
        int[] r1 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r1, 0);
        zzh("getShaderiv");
        if (r1[0] != 0) goto L8;
        Log.e("SphericalVideoRenderer", "Could not compile shader " + r3 + ":");
        Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(r0));
        GLES20.glDeleteShader(r0);
        zzh("deleteShader");
        return 0;
    L8:
        return r0;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture r2) {
        this.zzs++;
        Object r3 = this.zzv;
        monitor-enter(r3);
        this.zzv.notifyAll();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (this.zzp == null) goto L102;
        EGL10 r0 = (EGL10) EGLContext.getEGL();
        this.zzw = r0;
        EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.zzx = r1;
        if (r1 != EGL10.EGL_NO_DISPLAY) goto L8;
    L6:
        boolean r2 = false;
    L32:
        zzbeg r3 = zzbep.zzbk;
        if (((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).equals(r3.zzm()) == true) goto L35;
        String r4 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3);
    L36:
        int r5 = zzl(35633, r4);
        if (r5 != 0) goto L39;
    L38:
        int r9 = 0;
    L52:
        this.zzq = r9;
        GLES20.glUseProgram(r9);
        zzh("useProgram");
        int r6 = GLES20.glGetAttribLocation(this.zzq, "aPosition");
        GLES20.glVertexAttribPointer(r6, 3, 5126, false, 12, this.zzt);
        zzh("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(r6);
        zzh("enableVertexAttribArray");
        int[] r7 = new int[1];
        GLES20.glGenTextures(1, r7, 0);
        zzh("genTextures");
        int r8 = r7[0];
        GLES20.glBindTexture(36197, r8);
        zzh("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        zzh("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        zzh("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        zzh("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        zzh("texParameteri");
        int r10 = GLES20.glGetUniformLocation(this.zzq, "uVMat");
        this.zzr = r10;
        GLES20.glUniformMatrix3fv(r10, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
        int r11 = this.zzq;
        if (r2 == false) goto L100;
        if (r11 == 0) goto L100;
        SurfaceTexture r12 = new SurfaceTexture(r8);
        this.zzo = r12;
        r12.setOnFrameAvailableListener(this);
        this.zzu.countDown();
        this.zzb.zzc();
        this.zzA = true;     // Catch: Throwable -> L92 IllegalStateException -> L94
    L58:
        if (this.zzB == true) goto L95;
    L62:
        if (this.zzs <= 0) goto L65;
        this.zzo.updateTexImage();     // Catch: Throwable -> L92 IllegalStateException -> L94
        this.zzs--;     // Catch: Throwable -> L92 IllegalStateException -> L94
        goto L62
    L65:
        if (this.zzb.zze(this.zzc) == true) goto L67;
        zzj(this.zzc, -1.5707964f);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzk(this.zzh, this.zzk);     // Catch: Throwable -> L92 IllegalStateException -> L94
    L71:
        zzj(this.zzd, 1.5707964f);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzi(this.zze, this.zzh, this.zzd);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzi(this.zzf, this.zzc, this.zze);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzj(this.zzg, this.zzl);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzi(this.zzi, this.zzg, this.zzf);     // Catch: Throwable -> L92 IllegalStateException -> L94
        GLES20.glUniformMatrix3fv(this.zzr, 1, false, this.zzi, 0);     // Catch: Throwable -> L92 IllegalStateException -> L94
        GLES20.glDrawArrays(5, 0, 4);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzh("drawArrays");     // Catch: Throwable -> L92 IllegalStateException -> L94
        GLES20.glFinish();     // Catch: Throwable -> L92 IllegalStateException -> L94
        this.zzw.eglSwapBuffers(this.zzx, this.zzz);     // Catch: Throwable -> L92 IllegalStateException -> L94
        if (this.zzA == false) goto L110;
        GLES20.glViewport(0, 0, this.zzn, this.zzm);     // Catch: Throwable -> L92 IllegalStateException -> L94
        zzh("viewport");     // Catch: Throwable -> L92 IllegalStateException -> L94
        int r13 = GLES20.glGetUniformLocation(this.zzq, "uFOVx");     // Catch: Throwable -> L92 IllegalStateException -> L94
        int r14 = GLES20.glGetUniformLocation(this.zzq, "uFOVy");     // Catch: Throwable -> L92 IllegalStateException -> L94
        int r15 = this.zzn;     // Catch: Throwable -> L92 IllegalStateException -> L94
        int r16 = this.zzm;     // Catch: Throwable -> L92 IllegalStateException -> L94
        if (r15 <= r16) goto L76;
        GLES20.glUniform1f(r13, 0.87266463f);     // Catch: Throwable -> L92 IllegalStateException -> L94
        GLES20.glUniform1f(r14, (this.zzm * 0.87266463f) / this.zzn);     // Catch: Throwable -> L92 IllegalStateException -> L94
    L77:
        this.zzA = false;     // Catch: Throwable -> L92 IllegalStateException -> L94
        goto L110
    L76:
        GLES20.glUniform1f(r13, (r15 * 0.87266463f) / r16);     // Catch: Throwable -> L92 IllegalStateException -> L94
        GLES20.glUniform1f(r14, 0.87266463f);     // Catch: Throwable -> L92 IllegalStateException -> L94
    L110:
        Object r17 = this.zzv;     // Catch: InterruptedException -> L104 Throwable -> L92 IllegalStateException -> L94
        monitor-enter(r17);     // Catch: InterruptedException -> L104 Throwable -> L92 IllegalStateException -> L94
        if (this.zzB == false) goto L83;
    L87:
        monitor-exit(r17);     // Catch: Throwable -> L89
        goto L58
    L83:
        if (this.zzA == true) goto L87;
        if (this.zzs != 0) goto L87;
        this.zzv.wait();     // Catch: Throwable -> L89
    L89:
        th = move-exception;
        throw th;     // Catch: InterruptedException -> L104 Throwable -> L92 IllegalStateException -> L94
    L67:
        if (Float.isNaN(this.zzj) == false) goto L69;
        float[] r18 = this.zzc;     // Catch: Throwable -> L92 IllegalStateException -> L94
        float r19 = ((r18[0] * 0.0f) + (r18[1] * 1.0f)) + (r18[2] * 0.0f);     // Catch: Throwable -> L92 IllegalStateException -> L94
        float r110 = ((r18[3] * 0.0f) + (r18[4] * 1.0f)) + (r18[5] * 0.0f);     // Catch: Throwable -> L92 IllegalStateException -> L94
        float r20 = r18[6];     // Catch: Throwable -> L92 IllegalStateException -> L94
        float r21 = r18[7];     // Catch: Throwable -> L92 IllegalStateException -> L94
        float r22 = r18[8];     // Catch: Throwable -> L92 IllegalStateException -> L94
        this.zzj = -(((float) Math.atan2(r110, r19)) - 1.5707964f);     // Catch: Throwable -> L92 IllegalStateException -> L94
    L69:
        zzk(this.zzh, this.zzj + this.zzk);     // Catch: Throwable -> L92 IllegalStateException -> L94
    L95:
        this.zzb.zzd();
        this.zzo.setOnFrameAvailableListener(null);
        this.zzo = null;
        zzg();
        return;
    L97:
        th = move-exception;
        this.zzb.zzd();
        this.zzo.setOnFrameAvailableListener(null);
        this.zzo = null;
        zzg();
        throw th;
    L94:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("SphericalVideoProcessor halted unexpectedly.");     // Catch: Throwable -> L97
    L107:
    L92:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("SphericalVideoProcessor died.", th);     // Catch: Throwable -> L97
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "SphericalVideoProcessor.run.2");     // Catch: Throwable -> L97
    L100:
        String r23 = "EGL initialization failed: ".concat(String.valueOf(GLUtils.getEGLErrorString(this.zzw.eglGetError())));
        com.google.android.gms.ads.internal.util.client.zzm.zzg(r23);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(new Throwable(r23), "SphericalVideoProcessor.run.1");
        zzg();
        this.zzu.countDown();
        return;
    L39:
        zzbeg r24 = zzbep.zzbl;
        if (((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r24)).equals(r24.zzm()) == true) goto L42;
        String r25 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r24);
    L43:
        int r26 = zzl(35632, r25);
        if (r26 == 0) goto L38;
        r9 = GLES20.glCreateProgram();
        zzh("createProgram");
        if (r9 == 0) goto L52;
        GLES20.glAttachShader(r9, r5);
        zzh("attachShader");
        GLES20.glAttachShader(r9, r26);
        zzh("attachShader");
        GLES20.glLinkProgram(r9);
        zzh("linkProgram");
        int[] r27 = new int[1];
        GLES20.glGetProgramiv(r9, 35714, r27, 0);
        zzh("getProgramiv");
        if (r27[0] == 1) goto L51;
        Log.e("SphericalVideoRenderer", "Could not link program: ");
        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(r9));
        GLES20.glDeleteProgram(r9);
        zzh("deleteProgram");
        goto L38
    L51:
        GLES20.glValidateProgram(r9);
        zzh("validateProgram");
        goto L52
    L42:
        r25 = "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}";
        goto L43
    L35:
        r4 = "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}";
        goto L36
    L8:
        if (this.zzw.eglInitialize(r1, new int[2]) == false) goto L6;
        int[] r28 = new int[1];
        EGLConfig[] r29 = new EGLConfig[1];
        if (this.zzw.eglChooseConfig(this.zzx, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, r29, 1, r28) == true) goto L14;
    L12:
        EGLConfig r30 = null;
    L16:
        if (r30 == null) goto L6;
        EGLContext r31 = this.zzw.eglCreateContext(this.zzx, r30, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        this.zzy = r31;
        if (r31 == null) goto L6;
        if (r31 == EGL10.EGL_NO_CONTEXT) goto L6;
        EGLSurface r32 = this.zzw.eglCreateWindowSurface(this.zzx, r30, this.zzp, null);
        this.zzz = r32;
        if (r32 == null) goto L6;
        if (r32 == EGL10.EGL_NO_SURFACE) goto L6;
        if (this.zzw.eglMakeCurrent(this.zzx, r32, r32, this.zzy) == false) goto L6;
        r2 = true;
        goto L32
    L14:
        if (r28[0] <= 0) goto L12;
        r30 = r29[0];
        goto L16
    L102:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("SphericalVideoProcessor started with no output texture.");
        this.zzu.countDown();
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zza() {
        Object r0 = this.zzv;
        monitor-enter(r0);
        this.zzv.notifyAll();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final SurfaceTexture zzb() {
        if (this.zzp != null) goto L10;
        return null;
    L10:
        this.zzu.await();     // Catch: InterruptedException -> L9
    L8:
        return this.zzo;
    }

    public final void zzc(int r2, int r3) {
        Object r0 = this.zzv;
        monitor-enter(r0);
        this.zzn = r2;     // Catch: Throwable -> L7
        this.zzm = r3;     // Catch: Throwable -> L7
        this.zzA = true;     // Catch: Throwable -> L7
        this.zzv.notifyAll();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzd(SurfaceTexture r1, int r2, int r3) {
        this.zzn = r2;
        this.zzm = r3;
        this.zzp = r1;
    }

    public final void zze() {
        Object r0 = this.zzv;
        monitor-enter(r0);
        this.zzB = true;     // Catch: Throwable -> L8
        this.zzp = null;     // Catch: Throwable -> L8
        this.zzv.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzf(float r4, float r5) {
        int r0 = this.zzn;
        int r1 = this.zzm;
        if (r0 > r1) goto L5;
        r0 = r1;
    L5:
        float r2 = r0;
        this.zzk -= (r4 * 1.7453293f) / r2;
        float r6 = this.zzl - ((r5 * 1.7453293f) / r2);
        this.zzl = r6;
        if (r6 >= (-1.5707964f)) goto L9;
        this.zzl = -1.5707964f;
        r6 = -1.5707964f;
    L9:
        if (r6 <= 1.5707964f) goto L12;
        this.zzl = 1.5707964f;
        return;
    }

    @VisibleForTesting
    final boolean zzg() {
        EGLSurface r0 = this.zzz;
        boolean r1 = false;
        if (r0 == null) goto L7;
        EGLSurface r3 = EGL10.EGL_NO_SURFACE;
        if (r0 == r3) goto L7;
        boolean r2 = this.zzw.eglMakeCurrent(this.zzx, r3, r3, EGL10.EGL_NO_CONTEXT);
        r1 = this.zzw.eglDestroySurface(this.zzx, this.zzz) | r2;
        this.zzz = null;
    L7:
        EGLContext r4 = this.zzy;
        if (r4 == null) goto L10;
        r1 = r1 | this.zzw.eglDestroyContext(this.zzx, r4);
        this.zzy = null;
    L10:
        EGLDisplay r5 = this.zzx;
        if (r5 == null) goto L14;
        boolean r6 = this.zzw.eglTerminate(r5) | r1;
        this.zzx = null;
        return r6;
    L14:
        return r1;
    }
}
