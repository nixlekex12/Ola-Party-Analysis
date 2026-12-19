package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3541Pe {
    public int A00;
    public C1P A01;
    public String A02;
    public String A03;
    public final C1N A04;
    public final C29551a A05;
    public final C3780Yn A06;

    public C3541Pe(C3780Yn r2, C1N r3, C29551a r4) {
        this.A01 = C1P.A01(null);
        this.A00 = 1000;
        this.A06 = r2;
        this.A04 = r3;
        this.A05 = r4;
    }

    public static /* synthetic */ int A00(C3541Pe r0) {
        return r0.A00;
    }

    public static /* synthetic */ C1N A01(C3541Pe r0) {
        return r0.A04;
    }

    public static /* synthetic */ C1P A02(C3541Pe r0) {
        return r0.A01;
    }

    public static /* synthetic */ C29551a A03(C3541Pe r0) {
        return r0.A05;
    }

    public static /* synthetic */ C3780Yn A04(C3541Pe r0) {
        return r0.A06;
    }

    public static /* synthetic */ String A05(C3541Pe r0) {
        return r0.A03;
    }

    public static /* synthetic */ String A06(C3541Pe r0) {
        return r0.A02;
    }

    public final C3541Pe A07(int r1) {
        this.A00 = r1;
        return this;
    }

    public final C3541Pe A08(C1P r1) {
        this.A01 = r1;
        return this;
    }

    public final C3541Pe A09(String r1) {
        this.A02 = r1;
        return this;
    }

    public final C3541Pe A0A(String r1) {
        this.A03 = r1;
        return this;
    }

    public final C3543Pg A0B() {
        return new C3543Pg(this, null);
    }
}
