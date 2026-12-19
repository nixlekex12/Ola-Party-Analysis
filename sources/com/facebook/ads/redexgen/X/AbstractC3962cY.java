package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3962cY {
    public InterfaceC3963cZ A00;

    public AbstractC3962cY() {
    }

    public final void A00() {
        InterfaceC3963cZ r0 = this.A00;
        if (r0 == null) goto L6;
        r0.onStart();
        return;
    }

    public final void A01() {
        InterfaceC3963cZ r0 = this.A00;
        if (r0 == null) goto L6;
        r0.onStop();
        return;
    }

    public final void A02(InterfaceC3963cZ r1) {
        this.A00 = r1;
    }
}
