package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JA {
    public static byte[] A02;
    public static String[] A03;
    public final J2 A00;
    public final String A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A03[4].charAt(5) != 'b') goto L6;
        A03[4] = "OpSsMbmoyiuJLyOxEkBMoj5ebplLMUgU";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 40);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{24, 30, 9, 31, 18, 27, 14};
    }

    static {
        A03 = new String[]{"0EK1zjbC0rvKFRySirHuNeKu7O6M1c2K", "EZ3WTNSY5ayWns4cE", "iOTwBXJJn2mTXQ1MI7WizzznsNyhmcwj", "DnXRTJeCR1MDANpnyW3y9Xegmk", "0BaBrbX1x0DXsftKwoONmcZPElrNX48m", "JdhHjDAP4IE4TNrXk8Fag99Jau", "kO1FJ5pbtA78NTGKnINecVB8MAIDEUuG", "0uD1E8KeZOnBJibGqVh9DEewsO4i87jr"};
        A01();
    }

    public JA(String r1, J2 r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    public static void A02(J9 r0, Map<String, String> r1, String r2, J2 r3) {
        A03(r0.A02(), r1, r2, r3);
    }

    public static void A03(String r3, Map<String, String> r4, String r5, J2 r6) {
        if (JC.A0B(r5, r3) == true) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
        r4 = new HashMap();
    L7:
        r4.put(A00(0, 7, 67), r3);
        r6.A9d(r5, r4);
    }

    public final void A04(J9 r2, Map<String, String> data) {
        A05(r2.A02(), data);
    }

    public final void A05(String r3, Map<String, String> data) {
        A03(r3, data, this.A01, this.A00);
    }
}
