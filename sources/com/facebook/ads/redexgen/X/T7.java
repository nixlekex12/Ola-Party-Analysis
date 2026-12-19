package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T7 extends KT {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ T4 A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[1].charAt(5) != '0') goto L6;
        A02[4] = "dM73aw5ks7hDwKSnbdFWLVfeJ3xGYIch";
        if (r7 >= r8) goto L14;
        int r9 = (r3[r7] - r6) - 81;
        String[] r2 = A02;
        if (r2[2].length() != r2[5].length()) goto L11;
        A02[7] = "CzI";
        r3[r7] = (byte) r9;
        r7 = r7 + 0;
        goto L3
    L11:
        A02[0] = "hwwcl2mktrJEeqefr8kwHu1pjzQ1LhvY";
        r3[r7] = (byte) r9;
        r7 = r7 + 1;
        goto L3
    L14:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{27, 46, 41, 42, 52, -27, 60, 38, 56, -27, 51, 42, 59, 42, 55, -27, 53, 55, 42, 53, 38, 55, 42, 41};
    }

    static {
        A02 = new String[]{"WjVP47fRQbzFkvh8jITH65ubc4v5SvCG", "KHLch0xvttS1s7pDGgDEm0ErGuqh2Feh", "", "N5tYdahQHQ8ekE9zsl4KMP3kvK277KXb", "RTyub6Z4XGd49fcp4oLDuBYuJ7e8bv6c", "EESkLRk7pQiV173Cki8Pyh", "g0C3qbvxb6pNRGtaTLmHtkzFJg0jsK6T", "9AN"};
        A02();
    }

    public T7(T4 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (T4.A0H(this.A00) == true) goto L6;
        T4.A06(this.A00).ADX(A00(0, 24, 116));
        return;
    }
}
