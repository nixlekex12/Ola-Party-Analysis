package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31599k {
    public int A00;
    public int A01;
    public C31709w A02;
    public boolean A03;

    public C31599k() {
    }

    public /* synthetic */ C31599k(RunnableC31569h r1) {
        this();
    }

    public static /* synthetic */ int A00(C31599k r0) {
        return r0.A01;
    }

    public static /* synthetic */ int A01(C31599k r0) {
        return r0.A00;
    }

    public static /* synthetic */ boolean A02(C31599k r0) {
        return r0.A03;
    }

    public final void A03(int r2) {
        this.A01 += r2;
    }

    public final void A04(int r4) {
        boolean r2 = true;
        if (this.A03 == true) goto L5;
    L10:
        this.A03 = true;
        this.A00 = r4;
        return;
    L5:
        if (this.A00 == 4) goto L10;
        if (r4 != 4) goto L9;
    L7:
        AbstractC3336Ha.A03(r2);
        return;
    L9:
        r2 = false;
        goto L7
    }

    public final void A05(C31709w r2) {
        this.A02 = r2;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(C31709w r2) {
        if (r2 == this.A02) goto L5;
    L8:
        return true;
    L5:
        if (this.A01 > 0) goto L8;
        if (this.A03 == true) goto L8;
        return false;
    }
}
