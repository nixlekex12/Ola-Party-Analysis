package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3819a2 extends AnonymousClass36 {
    public C3819a2() {
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass36
    public final View.AccessibilityDelegate A00(final AnonymousClass37 r2) {
        return new AnonymousClass34(this, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass36
    public final C30273u A01(View.AccessibilityDelegate r3, View r4) {
        AccessibilityNodeProvider r1 = r3.getAccessibilityNodeProvider(r4);
        if (r1 != null) goto L5;
        return null;
    L5:
        return new C30273u(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass36
    public final boolean A02(View.AccessibilityDelegate r2, View r3, int r4, Bundle r5) {
        return r2.performAccessibilityAction(r3, r4, r5);
    }
}
