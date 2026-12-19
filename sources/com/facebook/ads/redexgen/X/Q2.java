package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class Q2 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 93);
        String[] r2 = A01;
        if (r2[3].charAt(25) == r2[4].charAt(25)) goto L9;
        A01[7] = "ZkkNqMbSq2X5uLLX3N";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A00 = new byte[]{18, 10, 13, 19, 10, 12, -6, 9, 9, -8, 7, -6, 6, -2, 37, 38, 55, 42, 36, 38, 32, 46, 48, 37, 38, 45, 50, 53, 41, 39, 50, 43, 72, 76, 50, 54, 34, 57, 40, 53, 34, 19, 36, 38, 32, 23, 36, 17, 23, 32, 22, 34, 33, 27, 32, 38, -14, -18, -29, -5, -29, -28, -18, -25, -31, -16, -29, -17, -25, 13, -3, 12, -1, -1, 8, -7, 2, -1, 3, 1, 2, 14, -22, -38, -23, -36, -36, -27, -42, -18, -32, -37, -21, -33, -48, -63, -56, -68, -45, -62, -49, -48, -58, -52, -53, 13, -1, 13, 13, 3, 9, 8, -7, 3, -2};
    }

    static {
        A01 = new String[]{"FlapraKYinr7Nj6zb2x", "Je7Oc75DeV26JYLGdoAYQBFZl5wXaWlc", "6eSxJX", "aEepWtzNMaW6JZj4waJ23HNf2aIS7LoC", "JwlyhY0m7wRpvvwBZvP15fqQyn91MpTE", "PlE1oLNOrYKtW3AWK6zlObYGaKJphnE8", "QTcNGp4T1DOVQL9", "izKSydL2onnSjNYNNJlTpUx2BXz"};
        A02();
    }

    public static Map<String, String> A01(C31087f r8, String r9, String r10) {
        HashMap r4 = new HashMap();
        C8K r5 = new C8K(r8);
        int r7 = r8.getResources().getDisplayMetrics().widthPixels;
        int r6 = r8.getResources().getDisplayMetrics().heightPixels;
        r4.put(A00(LocationRequest.PRIORITY_NO_POWER, 10, 61), r8.A08().A02());
        r4.put(A00(56, 13, 37), r10);
        r4.put(A00(40, 16, 85), r9);
        r4.put(A00(14, 12, 100), String.valueOf(r5.A09()));
        r4.put(A00(82, 12, 26), String.valueOf((int) (r7 / LD.A02)));
        r4.put(A00(69, 13, 61), String.valueOf((int) (r6 / LD.A02)));
        r4.put(A00(32, 2, 124), r8.A04().A8H());
        r4.put(A00(34, 6, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), C8K.A04);
        r4.put(A00(26, 6, LocationRequest.PRIORITY_NO_POWER), Locale.getDefault().toString());
        r4.put(A00(94, 11, 0), A00(0, 6, 127));
        r4.put(A00(6, 8, 60), r5.A05());
        return r4;
    }
}
