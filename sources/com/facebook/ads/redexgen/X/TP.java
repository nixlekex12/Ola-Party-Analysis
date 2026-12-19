package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TP extends RD {
    public final /* synthetic */ B3 A00;

    public TP(B3 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (B3.A05(this.A00).A07() == true) goto L8;
        B3.A05(this.A00).A05();
        Map<String, String> r2 = new C3493Ni().A03(B3.A0A(this.A00)).A02(B3.A05(this.A00)).A05();
        B3.A03(this.A00).A9g(B3.A00(this.A00).A12(), r2);
        C1U.A07(B3.A00(this.A00).A0y(), B3.A02(this.A00));
        B3.A02(this.A00).A0E().A2k();
        C2O.A00(B3.A00(this.A00).A0N());
        if (B3.A06(this.A00) == null) goto L9;
        B3.A06(this.A00).A43(B3.A07(this.A00).A7B());
        return;
    L9:
        return;
    }
}
