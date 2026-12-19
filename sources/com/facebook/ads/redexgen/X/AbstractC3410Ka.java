package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3410Ka {
    public static String[] A00;
    public static final AtomicReference<KZ> A01 = null;

    static {
        A00 = new String[]{"XnOcKNlJJ8CDQQR", "VGhv6FkZrITxQRu9gbMUemqcetkh7B5f", "vVz2BTpV32jHfI", "d8hV", "Sy49NQqrKXgvTEWwSBtXX6HecYQBIBGU", "Db46iG0BOxvexN4G9aNEWNZ9mU0XJx13", "mKukGrwwCcIhJco4KmzrvmgYUSCtT5hL", "T8hiTRn5Amgadg81lccjSSIUWb1StHzV"};
        A01 = new AtomicReference(null);
    }

    public static KZ A00() {
        KZ r3 = A01.get();
        if (A00[5].charAt(26) != '0') goto L5;
        String[] r2 = A00;
        r2[7] = "JAkiPTeS8Sgp4wJmZ2cE1Xuhf0WoAHfE";
        r2[4] = "TWyum6rZOmg61QmMcVNeRxvFtffIUfDC";
        if (r3 != null) goto L10;
        KZ errorLogger = new C3680Un();
        return errorLogger;
    L10:
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static void A01(KZ r1) {
        A01.set(r1);
    }
}
