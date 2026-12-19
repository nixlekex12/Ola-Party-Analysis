package com.ycloud.toolbox.gles.render;

import android.opengl.Matrix;
import com.ycloud.toolbox.video.VideoModeUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b {
    private boolean A;
    protected float[] k;
    protected float[] l;
    protected float[] m;
    protected float[] n;
    protected int o;
    protected int p;
    protected int q;
    protected int r;
    protected int s;
    protected int t;
    protected int u;
    protected int v;
    protected boolean w;
    protected boolean x;
    protected float y;
    protected VideoModeUtils.VideoMode z;

    static {
    }

    protected a() {
        this.k = new float[16];
        this.l = new float[16];
        this.m = new float[16];
        this.n = new float[16];
        this.z = VideoModeUtils.VideoMode.AspectFit;
    }

    protected void e() {
        if (this.d == true) goto L5;
        return;
    L5:
        if (this.A == false) goto L11;
        float r1 = this.y;
        if (r1 != 90.0f) goto L9;
    L10:
        int r2 = this.p;
        int r3 = this.o;
    L12:
        VideoModeUtils.a r4 = VideoModeUtils.a(r2, r3, this.q, this.r, this.z);
        this.s = r4.c;
        this.t = r4.d;
        this.u = r4.a;
        this.v = r4.b;
        Matrix.setIdentityM(this.m, 0);
        Matrix.setIdentityM(this.l, 0);
        Matrix.setIdentityM(this.k, 0);
        Matrix.setLookAtM(this.m, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.orthoM(this.l, 0, 0.0f, this.o, 0.0f, this.p, -2.0f, 2.0f);
        Matrix.translateM(this.k, 0, this.o / 2, this.p / 2, 0.0f);
        Matrix.scaleM(this.k, 0, this.o, this.p, 1.0f);
        float r9 = this.y;
        if (r9 == 0.0f) goto L16;
        Matrix.rotateM(this.k, 0, r9, 0.0f, 0.0f, 1.0f);
    L16:
        if (this.w == false) goto L19;
        Matrix.rotateM(this.k, 0, 180.0f, 1.0f, 0.0f, 0.0f);
    L19:
        if (this.x == false) goto L21;
        Matrix.rotateM(this.k, 0, 180.0f, 0.0f, 1.0f, 0.0f);
    L21:
        Matrix.multiplyMM(this.n, 0, this.l, 0, this.k, 0);
        float[] r5 = this.n;
        Matrix.multiplyMM(r5, 0, r5, 0, this.m, 0);
        this.d = false;
        return;
    L9:
        if (r1 == 270.0f) goto L10;
    L11:
        r2 = this.o;
        r3 = this.p;
        goto L12
    }

    protected void f(int r2, int r3, int r4, int r5) {
        if (this.o == r2) goto L5;
    L10:
        this.o = r2;
        this.p = r3;
        this.q = r4;
        this.r = r5;
        this.d = true;
        return;
    L5:
        if (this.p != r3) goto L10;
        if (this.q != r4) goto L10;
        if (this.r != r5) goto L10;
    }

    protected void g() {
        Matrix.setIdentityM(this.m, 0);
        Matrix.setIdentityM(this.l, 0);
        Matrix.setIdentityM(this.k, 0);
    }

    public void h() {
        this.d = true;
    }

    public void i(boolean r2) {
        if (this.x == r2) goto L6;
        this.x = r2;
        this.d = true;
        return;
    }

    public void j(boolean r2) {
        if (this.w == r2) goto L6;
        this.w = r2;
        this.d = true;
        return;
    }

    public void k(boolean r1) {
        this.A = r1;
    }

    public void l(float r2) {
        if (this.y == r2) goto L6;
        this.y = r2;
        this.d = true;
        return;
    }

    public void m(VideoModeUtils.VideoMode r2) {
        if (this.z == r2) goto L6;
        this.z = r2;
        this.d = true;
        return;
    }
}
