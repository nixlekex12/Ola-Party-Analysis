package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3868aq implements C6U {
    public final boolean A00;

    public abstract void A00();

    public abstract void A01(boolean r1);

    public AbstractC3868aq(boolean r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        if (this.A00 == false) goto L6;
        A00();
        return;
    L6:
        A01(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        A01(true);
    }
}
