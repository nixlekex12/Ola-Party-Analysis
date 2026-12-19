package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract enum EnumC3596Rh extends Enum<EnumC3596Rh> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC3596Rh[] A02 = null;
    public static final EnumC3596Rh A03 = null;
    public static final EnumC3596Rh A04 = null;
    public static final EnumC3596Rh A05 = null;
    public static final EnumC3596Rh A06 = null;
    public static final EnumC3596Rh A07 = null;
    public static final EnumC3596Rh A08 = null;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-82, -33, -33, -50, -26, 110, -101, -101, -104, -111, -115, -102, -103, -60, -54, -73, -63, -70, 127, -92, -86, 101, 120, -128, 123, 121, -118, 123, -100, -102, -111, -106, -113, -99, -74, -77, -74, -73, -65, -74, 104, -68, -63, -72, -83, 104, -73, -82, 104, -78, -69, -73, -74, 104, -73, -86, -78, -83, -85, -68, 104, -77, -83, -63};
    }

    public abstract boolean A04(JSONArray r1, int r2);

    public abstract boolean A05(JSONArray r1, JSONArray r2, int r3);

    public abstract boolean A06(JSONObject r1, String r2);

    public abstract boolean A07(JSONObject r1, JSONObject r2, String r3);

    static {
        A01 = new String[]{"nA8fLeyOwVmNwvq6aIqKxCaagHA5eYr", "8Z3ODqLNUnEAqB2P3Amw9Ur1PSsugik5", "YRmdf", "zIg3Ob9eurpeZ06C2uEHUxbrUPW1iO5", "DwODnBhAs5I9lGAPLwBjllp42Gjp41Mv", "6IL6kP5nz", "IHg6IZuYXxuMxytmBHiV", "YXmTZGEBqQ8NuPQvZDB03"};
        A03();
        final String r0 = A02(0, 5, LocationRequest.PRIORITY_NO_POWER);
        final int r12 = 0;
        EnumC3596Rh r11 = new J6(r0, r12);
        A03 = r11;
        final String r1 = A02(5, 7, 40);
        final int r10 = 1;
        EnumC3596Rh r9 = new C3373In(r1, r10);
        A04 = r9;
        final String r2 = A02(12, 6, 81);
        final int r8 = 2;
        EnumC3596Rh r7 = new ID(r2, r8);
        A05 = r7;
        final String r3 = A02(18, 3, 50);
        final int r6 = 3;
        EnumC3596Rh r5 = new I5(r3, r6);
        A06 = r5;
        final String r4 = A02(21, 6, 18);
        final int r13 = 4;
        EnumC3596Rh r14 = new I4(r4, r13);
        A07 = r14;
        final String r15 = A02(27, 6, 36);
        final int r16 = 5;
        EnumC3596Rh r17 = new C3359Hx(r15, r16);
        A08 = r17;
        A02 = new EnumC3596Rh[]{r11, r9, r7, r5, r14, r17};
    }

    public EnumC3596Rh(String r1, int r2) {
        super(r1, r2);
    }

    public /* synthetic */ EnumC3596Rh(String r1, int r2, C3595Rg r3) {
        this(r1, r2);
    }

    public static EnumC3596Rh A00(JSONArray r7, int r8) {
        EnumC3596Rh[] r6 = values();
        int r5 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L13;
        EnumC3596Rh type = r6[r4];
        if (A01[1].charAt(14) != '2') goto L7;
        A01[4] = "PUsgFaltT51mxPXWqnHKjq6lqfkoVDea";
        if (type.A04(r7, r8) == true) goto L10;
        r4 = r4 + 1;
        goto L3
    L10:
        return type;
    L7:
        throw new RuntimeException();
    L13:
        throw new AssertionError(A02(33, 31, 68));
    }

    public static EnumC3596Rh A01(JSONObject r8, String r9) {
        EnumC3596Rh[] r7 = values();
        int r6 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L13;
        EnumC3596Rh r4 = r7[r5];
        boolean r3 = r4.A06(r8, r9);
        if (A01[5].length() != 9) goto L7;
        A01[6] = "GmRRmI3tzaTgoS0GQtjO0";
        if (r3 == true) goto L10;
        r5 = r5 + 1;
        goto L3
    L10:
        return r4;
    L7:
        throw new RuntimeException();
    L13:
        throw new AssertionError(A02(33, 31, 68));
    }

    public static EnumC3596Rh valueOf(String r1) {
        return (EnumC3596Rh) Enum.valueOf(EnumC3596Rh.class, r1);
    }

    public static EnumC3596Rh[] values() {
        return (EnumC3596Rh[]) A02.clone();
    }
}
