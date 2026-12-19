package com.ycloud.toolbox.statistics;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;

    public c() {
    }

    public void a(long r3) {
        this.k += r3;
    }

    public void b(long r3) {
        this.i += r3;
    }

    public void c(long r3) {
        this.h += r3;
    }

    public void d(long r3) {
        this.g += r3;
    }

    public void e() {
        this.o++;
    }

    public void f(long r3) {
        this.n += r3;
    }

    public void g(long r3) {
        this.j += r3;
    }

    public void h() {
        com.ycloud.toolbox.log.c.j(this, "MediaStats:InputFrameCnt - " + this.a + " DecoderOutputFrameCnt - " + this.b + " GlInputFrameCnt - " + this.e + " GlOutputFrameCnt - " + this.f + " EncodeInputFrameCnt - " + this.c + " EncodeOutputFrameCnt - " + this.d + " GlReaderCost - " + this.g + " mRGBA2YUVCost - " + this.p + " GlTextureUpdateImageCost - " + this.j + " GlTextureCliperCost - " + this.k + " GlProcessCost - " + this.h + " EncodeCost - " + this.i + " SofTEncodeThreadIdle - " + this.n + " SoftEncodeProcessdBreak - " + this.o + " TotalCost(except mux) - " + (this.m - this.l));
    }

    public void i() {
        this.e++;
    }

    public void j() {
        this.c++;
    }

    public void k(int r2) {
        this.d += r2;
    }

    public void l() {
        this.b++;
    }

    public void m() {
        this.a++;
    }

    public void n(long r1) {
        this.l = r1;
    }

    public void o(long r1) {
        this.m = r1;
    }
}
