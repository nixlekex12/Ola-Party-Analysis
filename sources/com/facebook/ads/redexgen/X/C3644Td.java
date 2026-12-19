package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3644Td implements L8 {
    public final /* synthetic */ BI A00;

    public C3644Td(BI r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        BI.A0A(this.A00, false);
        if (BI.A00(this.A00) == null) goto L6;
        BI.A00(this.A00).setToolbarActionMode(this.A00.getCloseButtonStyle());
        return;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r4) {
        if (BI.A00(this.A00) == null) goto L6;
        BI.A00(this.A00).setProgressImmediate(100.0f * (1.0f - (r4 / this.A00.getAdInfo().A0G().A00())));
        return;
    }
}
