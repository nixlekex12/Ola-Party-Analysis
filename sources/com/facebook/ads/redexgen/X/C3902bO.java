package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3902bO extends AbstractC29470s {
    public final /* synthetic */ C3901bN A00;

    public C3902bO(C3901bN r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29470s
    public final void A00() {
        InterfaceC3920bg r1 = C3901bN.A03(this.A00).A0P();
        if (C3901bN.A00(this.A00) == null) goto L9;
        boolean r0 = true;
    L5:
        r1.A3l(r0);
        if (C3901bN.A00(this.A00) == null) goto L10;
        C3901bN.A00(this.A00).AAz(this.A00);
        return;
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }
}
