package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.37, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass37 {
    public static final View.AccessibilityDelegate A01 = null;
    public static final AnonymousClass36 A02 = null;
    public final View.AccessibilityDelegate A00;

    static {
        if (Build.VERSION.SDK_INT < 16) goto L7;
        A02 = new C3819a2();
    L5:
        A01 = new View.AccessibilityDelegate();
        return;
    L7:
        A02 = new AnonymousClass36();
        goto L5
    }

    public AnonymousClass37() {
        this.A00 = A02.A00(this);
    }

    public final View.AccessibilityDelegate A00() {
        return this.A00;
    }

    public final C30273u A01(View r3) {
        return A02.A01(A01, r3);
    }

    public final void A02(View r2, int r3) {
        A01.sendAccessibilityEvent(r2, r3);
    }

    public final void A03(View r2, AccessibilityEvent r3) {
        A01.onPopulateAccessibilityEvent(r2, r3);
    }

    public final void A04(View r2, AccessibilityEvent r3) {
        A01.sendAccessibilityEventUnchecked(r2, r3);
    }

    public final boolean A05(View r2, AccessibilityEvent r3) {
        return A01.dispatchPopulateAccessibilityEvent(r2, r3);
    }

    public final boolean A06(ViewGroup r2, View r3, AccessibilityEvent r4) {
        return A01.onRequestSendAccessibilityEvent(r2, r3, r4);
    }

    public void A07(View r2, AccessibilityEvent r3) {
        A01.onInitializeAccessibilityEvent(r2, r3);
    }

    public void A08(View r3, C30253s r4) {
        A01.onInitializeAccessibilityNodeInfo(r3, r4.A0M());
    }

    public boolean A09(View r3, int r4, Bundle r5) {
        return A02.A02(A01, r3, r4, r5);
    }
}
