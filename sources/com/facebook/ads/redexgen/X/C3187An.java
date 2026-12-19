package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.An, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3187An extends Exception {
    public static byte[] A01;
    public static String[] A02;
    public final int A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[0].length() == 2) goto L13;
        A02[2] = "mthCjCtxSYf9ojX";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 76);
        if (A02[6].length() == 24) goto L13;
        A02[0] = "k";
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L13:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{76, 120, 105, 100, 98, 89, 127, 108, 110, 102, 45, 122, 127, 100, 121, 104, 45, 107, 108, 100, 97, 104, 105, 55, 45};
    }

    static {
        A02 = new String[]{"9U3wPdJIU", "2LGp", "pJySrIerQ92A61C", "DThvYGttjE9j20qDJ6yVSrG4WY8ID38s", "4d1rNabt9wBbosJplZDA5yWTcQ5bg7DE", "S2Er", "uH", "phkxp1nklLcjNUB8"};
        A01();
    }

    public C3187An(int r5) {
        super(A00(0, 25, 65) + r5);
        this.A00 = r5;
    }
}
