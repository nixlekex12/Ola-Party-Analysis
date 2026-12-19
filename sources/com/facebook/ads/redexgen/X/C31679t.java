package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31679t {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C3276Eo A04;
    public final boolean A05;
    public final boolean A06;

    public C31679t(C3276Eo r1, long r2, long r4, long r6, long r8, boolean r10, boolean r11) {
        this.A04 = r1;
        this.A03 = r2;
        this.A02 = r4;
        this.A00 = r6;
        this.A01 = r8;
        this.A06 = r10;
        this.A05 = r11;
    }

    public final C31679t A00(int r14) {
        return new C31679t(this.A04.A00(r14), this.A03, this.A02, this.A00, this.A01, this.A06, this.A05);
    }

    public final C31679t A01(long r13) {
        return new C31679t(this.A04, r13, this.A02, this.A00, this.A01, this.A06, this.A05);
    }
}
