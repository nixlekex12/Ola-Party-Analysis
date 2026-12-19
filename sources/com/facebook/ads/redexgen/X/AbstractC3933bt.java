package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3933bt {
    public static byte[] A00;
    public static final C3932bs A01 = null;
    public static final GK[] A02 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 95);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{-2, 2, 7, -1, -4, 1, -63, 5, -8, -7, -1, -8, -10, 7, -63, -3, 9, 0, -63, -4, 1, 7, -8, 5, 1, -12, -1, -63, -27, -8, -7, -1, -8, -10, 7, -4, 2, 1, -39, -12, -10, 7, 2, 5, 12, -36, 0, 3, -1};
    }

    static {
        A02();     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
        Class<?> implClass = Class.forName(A00(0, 49, 52));     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
        C3932bs impl = (C3932bs) implClass.newInstance();     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
    L7:
        if (impl == null) goto L10;
    L8:
        A01 = impl;
        A02 = new GK[0];
        return;
    L10:
        impl = new C3932bs();
        goto L8
    L5:
        impl = null;
    L4:
        impl = null;
    L6:
        impl = null;
    L3:
        impl = null;
        goto L7
    }

    public static String A01(AbstractC30956o r1) {
        return A01.A03(r1);
    }
}
