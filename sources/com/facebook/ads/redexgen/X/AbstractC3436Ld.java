package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3436Ld {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 90);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{-47, -34, -44, -30, -33, -39, -44, -98, -32, -43, -30, -35, -39, -29, -29, -39, -33, -34, -98, -79, -77, -77, -75, -61, -61, -49, -66, -75, -60, -57, -65, -62, -69, -49, -61, -60, -79, -60, -75, 41, 53, 52, 52, 43, 41, 58, 47, 60, 47, 58, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A01 = new String[]{"jOafuIGjbmGqGJCoIRCXQtou", "4aVS6XGMEh0UEp1LrL0", "WT7BdI1qWTWyKDUxoAWdDMpw07Ptfw8", "q0ourOn8MOENNWhqaGRKGcv5B4gp2pTE", "Hqz5MCTyQHD2ORxnmIkx6S6it7H3yU", "Fz45vwCH8U7UwOfOH", "", "zqPhk"};
        A02();
    }

    public static EnumC3435Lc A00(Context r3) {
        int result = r3.checkCallingOrSelfPermission(A01(0, 39, 22));
        if (result != 0) goto L5;
        NetworkInfo r1 = ((ConnectivityManager) r3.getSystemService(A01(39, 12, 108))).getActiveNetworkInfo();
        if (r1 == null) goto L11;
        if (r1.isConnected() == false) goto L11;
        int result2 = r1.getType();
        if (result2 != 0) goto L29;
        int result3 = r1.getSubtype();
        switch(result3) {
            case 1: goto L27;
            case 2: goto L27;
            case 3: goto L20;
            case 4: goto L27;
            case 5: goto L20;
            case 6: goto L20;
            case 7: goto L27;
            case 8: goto L20;
            case 9: goto L20;
            case 10: goto L20;
            case 11: goto L27;
            case 12: goto L20;
            case 13: goto L19;
            case 14: goto L20;
            case 15: goto L20;
            default: goto L17;
        };
    L20:
        EnumC3435Lc r4 = EnumC3435Lc.A04;
        String[] r2 = A01;
        String r5 = r2[7];
        String r0 = r2[1];
        int r6 = r5.length();
        int result4 = r0.length();
        if (r6 == result4) goto L25;
        String[] r7 = A01;
        r7[5] = "oOnk32K9Wq3P4PSiK";
        r7[2] = "1DJY3gVRyF4DGenl9OyLPgUFJXOtxby";
        return r4;
    L25:
        throw new RuntimeException();
    L17:
        return EnumC3435Lc.A08;
    L19:
        return EnumC3435Lc.A05;
    L27:
        return EnumC3435Lc.A03;
    L29:
        return EnumC3435Lc.A06;
    L11:
        return EnumC3435Lc.A07;
    L5:
        return EnumC3435Lc.A08;
    }
}
