package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3348Hm {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;

    public C3348Hm(byte[] r7, int r8) {
        C3360Hy r2 = new C3360Hy(r7);
        r2.A07(r8 * 8);
        this.A04 = r2.A04(16);
        this.A02 = r2.A04(16);
        this.A05 = r2.A04(24);
        this.A03 = r2.A04(24);
        this.A06 = r2.A04(20);
        this.A01 = r2.A04(3) + 1;
        this.A00 = r2.A04(5) + 1;
        this.A07 = ((((long) r2.A04(4)) & 15) << 32) | (((long) r2.A04(32)) & 4294967295L);
    }

    public final int A00() {
        return this.A00 * this.A06;
    }

    public final long A01() {
        return (this.A07 * 1000000) / ((long) this.A06);
    }
}
