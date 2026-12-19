package com.applovin.impl;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class z9 {
    public static boolean a;

    public static final class a extends RuntimeException {
        public a(String r1) {
            super(r1);
        }
    }

    static {
    }

    public static int a(String r3, String r4) {
        int r0 = GLES20.glCreateProgram();
        a();
        a(35633, r3, r0);
        a(35632, r4, r0);
        GLES20.glLinkProgram(r0);
        int[] r5 = {0};
        GLES20.glGetProgramiv(r0, 35714, r5, 0);
        if (r5[0] == 1) goto L5;
        a("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(r0));
    L5:
        a();
        return r0;
    }

    public static int a(String[] r1, String[] r2) {
        return a(TextUtils.join("\n", r1), TextUtils.join("\n", r2));
    }

    public static FloatBuffer a(int r1) {
        return ByteBuffer.allocateDirect(r1 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer a(float[] r1) {
        return (FloatBuffer) a(r1.length).put(r1).flip();
    }

    public static void a() {
        int r0 = 0;
    L3:
        int r1 = GLES20.glGetError();
        if (r1 == 0) goto L6;
        kc.b("GlUtil", "glError " + GLU.gluErrorString(r1));
        r0 = r1;
        goto L3
    L6:
        if (r0 == 0) goto L10;
        a("glError " + GLU.gluErrorString(r0));
        return;
    }

    private static void a(int r4, String r5, int r6) {
        int r7 = GLES20.glCreateShader(r4);
        GLES20.glShaderSource(r7, r5);
        GLES20.glCompileShader(r7);
        int[] r1 = {0};
        GLES20.glGetShaderiv(r7, 35713, r1, 0);
        if (r1[0] == 1) goto L5;
        a(GLES20.glGetShaderInfoLog(r7) + ", source: " + r5);
    L5:
        GLES20.glAttachShader(r6, r7);
        GLES20.glDeleteShader(r7);
        a();
    }

    private static void a(String r1) {
        kc.b("GlUtil", r1);
        if (a == true) goto L6;
        return;
    L6:
        throw new a(r1);
    }

    public static boolean a(Context r5) {
        int r0 = yp.a;
        if (r0 >= 24) goto L6;
        return false;
    L6:
        if (r0 < 26) goto L8;
    L12:
        if (r0 < 26) goto L14;
    L16:
        String r6 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r6 != null) goto L19;
        return false;
    L19:
        if (r6.contains("EGL_EXT_protected_content") == false) goto L23;
        return true;
    L23:
        return false;
    L14:
        if (r5.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance") == true) goto L16;
        return false;
    L8:
        if ("samsung".equals(yp.c) == false) goto L10;
    L11:
        return false;
    L10:
        if ("XT1650".equals(yp.d) == false) goto L12;
        goto L11
    }

    public static int b() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(r1));
        GLES20.glBindTexture(36197, r1[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        a();
        return r1[0];
    }

    public static boolean c() {
        if (yp.a >= 17) goto L5;
        return false;
    L5:
        String r0 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.contains("EGL_KHR_surfaceless_context") == false) goto L12;
        return true;
    L12:
        return false;
    }
}
