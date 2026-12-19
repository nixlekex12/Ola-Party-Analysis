package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UU implements NS {
    public final /* synthetic */ UT A00;

    public UU(UT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACT(String r3) {
        this.A00.A0C.setProgress(100);
        this.A00.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACV(String r3) {
        this.A00.A05 = true;
        this.A00.A0B.setUrl(r3);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACn(int r2) {
        if (this.A00.A05 == false) goto L6;
        this.A00.A0C.setProgress(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACq(String r2) {
        this.A00.A0B.setTitle(r2);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACs() {
        this.A00.A0A.AB0(14);
    }
}
