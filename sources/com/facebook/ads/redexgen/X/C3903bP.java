package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3903bP extends RD {
    public final /* synthetic */ C3901bN A00;

    public C3903bP(C3901bN r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (C3901bN.A05(this.A00).A07() == true) goto L14;
        C3901bN.A05(this.A00).A05();
        InterfaceC3920bg r1 = C3901bN.A03(this.A00).A0P();
        if (C3901bN.A01(this.A00) == null) goto L13;
        boolean r0 = true;
    L7:
        r1.A3k(r0);
        C3901bN.A03(this.A00).A0P().A2k();
        C2O.A00(C3901bN.A02(this.A00).A0N());
        Map<String, String> r2 = new C3493Ni().A03(C3901bN.A06(this.A00)).A02(C3901bN.A05(this.A00)).A04(C3901bN.A02(this.A00).A0O()).A05();
        C3901bN.A04(this.A00).A9g(C3901bN.A02(this.A00).A12(), r2);
        if (C3901bN.A02(this.A00) != null) goto L12;
        C1U r3 = null;
    L10:
        C1U.A07(r3, C3901bN.A03(this.A00));
        C3901bN.A06(this.A00).A0V();
        return;
    L12:
        r3 = C3901bN.A02(this.A00).A0y();
        goto L10
    L13:
        r0 = false;
        goto L7
    }
}
