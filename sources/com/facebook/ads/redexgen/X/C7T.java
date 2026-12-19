package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7T extends MX {
    public final /* synthetic */ L7 A00;

    public C7T(L7 r1) {
        this.A00 = r1;
    }

    private final void A00(MY r3) {
        if (L7.A02(this.A00) != null) goto L6;
        return;
    L6:
        if (r3.A00().getAction() != 0) goto L9;
        L7.A00(this.A00).removeCallbacksAndMessages(null);
        L7.A0B(this.A00, new QX(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((MY) r1);
    }
}
