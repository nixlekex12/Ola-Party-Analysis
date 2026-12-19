package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UW implements C5T {
    public final /* synthetic */ UT A00;

    public UW(UT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C5T
    public final boolean A8u() {
        if (this.A00.A0E.canGoBack() == false) goto L6;
        this.A00.A0E.goBack();
        return true;
    L6:
        return false;
    }
}
