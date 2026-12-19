package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8N extends MX {
    public final /* synthetic */ LX A00;

    public C8N(LX r1) {
        this.A00 = r1;
    }

    private final void A00(MY r5) {
        if (LX.A02(this.A00) != null) goto L5;
        return;
    L5:
        if (LX.A07(this.A00) == false) goto L8;
        return;
    L8:
        if (r5.A00().getAction() != 0) goto L17;
        LX.A01(this.A00).removeCallbacksAndMessages(null);
        if (LX.A0A(this.A00, EnumC3571Qi.A05) == false) goto L13;
        LX.A04(this.A00);
        LX.A05(this.A00, true, false);
    L13:
        if (LX.A08(this.A00) == false) goto L18;
        LX.A01(this.A00).postDelayed(new C3440Lh(this), LX.A00(this.A00));
        return;
    L18:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((MY) r1);
    }
}
