package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SE extends KT {
    public final /* synthetic */ SA A00;

    public SE(SA r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (SA.A0T(this.A00) == true) goto L6;
        C31418r r2 = SA.A09(this.A00);
        final int r1 = this.A00.getCurrentPositionInMillis();
        r2.A02(new AnonymousClass93(r1));
        SA.A07(this.A00).postDelayed(this, SA.A06(this.A00));
        return;
    }
}
