package com.ycloud.toolbox.gles.utils;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    private int a;
    private int b;
    private int c;
    private int d;

    static {
    }

    public h() {
        this.a = -1;
        this.a = c(false);
    }

    public h(int r2, int r3) {
        this.a = -1;
        this.b = r2;
        this.c = r3;
        this.a = a(r2, r3);
    }

    public h(Bitmap r2, boolean r3) {
        this.a = -1;
        this.a = c(false);
        i(r2, r3);
    }

    public h(ByteBuffer r2, int r3, int r4, int r5, int r6) {
        this.a = -1;
        this.a = c(false);
        j(r2, r3, r4, r5, r6);
    }

    public h(boolean r2) {
        this.a = -1;
        this.a = c(r2);
    }

    private int a(int r7, int r8) {
        return b(3553, 6408, 5121, r7, r8);
    }

    private int b(int r15, int r16, int r17, int r18, int r19) {
        int[] r12 = new int[1];
        GLES20.glGenTextures(1, r12, 0);
        GLES20.glBindTexture(r15, r12[0]);
        if (r18 == 0) goto L11;
        if (r19 == 0) goto L11;
        if (r17 != 5121) goto L9;
        GLES20.glTexImage2D(r15, 0, r16, r18, r19, 0, r16, r17, null);
        goto L11
    L9:
        if (r17 != 34842) goto L11;
        GLES30.glTexStorage2D(r15, 1, r17, r18, r19);
    L11:
        GLES20.glTexParameterf(r15, 10240, 9729.0f);
        GLES20.glTexParameterf(r15, 10241, 9729.0f);
        GLES20.glTexParameterf(r15, 10242, 33071.0f);
        GLES20.glTexParameterf(r15, 10243, 33071.0f);
        GLES20.glBindTexture(r15, 0);
        d.a("GLTextureUtils createTexture failed width:" + r18 + ", height:" + r19);
        this.d = r15;
        return r12[0];
    }

    private int c(boolean r7) {
        if (r7 == false) goto L6;
        int r1 = 36197;
    L5:
        return b(r1, 6408, 5121, 0, 0);
    L6:
        r1 = 3553;
        goto L5
    }

    public void d() {
        int r0 = this.a;
        if (r0 == (-1)) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.a = -1;
        this.c = 0;
        this.b = 0;
        return;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.a;
    }

    public int g() {
        return this.b;
    }

    public void h(int r1) {
        this.a = r1;
    }

    public void i(Bitmap r4, boolean r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.d == 3553) goto L7;
        return;
    L7:
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.d, this.a);
        if (this.b != r4.getWidth()) goto L10;
    L12:
        GLUtils.texSubImage2D(this.d, 0, 0, 0, r4);
    L13:
        GLES20.glBindTexture(this.d, 0);
        this.b = r4.getWidth();
        this.c = r4.getHeight();
        if (r5 == false) goto L17;
        r4.recycle();
        return;
    L17:
        return;
    L10:
        if (this.c == r4.getHeight()) goto L12;
        GLUtils.texImage2D(this.d, 0, r4, 0);
        goto L13
    }

    public void j(ByteBuffer r13, int r14, int r15, int r16, int r17) {
        int r1 = this.d;
        if (r1 == 3553) goto L5;
        return;
    L5:
        GLES20.glBindTexture(r1, this.a);
        if (r13 != null) goto L8;
    L13:
        GLES20.glBindTexture(this.d, 0);
        this.b = r14;
        this.c = r15;
        return;
    L8:
        if (this.b != r14) goto L10;
    L12:
        GLES20.glTexSubImage2D(this.d, 0, 0, 0, r14, r15, r16, r17, r13);
        goto L13
    L10:
        if (this.c == r15) goto L12;
        GLES20.glTexImage2D(this.d, 0, r16, r14, r15, 0, r16, r17, r13);
        goto L13
    }
}
