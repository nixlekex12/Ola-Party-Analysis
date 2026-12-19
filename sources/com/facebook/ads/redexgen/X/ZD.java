package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZD extends KG {
    public final /* synthetic */ ZA A00;
    public final /* synthetic */ C3386Jb A01;

    public ZD(ZA r1, C3386Jb r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KG
    public final void A01() {
        if (ZA.A00(this.A00).A00() == null) goto L6;
        ZA.A00(this.A00).A00().onAdError(L1.A00(this.A01));
        return;
    }
}
