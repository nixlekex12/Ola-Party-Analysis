package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class K1 {
    public static byte[] A0C;
    public static String[] A0D;
    public int A00;
    public C31087f A01;
    public EnumC3390Jg A02;
    public LQ A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public final C8Z A09;
    public final AdPlacementType A0A;
    public final C3395Jl A0B;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 87);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0C = new byte[]{-69, -68, -91, -88, -61, -87, -68, -76, -87, -74, -83, -87, -78, -89, -87, -61, -72, -67, -76, -87, 18, 21, 48, 35, 22, 33, 32, 35, 37, 26, 31, 24, 48, 20, 32, 31, 23, 26, 24, 48, 29, 18, 36, 37, 48, 38, 33, 21, 18, 37, 22, 48, 37, 26, 30, 22, 10, 17, 12, 39, 17, 12, -32, -25, -30, -3, -14, -25, -21, -29, -3, -14, -19, -23, -29, -20, -29, -20, -23, -27, -18, -12, -1, -14, -27, -15, -11, -27, -13, -12, -1, -23, -28, -73, -61, -60, -60, -75, -50, -49, -41, -39, -23, -53, -50, -23, -45, -50, 11, 30, 26, 24, 7, 37, 14, 15, 20, 26, 25, -16, -19, -15, -17, -16, -4, -5, -10, -8, -13, -65, -70, -68, -73, -43, -68, -62, -73, -67, -4, 6, 18, 0, 8, -1, 7, -4, 18, -12, -9, 18, -8, 11, 3, -8, 5, -4, -8, 1, -10, -8, -14, -18, 6, -7, -20, -6, -5, -7, -16, -22, -5, -20, -21, -43, -54, -36, -35, -24, -36, -54, -33, -50, -51, -24, -43, -40, -52, -54, -43, -50, 22, 29, 21, 39, 9, 12, 27, 39, 26, 13, 25, 29, 13, 27, 28, 13, 12, -86, -90, -101, -99, -97, -89, -97, -88, -82, -71, -93, -98, -59, -63, -74, -72, -70, -62, -70, -61, -55, -44, -55, -50, -59, -70, 39, 26, 38, 42, 26, 40, 41, 52, 41, 30, 34, 26, 28, 29, 10, 12, 20, 40, 29, 27, 10, 12, 14, -49, -64, -56, -53, -57, -68, -49, -64, -38, -60, -65, 14, -1, 13, 14, 25, 7, 9, -2, -1, -30, -44, -49, -33, -45};
    }

    static {
        A0D = new String[]{"D9utVieqpHmzq", "1reJ20tywIkt8c03XFg68iFkPgUpcQh9", "1hiVgm3FzyAWthqubctijKn7iSl8t7OZ", "2MGbhVYWK6vnLzanQZMPK5FLJbU6N2Mg", "tHlP6Jv5sj70nCQXOaNATx3kiWqPf1Tp", "kSrICwDX6P2QTtBsWrInLj9wi3Ca9feR", "Z5GcmA6HHHf7tKUPWv2sbOMAsuTj15Gl", "CZogAanemwBaq"};
        A02();
    }

    public K1(C31087f r2, String r3, LQ r4, EnumC3390Jg r5, int r6, C3395Jl r7, String r8, String r9, String r10, C8Z r11) {
        this.A01 = r2;
        this.A06 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A00 = r6;
        this.A0B = r7;
        this.A0A = r5.A04();
        this.A07 = r8;
        this.A05 = r9;
        this.A04 = r10;
        this.A09 = r11;
    }

    private long A00() {
        SharedPreferences r5 = KE.A00(this.A01);
        String r4 = A01(0, 0, 83);
        String r3 = A01(173, 17, 50);
        String r6 = r5.getString(r3, r4);
        if (r6 != null) goto L5;
        return 0;
    L5:
        String r7 = Locale.getDefault().toString();
        if (A0D[5].length() != 32) goto L8;
        String[] r2 = A0D;
        r2[7] = "UbRIo10SAcnK0";
        r2[0] = "rMKDtS17rDD7f";
        if (r6.equals(r7) == true) goto L12;
        r5.edit().putString(r3, Locale.getDefault().toString()).apply();
        return 0;
    L12:
        return C2T.A00(this.A01.A01()).A09();
    L8:
        throw new RuntimeException();
    }

    private void A03(Map<String, String> params, String r2, String r3) {
        params.put(r2, r3);
    }

    public final int A04() {
        return this.A00;
    }

    public final C8Z A05() {
        return this.A09;
    }

    public final EnumC3390Jg A06() {
        return this.A02;
    }

    public final LQ A07() {
        return this.A03;
    }

    public final String A08() {
        return this.A06;
    }

    public final Map<String, String> A09(Map<String, String> r9) {
        HashMap r3 = new HashMap(r9);
        String r4 = C6E.A00().A03();
        A03(r3, A01(125, 4, 91), r4);
        if (C6E.A00().A04() == false) goto L52;
        String r5 = A01(0, 1, 52);
    L5:
        A03(r3, A01(129, 9, 31), r5);
        String r6 = String.valueOf(this.A09.A99());
        A03(r3, A01(93, 5, 29), r6);
        String idfaFlag = A01(207, 12, 3);
        A03(r3, idfaFlag, this.A06);
        if (this.A0A == AdPlacementType.UNKNOWN) goto L8;
        String r7 = this.A0A.toString().toLowerCase();
        A03(r3, A01(219, 14, 30), r7);
    L8:
        LQ r0 = this.A03;
        if (r0 == null) goto L11;
        String r8 = String.valueOf(r0.A01());
        A03(r3, A01(276, 5, 52), r8);
        String r10 = String.valueOf(this.A03.A00());
        A03(r3, A01(119, 6, 81), r10);
    L11:
        EnumC3390Jg r1 = this.A02;
        if (r1 == null) goto L14;
        String r11 = String.valueOf(r1.A03());
        A03(r3, A01(256, 11, 36), r11);
    L14:
        C8Z r12 = this.A09;
        C31087f r13 = this.A01;
        String[] r2 = A0D;
        String idfaFlag2 = r2[1];
        String r14 = r2[3];
        if (idfaFlag2.charAt(22) != r14.charAt(22)) goto L17;
        String[] r15 = A0D;
        r15[1] = "IzDezfH0vo2hFBj3g0HaogFvU1PF9PgW";
        r15[3] = "07eFZyxYDfzIdCogAj5SagFmNdTPnXPY";
        if (r12.isTestMode(r13) == false) goto L25;
        String r16 = A01(267, 9, 99);
        String r17 = A01(1, 1, 52);
        String[] r18 = A0D;
        String idfaFlag3 = r18[7];
        String r19 = r18[0];
        if (idfaFlag3.length() != r19.length()) goto L17;
        A0D[5] = "fhkQkDUQCs0vTSuMh05aUEfBswduYuq5";
        A03(r3, r16, r17);
    L25:
        if (this.A09.A87() == null) goto L27;
        String r20 = this.A09.A87();
        A03(r3, A01(98, 10, 51), r20);
    L27:
        int r21 = this.A00;
        if (r21 == 0) goto L30;
        String idfaFlag4 = A01(190, 17, 113);
        A03(r3, idfaFlag4, String.valueOf(r21));
    L30:
        boolean r22 = this.A08;
        if (r22 == false) goto L33;
        String idfaFlag5 = A01(138, 22, 92);
        A03(r3, idfaFlag5, String.valueOf(r22));
    L33:
        String r23 = String.valueOf(C3448Lp.A02(this.A01));
        A03(r3, A01(160, 13, 80), r23);
        String r24 = C3438Lf.A05(System.currentTimeMillis());
        A03(r3, A01(233, 12, 126), r24);
        if (this.A0B.A06() == true) goto L36;
    L38:
        String r25 = this.A0B.A05();
        if (TextUtils.isEmpty(r25) == true) goto L41;
        A03(r3, A01(62, 14, 71), r25);
    L41:
        String r26 = this.A07;
        if (r26 == null) goto L44;
        A03(r3, A01(245, 11, 114), r26);
    L44:
        String r27 = UUID.randomUUID().toString();
        A03(r3, A01(76, 17, 73), r27);
        String r28 = C3438Lf.A06(A00());
        A03(r3, A01(20, 36, 122), r28);
        String r29 = this.A05;
        if (r29 == null) goto L47;
        A03(r3, A01(108, 11, 111), r29);
    L47:
        String r30 = this.A04;
        if (r30 != null) goto L50;
    L54:
        return r3;
    L50:
        if (A0D[5].length() != 32) goto L17;
        String[] r31 = A0D;
        r31[1] = "oug9irQjulGDcN1zjjec1oFwPujMP8yb";
        r31[3] = "P1fPvVUp9X55Q5Xl2H8DBdFxzWSw3WjN";
        A03(r3, A01(2, 18, 13), r30);
        goto L54
    L36:
        if (this.A0B.A04() == null) goto L38;
        String r32 = this.A0B.A04();
        A03(r3, A01(56, 6, 113), r32);
    L17:
        throw new RuntimeException();
    L52:
        r5 = A01(1, 1, 52);
        goto L5
    }
}
