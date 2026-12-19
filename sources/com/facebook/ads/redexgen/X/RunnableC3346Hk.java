package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC3346Hk implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static byte[] A06;
    public static String[] A07;
    public static final int[] A08 = null;
    public SurfaceTexture A00;
    public EGLContext A01;
    public EGLDisplay A02;
    public EGLSurface A03;
    public final Handler A04;
    public final int[] A05;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A06 = new byte[]{4, 6, 11, -30, 7, 14, 14, 18, 4, -30, 14, 13, 5, 8, 6, -65, 5, 0, 8, 11, 4, 3, -39, -65, 18, 20, 2, 2, 4, 18, 18, -36, -60, 1, -53, -65, 13, 20, 12, -30, 14, 13, 5, 8, 6, 18, -6, -49, -4, -36, -60, 3, -53, -65, 2, 14, 13, 5, 8, 6, 18, -6, -49, -4, -36, -60, 18, 0, 2, 7, -34, 13, 0, -4, 15, 0, -34, 10, 9, 15, 0, 19, 15, -69, 1, -4, 4, 7, 0, -1, 50, 52, 57, 16, Utf8.REPLACEMENT_BYTE, 50, 46, 65, 50, 29, 47, 66, 51, 51, 50, Utf8.REPLACEMENT_BYTE, 32, 66, Utf8.REPLACEMENT_BYTE, 51, 46, 48, 50, -19, 51, 46, 54, 57, 50, 49, 39, 41, 46, 9, 39, 54, 6, 43, 53, 50, 46, 35, 59, -30, 40, 35, 43, 46, 39, 38, 7, 9, 14, -21, 16, 11, 22, 11, 3, 14, 11, 28, 7, -62, 8, 3, 11, 14, 7, 6, 23, 25, 30, -1, 19, 29, 23, -11, 39, 36, 36, 23, 32, 38, -46, 24, 19, 27, 30, 23, 22, -35, -30, -67, -37, -28, -54, -37, -18, -22, -21, -24, -37, -23, -106, -36, -41, -33, -30, -37, -38, -92, -106, -69, -24, -24, -27, -24, -80, -106};
    }

    static {
        A07 = new String[]{"5TSO5lr", "Uiq36pf0DX0u", "dNHqZ55iPnem4y3dhzVH4NhC", "DOJEdaaUqp1LV7wfBlv79qDRQsxW0GTY", "guLhPKZ6AS5yiDivKc9wkx6W", "v4VlaWQwn4OHm3pLjlth", "v4A3PsxLBQ1NNAoAwErdhJ5LwmF6", "7Ce6kiHf90JXyVCEwcuj9iqZ78CWnN5B"};
        A05();
        A08 = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public RunnableC3346Hk(Handler r2) {
        this.A04 = r2;
        this.A05 = new int[1];
    }

    public static EGLConfig A00(EGLDisplay r10) {
        EGLConfig[] r5 = new EGLConfig[1];
        int[] r8 = new int[1];
        boolean r4 = EGL14.eglChooseConfig(r10, A08, 0, r5, 0, 1, r8, 0);
        if (r4 == false) goto L11;
        if (r8[0] <= 0) goto L11;
        if (r5[0] == null) goto L11;
        return r5[0];
    L11:
        throw new C3344Hi(IF.A0P(A04(0, 67, 61), new Object[]{Boolean.valueOf(r4), Integer.valueOf(r8[0]), r5[0]}), null);
    }

    public static EGLContext A01(EGLDisplay r5, EGLConfig r6, int r7) {
        if (r7 != 0) goto L8;
        int[] r2 = {12440, 2, 12344};
    L5:
        EGLContext r0 = EGL14.eglCreateContext(r5, r6, EGL14.EGL_NO_CONTEXT, r2, 0);
        if (r0 == null) goto L10;
        return r0;
    L10:
        throw new C3344Hi(A04(67, 23, 57), null);
    L8:
        r2 = new int[]{12440, 2, 12992, 1, 12344};
        goto L5
    }

    public static EGLDisplay A02() {
        EGLDisplay r2 = EGL14.eglGetDisplay(0);
        if (r2 == null) goto L10;
        int[] r1 = new int[2];
        boolean eglInitialized = EGL14.eglInitialize(r2, r1, 0, r1, 1);
        if (eglInitialized == false) goto L8;
        return r2;
    L8:
        throw new C3344Hi(A04(140, 20, 64), null);
    L10:
        throw new C3344Hi(A04(120, 20, 96), null);
    }

    public static EGLSurface A03(EGLDisplay r5, EGLConfig r6, EGLContext r7, int r8) {
        if (r8 != 1) goto L9;
        EGLSurface r0 = EGL14.EGL_NO_SURFACE;
    L6:
        if (EGL14.eglMakeCurrent(r5, r0, r0, r7) == false) goto L20;
        return r0;
    L20:
        throw new C3344Hi(A04(160, 21, 80), null);
    L9:
        if (r8 != 2) goto L14;
        String[] r2 = A07;
        String r1 = r2[2];
        String r3 = r2[4];
        if (r1.length() != r3.length()) goto L13;
        String[] r4 = A07;
        r4[5] = "50bPomhroWylyyFBvpVs";
        r4[0] = "L3rJnP7";
        int[] r9 = {12375, 1, 12374, 1, 12992, 1, 12344};
    L16:
        r0 = EGL14.eglCreatePbufferSurface(r5, r6, r9, 0);
        if (r0 != null) goto L6;
        throw new C3344Hi(A04(90, 30, 107), null);
    L13:
        throw new RuntimeException();
    L14:
        r9 = new int[]{12375, 1, 12374, 1, 12344};
        goto L16
    }

    public static void A06(int[] r4) {
        GLES20.glGenTextures(1, r4, 0);
        int r5 = GLES20.glGetError();
        if (r5 != 0) goto L6;
        return;
    L6:
        throw new C3344Hi(A04(181, 29, 20) + Integer.toHexString(r5), null);
    }

    public final SurfaceTexture A07() {
        return (SurfaceTexture) AbstractC3336Ha.A01(this.A00);
    }

    public final void A08() {
        this.A04.removeCallbacks(this);
        SurfaceTexture r0 = this.A00;     // Catch: Throwable -> L6
        if (r0 == null) goto L27;
        r0.release();     // Catch: Throwable -> L6
        GLES20.glDeleteTextures(1, this.A05, 0);     // Catch: Throwable -> L6
    L27:
        EGLDisplay r1 = this.A02;
        if (r1 != null) goto L30;
    L32:
        EGLSurface r6 = this.A03;
        if (r6 == null) goto L41;
        EGLSurface r5 = EGL14.EGL_NO_SURFACE;
        String[] r2 = A07;
        String r3 = r2[2];
        String r4 = r2[4];
        if (r3.length() != r4.length()) goto L37;
        String[] r7 = A07;
        r7[6] = "8PllVlNdMAAu4TKgTKAS29fkCg54";
        r7[1] = "Tgpvj88vDtzw";
        if (r6.equals(r5) == true) goto L41;
        EGL14.eglDestroySurface(this.A02, this.A03);
    L37:
        throw new RuntimeException();
    L41:
        EGLContext r8 = this.A01;
        if (r8 == null) goto L45;
        EGL14.eglDestroyContext(this.A02, r8);
    L45:
        if (IF.A02 < 19) goto L47;
        EGL14.eglReleaseThread();
    L47:
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        this.A00 = null;
        return;
    L30:
        if (r1.equals(EGL14.EGL_NO_DISPLAY) == true) goto L32;
        EGL14.eglMakeCurrent(this.A02, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
    L6:
        th = move-exception;
        EGLDisplay r9 = this.A02;
        if (r9 != null) goto L10;
    L12:
        EGLSurface r10 = this.A03;
        if (r10 != null) goto L15;
    L19:
        EGLContext r11 = this.A01;
        if (r11 == null) goto L23;
        EGL14.eglDestroyContext(this.A02, r11);
    L23:
        if (IF.A02 < 19) goto L25;
        EGL14.eglReleaseThread();
    L25:
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        this.A00 = null;
        throw th;
    L15:
        if (r10.equals(EGL14.EGL_NO_SURFACE) == true) goto L19;
        EGLDisplay r12 = this.A02;
        EGLSurface r13 = this.A03;
        String[] r14 = A07;
        String r15 = r14[6];
        String r16 = r14[1];
        if (r15.length() == r16.length()) goto L37;
        String[] r17 = A07;
        r17[6] = "r3Hb0yez8M7noZnY3ze2YxiUHxrs";
        r17[1] = "CWlkNsK28M1O";
        EGL14.eglDestroySurface(r12, r13);
        goto L19
    L10:
        if (r9.equals(EGL14.EGL_NO_DISPLAY) == true) goto L12;
        EGL14.eglMakeCurrent(this.A02, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
        goto L12
    }

    public final void A09(int r4) {
        EGLDisplay r0 = A02();
        this.A02 = r0;
        EGLConfig r2 = A00(r0);
        EGLContext r1 = A01(this.A02, r2, r4);
        this.A01 = r1;
        this.A03 = A03(this.A02, r2, r1, r4);
        A06(this.A05);
        SurfaceTexture r3 = new SurfaceTexture(this.A05[0]);
        this.A00 = r3;
        r3.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture r2) {
        this.A04.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L13;
        return;
    L13:
        SurfaceTexture r0 = this.A00;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        r0.updateTexImage();     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        KL.A00(th, this);
    }
}
