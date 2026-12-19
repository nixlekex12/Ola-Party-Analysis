package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UJ implements O0 {
    public final /* synthetic */ UD A00;

    public UJ(UD r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.O0
    public final void AAh() {
        if (UD.A0e(this.A00) == false) goto L6;
        UD.A0Q(this.A00);
        this.A00.A0W.setToolbarActionMessage("");
        this.A00.A0W.setToolbarActionMode(0);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.O0
    public final void ACB() {
        UD.A0h(this.A00, false);
        UD.A05(this.A00).A07();
    }

    @Override // com.facebook.ads.redexgen.X.O0
    public final void ACC() {
        UD.A0h(this.A00, true);
        UD.A05(this.A00).A06();
    }
}
