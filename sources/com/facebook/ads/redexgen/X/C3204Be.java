package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3204Be extends AbstractC3524On {
    public final /* synthetic */ C3200Ba A00;

    public C3204Be(C3200Ba r1) {
        this.A00 = r1;
    }

    private final void A00(AnonymousClass98 r2) {
        if (C3200Ba.A00(this.A00) != null) goto L5;
        return;
    L5:
        C3200Ba.A00(this.A00).onPause();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((AnonymousClass98) r1);
    }
}
