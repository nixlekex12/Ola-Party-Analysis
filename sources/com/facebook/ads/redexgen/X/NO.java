package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NO {
    public static byte[] A02;
    public static String[] A03;
    public boolean A00;
    public final U1 A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].charAt(3) == 'S') goto L11;
        String[] r2 = A03;
        r2[7] = "6YNWQQidVDsdqlc2Mjd0";
        r2[3] = "jinJQ2QcXnMSMR7RoRBd";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 5);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A02 = new byte[]{106, 101, 101, 74, 93, 111, 68, 70, 104, 68, 69, 95, 78, 69, 95, 103, 68, 74, 79, 78, 79, 17, 42, 37, 37, 10, 29, 39, 4, 10, 15, 46, 29, 14, 5, 31, 46, 5, 15, 81, 85, 90, 90, 117, 98, 70, 113, 103, 100, 123, 122, 103, 113, 81, 122, 112, 46, 36, 61, 59, 54, 122, 122, 52, 39, 60, 49, 38, 59, 61, 60, 122, 123, 114, 41, 38, 32, 43, 114, 41, 114, 114, 59, 52, 114, 122, 115, 37, 59, 60, 54, 61, 37, 124, 34, 55, 32, 52, 61, 32, Utf8.REPLACEMENT_BYTE, 51, 60, 49, 55, 114, 46, 46, 114, 115, 37, 59, 60, 54, 61, 37, 124, 34, 55, 32, 52, 61, 32, Utf8.REPLACEMENT_BYTE, 51, 60, 49, 55, 124, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 114, 46, 46, 114, 115, 54, 61, 49, 39, Utf8.REPLACEMENT_BYTE, 55, 60, 38, 114, 114, 114, 114, 114, 114, 114, 46, 46, 114, 115, 54, 61, 49, 39, Utf8.REPLACEMENT_BYTE, 55, 60, 38, 124, 48, 61, 54, 43, 114, 46, 46, 114, 115, 54, 61, 49, 39, Utf8.REPLACEMENT_BYTE, 55, 60, 38, 124, 48, 61, 54, 43, 124, 49, 58, 59, 62, 54, 32, 55, 60, 114, 114, 114, 114, 114, 114, 114, 46, 46, 114, 54, 61, 49, 39, Utf8.REPLACEMENT_BYTE, 55, 60, 38, 124, 48, 61, 54, 43, 124, 49, 58, 59, 62, 54, 32, 55, 60, 124, 62, 55, 60, 53, 38, 58, 114, 110, 114, 99, 123, 114, 41, 114, 114, 114, 114, 32, 55, 38, 39, 32, 60, 105, 114, 114, 47, 114, 114, 36, 51, 32, 114, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 114, 111, 114, 37, 59, 60, 54, 61, 37, 124, 34, 55, 32, 52, 61, 32, Utf8.REPLACEMENT_BYTE, 51, 60, 49, 55, 124, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 105, 114, 114, 59, 52, 114, 122, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 32, 55, 33, 34, 61, 60, 33, 55, 23, 60, 54, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, 49, 61, 60, 33, 61, 62, 55, 124, 62, 61, 53, 122, 117, 19, 28, 28, 51, 36, 0, 55, 33, 34, 61, 60, 33, 55, 23, 60, 54, 104, 117, 114, 121, 114, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 32, 55, 33, 34, 61, 60, 33, 55, 23, 60, 54, 123, 105, 114, 114, 47, 114, 114, 59, 52, 114, 122, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 54, 61, Utf8.REPLACEMENT_BYTE, 17, 61, 60, 38, 55, 60, 38, 30, 61, 51, 54, 55, 54, 23, 36, 55, 60, 38, 1, 38, 51, 32, 38, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, 49, 61, 60, 33, 61, 62, 55, 124, 62, 61, 53, 122, 117, 19, 28, 28, 51, 36, 22, 61, Utf8.REPLACEMENT_BYTE, 17, 61, 60, 38, 55, 60, 38, 30, 61, 51, 54, 55, 54, 104, 117, 114, 121, 114, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 54, 61, Utf8.REPLACEMENT_BYTE, 17, 61, 60, 38, 55, 60, 38, 30, 61, 51, 54, 55, 54, 23, 36, 55, 60, 38, 1, 38, 51, 32, 38, 123, 105, 114, 114, 47, 114, 114, 59, 52, 114, 122, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 62, 61, 51, 54, 23, 36, 55, 60, 38, 23, 60, 54, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, 49, 61, 60, 33, 61, 62, 55, 124, 62, 61, 53, 122, 117, 19, 28, 28, 51, 36, 30, 61, 51, 54, 23, 36, 55, 60, 38, 23, 60, 54, 104, 117, 114, 121, 114, 60, 36, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 13, 51, 60, 13, 38, 124, 62, 61, 51, 54, 23, 36, 55, 60, 38, 23, 60, 54, 123, 105, 114, 114, 47, 47, 114, 49, 51, 38, 49, 58, 122, 55, 32, 32, 123, 114, 41, 114, 114, 49, 61, 60, 33, 61, 62, 55, 124, 62, 61, 53, 122, 117, 51, 60, 13, 60, 51, 36, 59, 53, 51, 38, 59, 61, 60, 13, 38, 59, Utf8.REPLACEMENT_BYTE, 59, 60, 53, 13, 55, 32, 32, 61, 32, 104, 117, 114, 121, 114, 55, 32, 32, 124, Utf8.REPLACEMENT_BYTE, 55, 33, 33, 51, 53, 55, 123, 105, 47, 47, 123, 122, 123, 123, 105};
    }

    static {
        A03 = new String[]{"LmKV0vies2yKzOatCTvdNkioufxejCG9", "NFLVmCZa277818VmZZ44o4VnddjY0G", "VEYTkYrZyGJHkQMFJ6r271ULcITBjkmP", "QAYXVPOyB3q0GFKcmaeo", "Gi5tRpcY", "pjHEhG2Dj870L2LSHBRlpkG", "H2ZPqTwArbqxA8DeWP2m9Ve", "WDxae7s2p2mOylBC2o4p"};
        A02();
    }

    public NO(U1 r2) {
        this.A00 = true;
        this.A01 = r2;
    }

    public static long A00(String r5, String r6) {
        String r1 = r5.substring(r6.length());
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return -1;
    L11:
        long r3 = Long.parseLong(r1);     // Catch: NumberFormatException -> L10
        if (r3 >= 0) goto L9;
        return -1;
    L9:
        return r3;
    L10:
        return -1;
    }

    public final void A03() {
        if (this.A00 == true) goto L6;
        return;
    L6:
        if (this.A01.canGoBack() == false) goto L8;
    L9:
        this.A00 = false;
        return;
    L8:
        if (this.A01.canGoForward() == true) goto L9;
        this.A01.A05(A01(57, 693, 87));
    }

    public final void A04(String r5) {
        if (this.A00 == true) goto L5;
        return;
    L5:
        String[] r2 = A03;
        String r1 = r2[7];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L8;
        String[] r3 = A03;
        r3[4] = "lMaXHRAU";
        r3[1] = "QM70xrbmIGMjqTbaypH7CHN9HGfK3S";
        String r4 = A01(40, 17, 17);
        if (r5.startsWith(r4) == false) goto L13;
        this.A01.A0H(A00(r5, r4));
        return;
    L13:
        String r6 = A01(0, 22, 46);
        if (r5.startsWith(r6) == false) goto L16;
        this.A01.A0F(A00(r5, r6));
        return;
    L16:
        String r7 = A01(22, 18, 110);
        if (r5.startsWith(r7) == false) goto L20;
        this.A01.A0G(A00(r5, r7));
        return;
    L20:
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A05(boolean r1) {
        this.A00 = r1;
    }
}
