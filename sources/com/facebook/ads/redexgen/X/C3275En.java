package com.facebook.ads.redexgen.X;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.En, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3275En extends C3814Zw {
    public C3275En() {
    }

    @Override // com.facebook.ads.redexgen.X.C30183l
    public final int A00(AccessibilityEvent r2) {
        return r2.getContentChangeTypes();
    }

    @Override // com.facebook.ads.redexgen.X.C30183l
    public final void A01(AccessibilityEvent r1, int r2) {
        r1.setContentChangeTypes(r2);
    }
}
