package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZR extends KG {
    public final /* synthetic */ ZQ A00;

    public ZR(ZQ r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KG
    public final void A01() {
        if (ZQ.A01(this.A00).A06() == null) goto L6;
        ZQ.A01(this.A00).A06().onLoggingImpression(ZQ.A01(this.A00).A07());
        return;
    }
}
