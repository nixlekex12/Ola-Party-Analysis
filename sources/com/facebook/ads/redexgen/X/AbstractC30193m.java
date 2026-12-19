package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30193m {
    public static final C30183l A00 = null;

    static {
        if (Build.VERSION.SDK_INT < 19) goto L7;
        A00 = new C3275En();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 16) goto L9;
        A00 = new C3814Zw();
        return;
    L9:
        A00 = new C30183l();
    }

    public static int A00(AccessibilityEvent r1) {
        return A00.A00(r1);
    }

    public static void A01(AccessibilityEvent r1, int r2) {
        A00.A01(r1, r2);
    }
}
