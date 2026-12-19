package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SQ implements C5T {
    public final /* synthetic */ C5V A00;
    public final /* synthetic */ C9P A01;

    public SQ(C9P r1, C5V r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.C5T
    public final boolean A8u() {
        if (this.A01.A0X() == false) goto L7;
        this.A01.A0W(this.A00);
        return true;
    L7:
        if (C9P.A0H(this.A01) == false) goto L10;
        return true;
    L10:
        return C9P.A0I(this.A01);
    }
}
