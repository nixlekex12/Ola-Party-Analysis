package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZC extends KG {
    public final /* synthetic */ ZB A00;

    public ZC(ZB r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KG
    public final void A01() {
        if (ZA.A00(this.A00.A01).A00() == null) goto L6;
        ZA.A00(this.A00.A01).A00().onAdsLoaded();
        return;
    }
}
