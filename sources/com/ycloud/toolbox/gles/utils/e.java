package com.ycloud.toolbox.gles.utils;

import android.opengl.GLES20;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private h a;
    private int b;
    private int c;
    private int d;
    private int e;
    private IntBuffer f;

    static {
    }

    public e(int r2) {
        this.c = -1;
        this.b = r2;
        i(r2);
    }

    public e(int r2, int r3) {
        this.b = -1;
        this.c = -1;
        this.d = r2;
        this.e = r3;
        h r4 = new h(this.d, this.e);
        this.a = r4;
        i(r4.f());
    }

    private void i(int r5) {
        this.f = IntBuffer.allocate(1);
        int[] r1 = new int[1];
        GLES20.glGenFramebuffers(1, r1, 0);
        int r0 = r1[0];
        this.c = r0;
        GLES20.glBindFramebuffer(36160, r0);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r5, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    private void j() {
        GLES20.glBindFramebuffer(36160, this.f.get(0));
    }

    private void k() {
        GLES20.glGetIntegerv(36006, this.f);
    }

    public void a() {
        k();
        int r0 = this.d;
        if (r0 == 0) goto L7;
        int r1 = this.e;
        if (r1 == 0) goto L7;
        GLES20.glViewport(0, 0, r0, r1);
    L7:
        GLES20.glBindFramebuffer(36160, this.c);
    }

    public void b(int r2, int r3) {
        if (this.d == r2) goto L5;
    L7:
        d();
        this.d = r2;
        this.e = r3;
        h r4 = new h(this.d, this.e);
        this.a = r4;
        i(r4.f());
        return;
    L5:
        if (this.e != r3) goto L7;
    }

    public void c(int r5) {
        this.b = r5;
        GLES20.glBindFramebuffer(36160, this.c);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r5, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void d() {
        IntBuffer r0 = this.f;
        if (r0 == null) goto L5;
        r0.clear();
        this.f = null;
    L5:
        h r1 = this.a;
        if (r1 == null) goto L8;
        r1.d();
        this.a = null;
    L8:
        this.b = -1;
        int r2 = this.c;
        if (r2 <= 0) goto L12;
        GLES20.glDeleteFramebuffers(1, new int[]{r2}, 0);
        this.c = -1;
        return;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        h r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = this.b;
        if (r1 == (-1)) goto L9;
        return r1;
    L9:
        return -1;
    L5:
        return r0.f();
    }

    public int h() {
        return this.d;
    }

    public void l() {
        GLES20.glBindFramebuffer(36160, 0);
        j();
    }
}
