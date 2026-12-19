package com.tencent.monet.a;

import android.opengl.GLES20;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static int a(int r4, @NonNull String r5) {
        int r0 = GLES20.glCreateShader(r4);
        if (r0 != 0) goto L7;
        String r6 = "shader create failed. shader type:" + r4;
    L5:
        com.tencent.monet.e.b.c("MonetGLShaderUtils", r6);
        return 0;
    L7:
        GLES20.glShaderSource(r0, r5);
        GLES20.glCompileShader(r0);
        int[] r7 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r7, 0);
        if (r7[0] != 0) goto L10;
        GLES20.glDeleteShader(r0);
        r6 = "shader compile failed! shader:" + r5;
        goto L5
    L10:
        com.tencent.monet.e.b.f("MonetGLShaderUtils", "shader compile info:" + GLES20.glGetShaderInfoLog(r0));
        return r0;
    }

    public static int b(@NonNull String r4, @NonNull String r5) {
        int r0 = GLES20.glCreateProgram();
        if (r0 != 0) goto L6;
        com.tencent.monet.e.b.c("MonetGLShaderUtils", "shader create program failed!");
        return 0;
    L6:
        int r6 = a(35633, r4);
        if (r6 != 0) goto L10;
        com.tencent.monet.e.b.c("MonetGLShaderUtils", "shader create vertex shader failed!");
        GLES20.glDeleteProgram(r0);
        return 0;
    L10:
        int r7 = a(35632, r5);
        if (r7 != 0) goto L15;
        GLES20.glDeleteShader(r6);
        GLES20.glDeleteProgram(r0);
        com.tencent.monet.e.b.c("MonetGLShaderUtils", "shader create fragment shader failed!");
        return 0;
    L15:
        if (d(r0, r6, r7) == true) goto L18;
        com.tencent.monet.e.b.c("MonetGLShaderUtils", "link program failed!");
        GLES20.glDeleteProgram(r0);
        return 0;
    L18:
        com.tencent.monet.e.b.f("MonetGLShaderUtils", "create program success! id = " + r0);
        return r0;
    }

    private static boolean c(int r5) {
        int[] r1 = new int[1];
        GLES20.glGetProgramiv(r5, 35714, r1, 0);
        com.tencent.monet.e.b.f("MonetGLShaderUtils", "linkStatus:" + r1[0]);
        if (r1[0] != 0) goto L6;
        com.tencent.monet.e.b.c("MonetGLShaderUtils", "link err:" + GLES20.glGetProgramInfoLog(r5));
        return false;
    L6:
        return true;
    }

    private static boolean d(int r0, int r1, int r2) {
        GLES20.glAttachShader(r0, r1);
        GLES20.glAttachShader(r0, r2);
        GLES20.glLinkProgram(r0);
        GLES20.glDeleteShader(r1);
        GLES20.glDeleteShader(r2);
        return c(r0);
    }
}
