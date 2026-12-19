package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1U implements Serializable {
    public static byte[] A05 = null;
    public static String[] A06 = null;
    public static final long serialVersionUID = 238472947123L;
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1U A00(JSONObject r9) {
        if (r9 != null) goto L5;
        return null;
    L5:
        String r5 = r9.optString(A04(0, 6, 35));
        String r6 = r9.optString(A04(36, 8, 108));
        String r7 = r9.optString(A04(24, 12, 29));
        int r8 = r9.optInt(A04(44, 14, 36), -1);
        boolean r10 = r9.optBoolean(A04(6, 18, 62), false);
        if (TextUtils.isEmpty(r5) == false) goto L8;
    L12:
        return null;
    L8:
        if (TextUtils.isEmpty(r6) == true) goto L12;
        if (TextUtils.isEmpty(r7) == true) goto L12;
        if (r8 == (-1)) goto L12;
        return new C1U(r5, r6, r7, r8, r10);
    }

    public static String A04(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = (r3[r7] ^ r6) ^ 96;
        String[] r2 = A06;
        String r1 = r2[0];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L9;
        String[] r9 = A06;
        r9[0] = "o";
        r9[1] = "Fs5WcDJhxaD3DdRX";
        r3[r7] = (byte) r8;
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A05() {
        A05 = new byte[]{34, 51, 51, 28, 42, 39, 56, Utf8.REPLACEMENT_BYTE, 50, 50, 60, Utf8.REPLACEMENT_BYTE, 61, 53, 1, 55, 48, 45, 42, Utf8.REPLACEMENT_BYTE, 57, 44, Utf8.REPLACEMENT_BYTE, 51, 13, 28, 30, 22, 28, 26, 24, 34, 19, 28, 16, 24, 126, 105, 106, 105, 126, 126, 105, 126, 54, 33, 52, 43, 54, 48, 45, 42, 35, 27, 41, 43, 32, 33};
    }

    static {
        A06 = new String[]{"d", "N8LJkoTRbuRbC1tJ", "jfJOiGRwPDVL1NrTNwB42KXE8H2UBngU", "vBF5X8psVmC8vN2i9Fb6pwYPcFw8P16Y", "MnzIPqWVO6BB6yg7oNwcPff6zueAQoos", "vMZUyoTb2kOawbdq3lii4zyBkGUB4gvd", "5yRYj6PaRtwfaNlpyi5ySSeMn9NdrDw4", "Ti3I"};
        A05();
    }

    public C1U(String r1, String r2, String r3, int r4, boolean r5) {
        this.A01 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A00 = r4;
        this.A04 = r5;
    }

    private final String A01() {
        return this.A01;
    }

    private final String A02() {
        return this.A02;
    }

    private final String A03() {
        return this.A03;
    }

    public static void A06(C1U r7, C3780Yn r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.A09() == false) goto L8;
        new VL(r8).A04(true, r7.A01(), r7.A03(), r7.A02(), System.currentTimeMillis(), r7.A08());
        return;
    }

    public static void A07(C1U r7, C3780Yn r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.A0A() == false) goto L8;
        new VL(r8).A04(false, r7.A01(), r7.A03(), r7.A02(), System.currentTimeMillis(), r7.A08());
        return;
    }

    private final boolean A08() {
        return this.A04;
    }

    private final boolean A09() {
        if ((this.A00 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0A() {
        if ((this.A00 & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
