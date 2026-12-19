package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3663Tw extends RD {
    public final /* synthetic */ C3659Ts A00;

    public C3663Tw(C3659Ts r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (C3659Ts.A08(this.A00) == false) goto L5;
    L6:
        C3659Ts.A01(this.A00).A05();
    L8:
        if (C3659Ts.A05(this.A00).get() == null) goto L11;
        ((InterfaceC3486Nb) C3659Ts.A05(this.A00).get()).ABj();
        return;
    L11:
        return;
    L5:
        if (C3659Ts.A01(this.A00).A07() == true) goto L8;
        goto L6
    }
}
