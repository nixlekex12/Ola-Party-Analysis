package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3893bF implements AnonymousClass61 {
    public final /* synthetic */ FY A00;

    public C3893bF(FY r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAl() {
        FY.A05(this.A00).set(true);
        FY.A00(this.A00).ACy(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAm() {
        FY.A00(this.A00).AD1(this.A00, AdError.CACHE_ERROR);
    }
}
