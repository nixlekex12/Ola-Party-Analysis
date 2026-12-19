package com.facebook.ads.redexgen.X;

import android.database.sqlite.SQLiteDatabase;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC31177s {
    public static byte[] A01;
    public static String[] A02;
    public final C31147o A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 59);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A01 = new byte[]{121, -127, 123, -104, 123, -102, -86, -48, -36, -39, -41, -86, -44, 11, -4, -7, 6, -7, -44, -108, -118, 126, -126, -111, -124, -128, -109, -124, 95, -109, -128, -127, -117, -124, 95, -95, -81, -84, -83, 125, -79, -98, -97, -87, -94, 125, -90, -93, 125, -94, -75, -90, -80, -79, -80, 125, -8, -22, -15, -22, -24, -7, -59};
    }

    public abstract String A06();

    public abstract C31137m[] A0A();

    static {
        A02 = new String[]{"HVKZvR5UTjStDLOL9o4rPessbKuh0O7V", "lcBs6IulTDBXs0xMNwr7074HBb5CT680", "pp9", "08Pk9qbigTz1ItVQ0hAeiWjKqsV0Kke0", "IZPR1WSW", "qkmVdqnPN26Te8aFuQlNVKOt05q5LyYY", "adXBxD3OrJvPB32QQ8w", "pvdflY6bA4nr3ZgRZtp7kAtC3Qj6GBkc"};
        A04();
    }

    public AbstractC31177s(C31147o r1) {
        this.A00 = r1;
    }

    private String A00() {
        C31137m[] r5 = A0A();
        if (r5.length < 1) goto L5;
        String result = A01(0, 0, 31);
        int r6 = 0;
    L12:
        if (r6 >= (r5.length - 1)) goto L15;
        result = result + r5[r6].A02() + A01(20, 2, 35);
        r6 = r6 + 1;
        goto L12
    L15:
        return result + r5[r5.length - 1].A02();
    L5:
        if (A02[4].length() != 8) goto L7;
        String[] r2 = A02;
        r2[0] = "NTtbWHu0RetWI6yxki67w6X3knWPKgwD";
        r2[1] = "wg0AU135P1OwlpIQrYrtBV6UQnwqkPhP";
        return null;
    L7:
        throw new RuntimeException();
    }

    public static String A02(String r5, C31137m[] r6) {
        StringBuilder r3 = new StringBuilder(A01(56, 7, 106));
        int r4 = 0;
    L4:
        if (r4 >= (r6.length - 1)) goto L10;
        r3.append(r6[r4].A01);
        int i = A02[2].length();
        if (i != 3) goto L8;
        A02[4] = "CXWyM2Ol";
        r3.append(A01(20, 2, 35));
        r4 = r4 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        r3.append(r6[r6.length - 1].A01);
        r3.append(A01(6, 6, 79));
        r3.append(r5);
        return r3.toString();
    }

    public static String A03(String r2, C31137m[] r3, C31137m r4) {
        return A02(r2, r3) + A01(12, 7, 121) + r4.A01 + A01(2, 4, 32);
    }

    public final SQLiteDatabase A05() {
        return this.A00.A0E();
    }

    public final void A07(SQLiteDatabase r5) {
        r5.execSQL(A01(22, 13, 4) + A06() + A01(0, 2, 30) + A00() + A01(19, 1, 48));
    }

    public final void A08(SQLiteDatabase r5) {
        r5.execSQL(A01(35, 21, 34) + A06());
    }

    public final boolean A09() {
        if (A05().delete(A06(), null, null) <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
