package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZU extends KG {
    public final /* synthetic */ ZQ A00;
    public final /* synthetic */ C3386Jb A01;

    public ZU(ZQ r1, C3386Jb r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KG
    public final void A01() {
        if (ZQ.A01(this.A00).A06() == null) goto L6;
        ZQ.A01(this.A00).A06().onError(ZQ.A01(this.A00).A07(), L1.A00(this.A01));
        return;
    }
}
