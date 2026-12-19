package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2Q implements Serializable {
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public double A07;
    public double A08;
    public double A09;
    public int A0A;

    public C2Q(double r1) {
        this.A04 = r1;
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A03;
    }

    public final double A02() {
        return this.A05;
    }

    public final double A03() {
        return this.A06;
    }

    public final double A04() {
        return this.A07;
    }

    public final double A05() {
        if (this.A0A != 0) goto L7;
        return 0.0d;
    L7:
        return this.A08;
    }

    public final void A06() {
        this.A00 = 0.0d;
        this.A02 = 0.0d;
        this.A03 = 0.0d;
        this.A05 = 0.0d;
        this.A0A = 0;
        this.A07 = 0.0d;
        this.A08 = 1.0d;
        this.A09 = 0.0d;
    }

    public final void A07() {
        this.A01 = 0.0d;
    }

    public final void A08(double r7, double r9) {
        this.A0A++;
        double r4 = this.A07 + r7;
        this.A07 = r4;
        this.A02 = r9;
        double r2 = this.A09 + (r9 * r7);
        this.A09 = r2;
        this.A00 = r2 / r4;
        this.A08 = Math.min(this.A08, r9);
        this.A05 = Math.max(this.A05, r9);
        if (r9 < this.A04) goto L6;
        this.A03 += r7;
        double r3 = this.A01 + r7;
        this.A01 = r3;
        this.A06 = Math.max(this.A06, r3);
        return;
    L6:
        this.A01 = 0.0d;
    }
}
