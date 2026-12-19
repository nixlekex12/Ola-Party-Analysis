package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import java.io.Serializable;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1P implements Serializable {
    public static byte[] A09 = null;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final long serialVersionUID = 8946536326456653736L;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 92);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A09 = new byte[]{37, 52, 53, 52, 49, 52, 64, 84, 67, 21, 67, 17, 66, 65, 4, 30, 23, 30, 19, 30, 68, 82, 23, 71, 23, 70, 23, 72, 58, 127, 127, 45, 41, 33, 41, 127, 127, 59, 57, 57, Utf8.REPLACEMENT_BYTE, 52, 46, 5, 57, 53, 54, 53, 40, 110, 107, 83, 111, 99, 96, 99, 126, 57, 52, Utf8.REPLACEMENT_BYTE, 34, 4, 56, 52, 55, 52, 41, 13, 26, 15, 49, 13, 1, 2, 1, 28, 105, 126, 107, 85, 105, 101, 102, 101, 120, 85, 101, 124, 111, 120, 85, 103, 111, 110, 99, 107, 1, 22, 3, 61, 22, 7, 26, 22, 61, 1, 13, 14, 13, 16, 31, 8, 29, 35, 8, 25, 4, 8, 35, 31, 19, 16, 19, 14, 35, 19, 10, 25, 14, 35, 17, 25, 24, 21, 29, 43, 45, 58, 44, 49, 44, 52, 61, 7, 59, 55, 52, 55, 42, 83, 78, 83, 75, 66, 120, 68, 72, 75, 72, 85};
    }

    static {
        A03();
        A0A = Color.parseColor(A02(14, 7, 123));
        A0B = Color.parseColor(A02(7, 7, 43));
        A0C = Color.parseColor(A02(21, 7, 45));
        String r3 = A02(28, 9, 69);
        A0D = Color.parseColor(r3);
        A0E = Color.parseColor(A02(0, 7, 90));
        A0F = Color.parseColor(r3);
    }

    public C1P(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = r3;
        this.A03 = r4;
        this.A04 = r5;
        this.A05 = r6;
        this.A06 = r7;
        this.A07 = r8;
        this.A08 = r9;
    }

    public static int A00(JSONObject r1, String r2, int r3) {
        if (r1 != null) goto L4;
        return r3;
    L4:
        if (r1.has(r2) == true) goto L6;
        return r3;
    L6:
        return Color.parseColor(r1.optString(r2));
    }

    public static C1P A01(JSONObject r14) {
        int r3 = A0A;
        int r6 = A00(r14, A02(37, 12, 6), r3);
        int r4 = A0B;
        int r7 = A00(r14, A02(57, 10, 7), r4);
        int r8 = A00(r14, A02(135, 14, 4), -16777216);
        int r5 = A0C;
        int r9 = A00(r14, A02(49, 8, 80), r5);
        int r10 = A0D;
        int r11 = A00(r14, A02(67, 9, 50), r10);
        int r12 = A00(r14, A02(76, 20, 86), -1);
        int r13 = A00(r14, A02(96, 14, 62), -1);
        int r15 = A0F;
        return new C1P(r6, r7, r8, r9, r11, r12, r13, A00(r14, A02(110, 25, 32), r15), A00(r14, A02(149, 11, 123), -16777216));
    }

    public final int A04(boolean r2) {
        if (r2 == false) goto L6;
        return -1;
    L6:
        return this.A00;
    }

    public final int A05(boolean r2) {
        if (r2 == false) goto L6;
        return -1;
    L6:
        return this.A01;
    }

    public final int A06(boolean r2) {
        if (r2 == false) goto L6;
        return -1;
    L6:
        return this.A02;
    }

    public final int A07(boolean r2) {
        if (r2 == false) goto L6;
        return A0E;
    L6:
        return this.A03;
    }

    public final int A08(boolean r2) {
        if (r2 == false) goto L6;
        return this.A05;
    L6:
        return this.A04;
    }

    public final int A09(boolean r2) {
        if (r2 == false) goto L6;
        return this.A07;
    L6:
        return this.A06;
    }

    public final int A0A(boolean r2) {
        if (r2 == false) goto L6;
        return -1;
    L6:
        return this.A08;
    }
}
