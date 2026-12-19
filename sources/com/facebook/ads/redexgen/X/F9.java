package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F9 {
    public F9 A00;
    public C3322Gl A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public F9(long r3, int r5) {
        this.A04 = r3;
        this.A03 = ((long) r5) + r3;
    }

    public final int A00(long r3) {
        return ((int) (r3 - this.A04)) + this.A01.A00;
    }

    public final F9 A01() {
        this.A01 = null;
        F9 r0 = this.A00;
        this.A00 = null;
        return r0;
    }

    public final void A02(C3322Gl r2, F9 r3) {
        this.A01 = r2;
        this.A00 = r3;
        this.A02 = true;
    }
}
