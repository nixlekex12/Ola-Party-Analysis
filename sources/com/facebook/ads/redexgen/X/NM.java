package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NM {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public final String A07;

    public NM(String r3) {
        this.A01 = -1;
        this.A03 = -1;
        this.A04 = -1;
        this.A00 = -1;
        this.A05 = -1;
        this.A02 = -1;
        this.A06 = -1;
        this.A07 = r3;
    }

    public final NM A00(long r1) {
        this.A00 = r1;
        return this;
    }

    public final NM A01(long r1) {
        this.A01 = r1;
        return this;
    }

    public final NM A02(long r1) {
        this.A02 = r1;
        return this;
    }

    public final NM A03(long r1) {
        this.A03 = r1;
        return this;
    }

    public final NM A04(long r1) {
        this.A04 = r1;
        return this;
    }

    public final NM A05(long r1) {
        this.A05 = r1;
        return this;
    }

    public final NM A06(long r1) {
        this.A06 = r1;
        return this;
    }

    public final NN A07() {
        return new NN(this.A07, this.A01, this.A03, this.A04, this.A00, this.A05, this.A02, this.A06, null);
    }
}
