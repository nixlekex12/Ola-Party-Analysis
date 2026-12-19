package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC31258b {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 31;
        if (A01[0].charAt(17) == 'S') goto L9;
        A01[0] = "5vWxIODTobtAshUzPXWGHOLgD2JZewLd";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A00 = new byte[]{105, 105, 100, 104, 126, 105, 109, 114, 120, 126, 100, 126, 99, 111, 105, 122, 104, 46, 46, 35, 47, 57, 46, 42, 53, Utf8.REPLACEMENT_BYTE, 57, 35, 47, 56, 55, 35, 42, 57, 46, 47, 53, 51, 50};
    }

    static {
        A01 = new String[]{"y8PCDKtn8ucpWGHfqNdB7sz1AvxWDZl3", "5Uq5Tef01e5KR7nT6LwcHl3Vg4tg40ar", "x9FTdDf00FrCnddkCjcdWeA", "gJiYN9ifTBNONuuvPUf8ziVgoR00vK3d", "v3Miu0NURb4uLk241XhX4ihrJ8pIqCRx", "uSiAXhU6isZ", "cMhUI2Br8Brps1bGyIGx9oWkH3OZduaS", "WInOHqHvpegDLpa6TzR108vL1QbKC1c7"};
        A03();
    }

    public static String A01(C3779Ym r3) {
        return KE.A00(r3).getString(A00(0, 17, 36), null);
    }

    public static String A02(C3779Ym r3) {
        return KE.A00(r3).getString(A00(17, 22, 99), null);
    }

    public static void A04(C3779Ym r3) {
        KE.A00(r3).edit().remove(A00(17, 22, 99)).apply();
    }

    public static void A05(C3779Ym r3, String r4, String r5) {
        KE.A00(r3).edit().putString(A00(17, 22, 99), r4).putString(A00(0, 17, 36), r5).apply();
    }
}
