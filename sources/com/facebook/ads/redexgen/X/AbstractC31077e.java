package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC31077e {
    public static final AtomicReference<C3779Ym> A00 = null;

    static {
        A00 = new AtomicReference();
    }

    public static C3779Ym A00() {
        return A00.get();
    }

    public static void A01(C3779Ym r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        AbstractC31067d.A00(A00, null, r2);
    }
}
