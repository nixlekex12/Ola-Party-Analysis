package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Trace;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29972q {
    public static void A00() {
        if (Build.VERSION.SDK_INT < 18) goto L6;
        Trace.endSection();
        return;
    }

    public static void A01(String r2) {
        if (Build.VERSION.SDK_INT < 18) goto L6;
        Trace.beginSection(r2);
        return;
    }
}
