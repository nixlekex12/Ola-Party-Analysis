package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class KL {
    public static final Set<Object> A00 = null;
    public static final AtomicBoolean A01 = null;
    public static final AtomicReference<KJ> A02 = null;

    static {
        A00 = Collections.newSetFromMap(new WeakHashMap());
        A01 = new AtomicBoolean(true);
        A02 = new AtomicReference();
    }

    public static void A00(Throwable r2, Object r3) throws Throwable {
        if (A01.get() == false) goto L8;
        A00.add(r3);
        AbstractC3410Ka.A00().A9S(3306, r2);
        KJ contextRepairHelper = A02.get();
        if (contextRepairHelper == null) goto L9;
        contextRepairHelper.AFC(r2, r3);
        return;
    L9:
        return;
    L8:
        throw r2;
    }

    public static void A01(boolean r1, KJ r2) {
        A01.set(r1);
        A02.set(r2);
    }

    public static boolean A02(Object r1) {
        return A00.contains(r1);
    }
}
