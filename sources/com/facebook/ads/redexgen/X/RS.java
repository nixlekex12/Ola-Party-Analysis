package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RS {
    public int A00;
    public int A01;
    public int A02;
    public RI A03;
    public Map<String, String> A04;
    public final int A05;
    public final int A06;

    public RS(int r1, int r2, int r3, int r4, int r5, Map<String, String> requestHeaders, RI r7) {
        this.A06 = r1;
        this.A00 = r2;
        this.A02 = r3;
        this.A05 = r4;
        this.A01 = r5;
        this.A04 = requestHeaders;
        this.A03 = r7;
    }

    public /* synthetic */ RS(int r1, int r2, int r3, int r4, int r5, Map r6, RI r7, RQ r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A05;
    }

    public final int A04() {
        return this.A06;
    }

    public final RI A05() {
        return this.A03;
    }

    public final Map<String, String> A06() {
        return this.A04;
    }
}
