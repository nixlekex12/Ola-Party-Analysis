package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3649Ti implements InterfaceC3492Nh {
    public final WeakReference<BK> A00;

    public C3649Ti(BK r2) {
        this.A00 = new WeakReference(r2);
    }

    public /* synthetic */ C3649Ti(BK r1, BP r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3492Nh
    public final void ABh(boolean r2) {
        BK cardLayout = this.A00.get();
        if (cardLayout == null) goto L6;
        BK.A0B(cardLayout, r2);
        BK.A09(cardLayout);
        return;
    }
}
