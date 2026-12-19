package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class B7 {
    public int A00;

    public B7() {
    }

    public final void A00(int r2) {
        this.A00 |= r2;
    }

    public final void A01(int r3) {
        this.A00 &= r3 ^ (-1);
    }

    public final void A02(int r1) {
        this.A00 = r1;
    }

    public final boolean A03() {
        return A06(Integer.MIN_VALUE);
    }

    public final boolean A04() {
        return A06(4);
    }

    public final boolean A05() {
        return A06(1);
    }

    public final boolean A06(int r2) {
        if ((this.A00 & r2) != r2) goto L6;
        return true;
    L6:
        return false;
    }

    public void A07() {
        this.A00 = 0;
    }
}
