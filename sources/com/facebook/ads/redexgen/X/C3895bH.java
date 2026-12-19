package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3895bH implements AnonymousClass61 {
    public final /* synthetic */ FY A00;
    public final /* synthetic */ boolean A01;

    public C3895bH(FY r1, boolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAl() {
        if (C3369Ih.A1R(FY.A02(this.A00)) == true) goto L5;
    L8:
        FY.A05(this.A00).set(true);
        FY.A00(this.A00).ACy(this.A00);
        return;
    L5:
        if (this.A01 == false) goto L8;
        FY r4 = this.A00;
        FY.A03(r4, PC.A01(FY.A02(r4), (FS) FY.A01(this.A00), 0, new C3896bI(this)));
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAm() {
        FY.A00(this.A00).AD1(this.A00, AdError.CACHE_ERROR);
    }
}
