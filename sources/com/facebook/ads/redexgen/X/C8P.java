package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8P extends O7 {
    public final /* synthetic */ LX A00;

    public C8P(LX r1) {
        this.A00 = r1;
    }

    private final void A00(O8 r5) {
        if (LX.A07(this.A00) == true) goto L5;
        return;
    L5:
        if (LX.A08(this.A00) == false) goto L16;
        LX.A0B(this.A00, false);
        if (LX.A0A(this.A00, EnumC3571Qi.A04) == false) goto L9;
    L10:
        LX.A0C(this.A00, false);
        LX.A01(this.A00).postDelayed(new C3445Lm(this), LX.A00(this.A00));
        return;
    L9:
        if (LX.A09(this.A00) == true) goto L10;
        if (LX.A0A(this.A00, EnumC3571Qi.A03) == false) goto L17;
        LX.A04(this.A00);
        LX.A05(this.A00, true, true);
        return;
    L17:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((O8) r1);
    }
}
