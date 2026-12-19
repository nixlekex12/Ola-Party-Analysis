package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3651Tk extends KT {
    public final /* synthetic */ AbstractC3506Nv A00;

    public C3651Tk(AbstractC3506Nv r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (this.A00.isPressed() == false) goto L6;
        AbstractC3506Nv r2 = this.A00;
        r2.postDelayed(this, AbstractC3506Nv.A00(r2));
        return;
    L6:
        this.A00.setPressed(true);
        AbstractC3506Nv r3 = this.A00;
        r3.postOnAnimationDelayed(AbstractC3506Nv.A01(r3), 250);
    }
}
