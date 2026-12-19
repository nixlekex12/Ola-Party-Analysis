package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LC {
    public static final AtomicReference<DisplayMetrics> A00 = null;

    static {
        A00 = new AtomicReference();
    }

    public static DisplayMetrics A00() {
        AtomicReference<DisplayMetrics> r1 = A00;
        if (r1.get() == null) goto L7;
        return r1.get();
    L7:
        return LD.A03;
    }
}
