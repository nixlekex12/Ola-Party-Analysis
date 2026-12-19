package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class PC {
    public static final Map<String, WeakReference<PB>> A00 = null;

    static {
        A00 = new HashMap();
    }

    public static int A00() {
        return A00.size();
    }

    public static PB A01(C3780Yn r4, AbstractC3883b5 r5, int r6, P9 r7) {
        PB r3 = new PB(r4, r5, r4.A01().A09(), r6);
        r3.A0b(r7);
        r3.A0X();
        A00.put(r5.A0S(), new WeakReference(r3));
        return r3;
    }

    public static PB A02(String r1) {
        WeakReference<PB> r0 = A00.get(r1);
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public static void A03(AbstractC3883b5 r3, PB r4) {
        A00.put(r3.A0S(), new WeakReference(r4));
    }

    public static void A04(String r1) {
        A00.remove(r1);
    }
}
