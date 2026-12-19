package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3750Xj implements C1 {
    public final long A00;
    public final C0 A01;

    public C3750Xj(long r3) {
        this(r3, 0);
    }

    public C3750Xj(long r4, long r6) {
        this.A00 = r4;
        if (r6 != 0) goto L7;
        C2 r0 = C2.A03;
    L5:
        this.A01 = new C0(r0);
        return;
    L7:
        r0 = new C2(0, r6);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r2) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return false;
    }
}
