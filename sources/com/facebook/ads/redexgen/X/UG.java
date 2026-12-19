package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UG implements MA {
    public final /* synthetic */ UD A00;

    public UG(UD r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.MA
    public final void AB6() {
        if (UD.A0Z(this.A00) == false) goto L9;
        if (UD.A0E(this.A00).get() == true) goto L9;
        UD.A0A(this.A00).A07(this.A00);
        return;
    L9:
        if (UD.A0a(this.A00) == true) goto L11;
    L15:
        UD.A04(this.A00).A04(J9.A07, null);
        UD.A06(this.A00).A43(UD.A08(this.A00).A6u());
        return;
    L11:
        if (UD.A0E(this.A00).get() == true) goto L15;
        if (UD.A0e(this.A00) == false) goto L15;
        this.A00.A0W.setToolbarActionMode(0);
        UD.A0Q(this.A00);
    }
}
