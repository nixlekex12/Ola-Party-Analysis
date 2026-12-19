package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.43, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass43 {
    public static final AnonymousClass42 A00 = null;

    static {
        if (Build.VERSION.SDK_INT < 21) goto L6;
        A00 = new C3809Zr();
        return;
    L6:
        A00 = new AnonymousClass42();
    }

    public static void A00(EdgeEffect r1, float r2, float r3) {
        A00.A00(r1, r2, r3);
    }
}
