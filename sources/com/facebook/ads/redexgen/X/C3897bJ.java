package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3897bJ implements C6U {
    public final /* synthetic */ FY A00;

    public C3897bJ(FY r1) {
        this.A00 = r1;
    }

    private void A00(boolean r4) {
        if (r4 == false) goto L5;
        FY.A05(this.A00).set(true);
        FY.A00(this.A00).ACy(this.A00);
        return;
    L5:
        FY.A00(this.A00).AD1(this.A00, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        A00(true);
    }
}
