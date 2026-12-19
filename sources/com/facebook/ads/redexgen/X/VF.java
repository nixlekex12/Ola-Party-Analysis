package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VF implements JK {
    public WeakReference<V2> A00;

    public VF(V2 r2) {
        this.A00 = new WeakReference(r2);
    }

    @Override // com.facebook.ads.redexgen.X.JK
    public final void ACX(boolean r3) {
        if (this.A00.get() == null) goto L6;
        this.A00.get().A1c(r3, false);
        return;
    }
}
