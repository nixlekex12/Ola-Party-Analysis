package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class K0 {
    public static Map<String, Long> A00;
    public static Map<String, Long> A01;
    public static Map<String, String> A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A04 = new byte[]{-35, 43, -14, -35, 43, -14, -35, 28, -14, -35, 28, -14, -35, 28, -22, -24, -27, -19, -23, 26, -19, 23, -20, 10, 0, 5, -2, -73, 3, -8, 10, 11, -73, -8, -5, -73, 9, -4, 10, 7, 6, 5, 10, -4, 5, 3, 18, -22, -1, 17, 18, -16, 3, 17, 14, 13, 12, 17, 3};
    }

    static {
        A05 = new String[]{"WcKxqk7L6BbuUQ1o7qmtmX6WSmYBceUW", "BgR1wHMut0LLHWxcn1vNnqjOmnDpA7yk", "nofrFHfyJT7pmG0QketyEOeNZ4PDBNqx", "tJ6rTzDc1vJYhzSuFM6hiX1fKi0tAXSV", "zeDIr51bIn8XcOdXOM6dVjfvh9EOKJZZ", "x4ZdmXYSSnH60B6WOaypztUTceO04NF4", "XXJyOaEVU", "eLFDRkAKNxNhqN4Dib4JBju5Hz9f2MYZ"};
        A04();
        A01 = new ConcurrentHashMap();
        A00 = new ConcurrentHashMap();
        A02 = new ConcurrentHashMap();
        A03 = false;
    }

    public static long A00(String r1, EnumC3390Jg r2) {
        if (A01.containsKey(r1) == false) goto L7;
        return A01.get(r1).longValue();
    L7:
        switch(C3409Jz.A00[r2.ordinal()]) {
            case 1: goto L10;
            case 2: goto L10;
            case 3: goto L10;
            case 4: goto L10;
            default: goto L8;
        };
    L8:
        return -1000;
    L10:
        return 15000;
    }

    public static String A02(K1 r5) {
        String r4 = A01(22, 22, 87);
        String r3 = A01(14, 8, 116);
        AbstractC3399Jp.A05(A01(44, 15, 94), r4, r3);
        return A02.get(A03(r5));
    }

    public static String A03(K1 r5) {
        Locale r4 = Locale.US;
        Object[] r3 = new Object[5];
        int r2 = 0;
        r3[0] = r5.A08();
        r3[1] = r5.A06();
        if (r5.A07() != null) goto L10;
        int r0 = 0;
    L5:
        r3[2] = Integer.valueOf(r0);
        if (r5.A07() != null) goto L9;
    L7:
        r3[3] = Integer.valueOf(r2);
        r3[4] = Integer.valueOf(r5.A04());
        return String.format(r4, A01(0, 14, 120), r3);
    L9:
        r2 = r5.A07().A01();
        goto L7
    L10:
        r0 = r5.A07().A00();
        goto L5
    }

    public static void A05(long r3, K1 r5) {
        A01.put(A03(r5), Long.valueOf(r3));
    }

    public static void A06(K1 r4) {
        A00.put(A03(r4), Long.valueOf(System.currentTimeMillis()));
    }

    public static void A07(String r2, K1 r3) {
        A02.put(A03(r3), r2);
    }

    public static boolean A08(K1 r8) {
        if (A03 == false) goto L5;
        return false;
    L5:
        String r4 = A03(r8);
        if (A00.containsKey(r4) == true) goto L8;
        return false;
    L8:
        Long r3 = A00.get(r4);
        if (A05[3].charAt(17) != 'M') goto L11;
        A05[6] = "HNdF4hlEpt9Mz";
        long r5 = r3.longValue();
        long r6 = A00(r4, r8.A06());
        if ((System.currentTimeMillis() - r5) >= r6) goto L16;
        return true;
    L16:
        return false;
    L11:
        throw new RuntimeException();
    }
}
