package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VU extends KT {
    public final /* synthetic */ VT A00;

    public VU(VT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        VT.A0A(this.A00, false);
        if (VT.A04(this.A00).getQueue().isEmpty() == false) goto L6;
        VT.A04(this.A00).execute(VT.A02(this.A00));
        return;
    }
}
