package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3744Xd extends C6 {
    public static byte[] A01;
    public static String[] A02;
    public long A00;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 31);
        String[] r2 = A02;
        if (r2[3].charAt(7) != r2[7].charAt(7)) goto L8;
        String[] r9 = A02;
        r9[3] = "WF1W4nbxyUcfRBlDsHDD1CgmrC98ElX3";
        r9[7] = "aIs3tFZxis4srcfFD6vTbXobqrKXyR4d";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0A() {
        A01 = new byte[]{-40, -23, -26, -43, -24, -35, -29, -30, 5, 4, -29, -5, 10, -9, -38, -9, 10, -9};
    }

    static {
        A02 = new String[]{"lkUmj0P9ANZweJy", "AYR", "2bCiSP20yUx8Jjv69HyX94pfkMFX1Tn5", "GuptQSCxLEDTiFK9bPX0ljmbSmBcx9xx", "QILfBos", "yeLNYaj", "n8HrTtIUehfoTgx", "xV0sp6lxPyztL8QZzt7llBh4QSI4V12v"};
        A0A();
    }

    public C3744Xd() {
        super(null);
        this.A00 = -9223372036854775807L;
    }

    public static int A00(C3361Hz r0) {
        return r0.A0E();
    }

    public static Boolean A01(C3361Hz r1) {
        boolean r0 = true;
        if (r1.A0E() == 1) goto L5;
        r0 = false;
    L5:
        return Boolean.valueOf(r0);
    }

    public static Double A02(C3361Hz r1) {
        return Double.valueOf(Double.longBitsToDouble(r1.A0L()));
    }

    public static Object A03(C3361Hz r2, int r3) {
        switch(r3) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L3;
            case 5: goto L3;
            case 6: goto L3;
            case 7: goto L3;
            case 8: goto L7;
            case 9: goto L3;
            case 10: goto L15;
            case 11: goto L13;
            default: goto L3;
        };
    L3:
        String[] r4 = A02;
        String r1 = r4[3];
        String r5 = r4[7];
        if (r1.charAt(7) != r5.charAt(7)) goto L6;
        A02[2] = "Zl5TZ6M60aHBYOe9FM2F5W6f579JKUNd";
        return null;
    L6:
        throw new RuntimeException();
    L7:
        HashMap<String, Object> r6 = A08(r2);
        String[] r7 = A02;
        String r8 = r7[0];
        String r0 = r7[6];
        if (r8.length() != r0.length()) goto L6;
        String[] r9 = A02;
        r9[0] = "AtnlLuJZPUjXwht";
        r9[6] = "kJYayAh32s2xp3N";
        return r6;
    L13:
        return A07(r2);
    L15:
        return A06(r2);
    L17:
        return A09(r2);
    L19:
        return A05(r2);
    L21:
        return A01(r2);
    L23:
        return A02(r2);
    }

    public static String A05(C3361Hz r4) {
        int r3 = r4.A0I();
        int r2 = r4.A06();
        r4.A0Z(r3);
        return new String(r4.A00, r2, r3);
    }

    public static ArrayList<Object> A06(C3361Hz r4) {
        int r3 = r4.A0H();
        ArrayList<Object> r2 = new ArrayList(r3);
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        int count = A00(r4);
        r2.add(A03(r4, count));
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    public static Date A07(C3361Hz r4) {
        Date r1 = new Date((long) A02(r4).doubleValue());
        r4.A0Z(2);
        return r1;
    }

    public static HashMap<String, Object> A08(C3361Hz r5) {
        int r4 = r5.A0H();
        HashMap<String, Object> r3 = new HashMap(r4);
        int i = 0;
    L3:
        if (i >= r4) goto L5;
        String r1 = A05(r5);
        int count = A00(r5);
        r3.put(r1, A03(r5, count));
        i = i + 1;
        goto L3
    L5:
        return r3;
    }

    public static HashMap<String, Object> A09(C3361Hz r4) {
        HashMap<String, Object> r3 = new HashMap();
    L3:
        String r2 = A05(r4);
        int r1 = A00(r4);
        if (r1 == 9) goto L5;
        r3.put(r2, A03(r4, r1));
        goto L3
    L5:
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.C6
    public final void A0B(C3361Hz r7, long r8) throws C31699v {
        if (A00(r7) != 2) goto L17;
        String r3 = A05(r7);
        if (A04(8, 10, 119).equals(r3) == true) goto L8;
        return;
    L8:
        if (A00(r7) == 8) goto L10;
        return;
    L10:
        Map<String, Object> metadata = A08(r7);
        String name = A04(0, 8, 85);
        if (metadata.containsKey(name) == false) goto L18;
        double durationSeconds = ((Double) metadata.get(name)).doubleValue();
        if (durationSeconds <= 0.0d) goto L19;
        this.A00 = (long) (1000000.0d * durationSeconds);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        throw new C31699v();
    }

    @Override // com.facebook.ads.redexgen.X.C6
    public final boolean A0C(C3361Hz r2) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
