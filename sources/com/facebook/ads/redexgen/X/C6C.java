package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6C {
    public final long A00;
    public final C6B A01;
    public final String A02;
    public final boolean A03;

    public C6C(String r7, boolean r8, C6B r9) {
        this(r7, r8, r9, System.currentTimeMillis());
    }

    public C6C(String r1, boolean r2, C6B r3, long r4) {
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A00 = r4;
    }

    public static C6C A00() {
        return new C6C("", true, C6B.A06, -1);
    }

    public final long A01() {
        return this.A00;
    }

    public final C6B A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
