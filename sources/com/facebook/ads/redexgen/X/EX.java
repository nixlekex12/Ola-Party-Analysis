package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EX extends O7 {
    public final /* synthetic */ C30645h A00;

    public EX(C30645h r1) {
        this.A00 = r1;
    }

    private final void A00(O8 r3) {
        if (this.A00.A08 == null) goto L5;
        V2.A0L(this.A00.A08.getInternalNativeAd()).A1c(true, true);
    L5:
        C30645h.A00(this.A00).onPlayed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((O8) r1);
    }
}
