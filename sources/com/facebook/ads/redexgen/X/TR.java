package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TR implements InterfaceC3492Nh {
    public final WeakReference<B4> A00;

    public TR(B4 r2) {
        this.A00 = new WeakReference(r2);
    }

    public /* synthetic */ TR(B4 r1, BH r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3492Nh
    public final void ABh(boolean r2) {
        B4 cardLayout = this.A00.get();
        if (cardLayout == null) goto L6;
        B4.A08(cardLayout, r2);
        B4.A06(cardLayout);
        return;
    }
}
