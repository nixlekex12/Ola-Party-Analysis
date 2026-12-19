package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FZ extends AbstractC3868aq {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FY A01;
    public final /* synthetic */ C3881b3 A02;
    public final /* synthetic */ FS A03;
    public final /* synthetic */ C3780Yn A04;

    public FZ(FY r1, boolean r2, C3780Yn r3, FS r4, C3881b3 r5, int r6) {
        this.A01 = r1;
        this.A04 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A00 = r6;
        super(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3868aq
    public final void A00() {
        FY.A00(this.A01).AD1(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3868aq
    public final void A01(boolean r6) {
        FY.A0D = null;
        if (r6 == false) goto L6;
        this.A04.A00().AFq(this.A03.A12(), this.A02.A0w());
    L6:
        if (this.A00 != 0) goto L8;
        FY.A05(this.A01).set(true);
        FY.A00(this.A01).ACy(this.A01);
    L8:
        FY.A0A(this.A01, this.A04, this.A02, this.A00 + 1);
    }
}
