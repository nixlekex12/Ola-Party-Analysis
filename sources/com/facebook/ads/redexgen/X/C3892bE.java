package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3892bE implements InterfaceC29711q {
    public final /* synthetic */ FY A00;

    public C3892bE(FY r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29711q
    public final void ACZ(AdError r3) {
        FY.A00(this.A00).AD1(this.A00, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29711q
    public final void ACa() {
        FY.A05(this.A00).set(true);
        FY.A00(this.A00).ACy(this.A00);
    }
}
