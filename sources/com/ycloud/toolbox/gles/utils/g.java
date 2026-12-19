package com.ycloud.toolbox.gles.utils;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static final String e = "g";
    private boolean a;
    private int b;
    private int c;
    private int d;

    static {
    }

    public g() {
    }

    private int e(int r5, String r6) {
        int r0 = GLES20.glCreateShader(r5);
        GLES20.glShaderSource(r0, r6);
        GLES20.glCompileShader(r0);
        int[] r7 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r7, 0);
        if (r7[0] != 0) goto L6;
        com.ycloud.toolbox.log.c.e(e, "Could not compile shader:" + r5 + "->" + GLES20.glGetShaderInfoLog(r0));
        GLES20.glDeleteShader(r0);
        return 0;
    L6:
        return r0;
    }

    public void a(String r2, int r3) {
        GLES20.glBindAttribLocation(this.b, r3, r2);
    }

    public boolean b(String r2, String r3) {
        int r0 = GLES20.glCreateProgram();
        this.b = r0;
        if (r0 != 0) goto L5;
        com.ycloud.toolbox.log.c.e(e, "Could not create program");
    L10:
        c();
        return false;
    L5:
        int r4 = e(35633, r2);
        this.c = r4;
        if (r4 == 0) goto L10;
        int r5 = e(35632, r3);
        this.d = r5;
        if (r5 == 0) goto L10;
        GLES20.glAttachShader(this.b, this.c);
        GLES20.glAttachShader(this.b, this.d);
        d();
        return true;
    }

    public void c() {
        int r0 = this.c;
        if (r0 == 0) goto L5;
        GLES20.glDeleteShader(r0);
        this.c = 0;
    L5:
        int r1 = this.d;
        if (r1 == 0) goto L8;
        GLES20.glDeleteShader(r1);
        this.d = 0;
    L8:
        int r2 = this.b;
        if (r2 == 0) goto L12;
        GLES20.glDeleteProgram(r2);
        this.b = 0;
        return;
    }

    public boolean d() {
        int[] r1 = new int[1];
        GLES20.glLinkProgram(this.b);
        GLES20.glGetProgramiv(this.b, 35714, r1, 0);
        if (r1[0] == 1) goto L14;
        GLES20.glGetProgramiv(this.b, 35716, r1, 0);
        if (r1[0] == 1) goto L7;
        com.ycloud.toolbox.log.c.e(e, "Could not link program: " + GLES20.glGetProgramInfoLog(this.b));
        GLES20.glDeleteProgram(this.b);
    L7:
        int r0 = this.c;
        if (r0 == 0) goto L10;
        GLES20.glDeleteShader(r0);
        this.c = 0;
    L10:
        int r2 = this.d;
        if (r2 == 0) goto L13;
        GLES20.glDeleteShader(r2);
        this.d = 0;
    L13:
        return false;
    L14:
        int r3 = this.c;
        if (r3 == 0) goto L17;
        GLES20.glDeleteShader(r3);
        this.c = 0;
    L17:
        int r4 = this.d;
        if (r4 == 0) goto L20;
        GLES20.glDeleteShader(r4);
        this.d = 0;
    L20:
        this.a = true;
        return true;
    }

    public void f(String r1, float r2) {
        GLES20.glUniform1f(k(r1), r2);
    }

    public void g(String r1, int r2) {
        GLES20.glUniform1i(k(r1), r2);
    }

    public void h(String r2, int r3, boolean r4, float[] r5) {
        GLES20.glUniformMatrix3fv(k(r2), r3, r4, r5, 0);
    }

    public void i(String r2, int r3, boolean r4, float[] r5) {
        GLES20.glUniformMatrix4fv(k(r2), r3, r4, r5, 0);
    }

    public void j() {
        GLES20.glUseProgram(0);
    }

    public int k(String r5) {
        int r0 = GLES20.glGetUniformLocation(this.b, r5);
        if (r0 != (-1)) goto L5;
        com.ycloud.toolbox.log.c.e(e, "Failed to locate:" + r5);
    L5:
        return r0;
    }

    public void l() {
        int r0 = this.b;
        if (r0 == 0) goto L6;
        GLES20.glUseProgram(r0);
        return;
    }
}
