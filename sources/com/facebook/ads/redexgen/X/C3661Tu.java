package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3661Tu extends KT {
    public final WeakReference<RE> A00;

    public C3661Tu(RE r2) {
        this.A00 = new WeakReference(r2);
    }

    public C3661Tu(WeakReference<RE> r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        RE viewabilityChecker = this.A00.get();
        if (viewabilityChecker == null) goto L6;
        viewabilityChecker.A0U();
        return;
    }
}
