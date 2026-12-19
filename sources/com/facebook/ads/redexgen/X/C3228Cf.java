package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3228Cf {
    public static byte[] A05;
    public static String[] A06;
    public final int A00;
    public final C3 A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 2);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{110, 117, 103, -120, -70, -70, -68, -76, -80, -75, -82, 103, -120, -116, -102, 116, -118, -101, -103, 103, -86, -71, -64, -73, -69, -74, 103, -76, -74, -85, -84, 117, -102, -72, -89, -87, -79, -117, -76, -87, -72, -65, -74, -70, -81, -75, -76, -120, -75, -66, -103, -78, -73, -71, -76, -76, -77, -74, -72, -87, -88, 100, -76, -74, -77, -72, -87, -89, -72, -83, -77, -78, 100, -73, -89, -84, -87, -79, -87, 100, -72, -67, -76, -87, 100, 107, -118, -119, -118, 88, -76, -77, -76, -60, -64, -62, -53, -64, -54, -52, -43, -38};
    }

    static {
        A06 = new String[]{"ACQ", "Z1SKPMzbMAJhhabQH0qvIzzSk7pS7MzN", "6aLpRH6Tia4Sh8DeOCrm6uJB9pdHn", "T4Je7I0RF5bnUk10PIFXPnn9hg731vE9", "YJYhptho8kfm6vGcPcLLXGA80bzp3", "trfcxoKHMENKiNLiuCQzDNtcz23hOMTL", "PokKsHpwVBHIedcIPmeYCrQhpW", "5FKTxH2gEdxAxWs98iwby2xSeh4hilLh"};
        A02();
    }

    public C3228Cf(boolean r3, String r4, int r5, byte[] r6, int r7, int r8, byte[] r9) {
        boolean r1 = true;
        if (r5 != 0) goto L9;
        boolean r0 = true;
    L5:
        if (r9 != null) goto L8;
    L6:
        AbstractC3336Ha.A03(r1 ^ r0);
        this.A03 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A04 = r9;
        this.A01 = new C3(A00(r4), r6, r7, r8);
        return;
    L8:
        r1 = false;
        goto L6
    L9:
        r0 = false;
        goto L5
    }

    public static int A00(String r8) {
        if (r8 != null) goto L6;
        return 1;
    L6:
        switch(r8.hashCode()) {
            case 3046605: goto L23;
            case 3046671: goto L20;
            case 3049879: goto L17;
            case 3049895: goto L11;
            default: goto L7;
        };
    L7:
        byte r0 = -1;
    L8:
        switch(r0) {
            case 0: goto L26;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L25;
            default: goto L9;
        };
    L9:
        Log.w(A01(32, 18, 68), A01(50, 36, 66) + r8 + A01(0, 32, 69));
        return 1;
    L25:
        return 2;
    L26:
        return 1;
    L11:
        String[] r2 = A06;
        if (r2[6].length() == r2[4].length()) goto L28;
        String[] r3 = A06;
        r3[6] = "rNJbBmSCz61bnA88RIw0tsQVuO";
        r3[4] = "wNvz1GaKF14i8ay7xmv7DcMchQNLl";
        if (r8.equals(A01(98, 4, 101)) == false) goto L7;
        r0 = 1;
        goto L8
    L28:
        throw new RuntimeException();
    L17:
        if (r8.equals(A01(94, 4, 91)) == false) goto L7;
        r0 = 0;
        goto L8
    L20:
        if (r8.equals(A01(90, 4, 79)) == false) goto L7;
        r0 = 3;
        goto L8
    L23:
        if (r8.equals(A01(86, 4, 37)) == false) goto L7;
        r0 = 2;
        goto L8
    }
}
