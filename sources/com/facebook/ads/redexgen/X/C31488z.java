package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31488z {
    public static byte[] A02;
    public static String[] A03;
    public final int A00;
    public final int A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 35);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-85, -48, -40, -61, -50, -53, -58, -126, -53, -48, -58, -57, -38, -90, -57, -50, -42, -61, -126, -118, -121, -58, -114, -126, -53, -48, -58, -57, -38, -126, -97, -126, -121, -58, -117, -88, -85, -82, -89, 98, 106, 103, -90, 107, 98, 126, 98, 111, 115, -93, -90, -87, -94, 93, 122, 93, 98, -95, 93, 99, 99, 93, -90, -85, -95, -94, -75, 93, 122, 93, 98, -95, -51, -48, -45, -52, -121, -92, -92, -121, -108, -104, -121, -115, -115, -121, -48, -43, -53, -52, -33, -121, -92, -121, -116, -53};
    }

    static {
        A03 = new String[]{"x3S2W4LbSFe5E5feiuJV3xvLrDJW5MIT", "c6l", "kksKjEgnZRd2qIBKnSBjD5FFw", "r4XHqvELKUQNiUGngs8vqNM0Mk3b9MGe", "kvUI2sJVOm05aD2rNLnp8ceY2vExoctW", "R5zC7nE0u0bj6wUda1FjOq7V7", "PNiW5N8GwPzy1zueKCYWrY6DC52FHCY", "sp7WuMlrQg67lkIbNPhafgU9zVWwTylU"};
        A01();
    }

    public C31488z() {
        this(-1, -1);
    }

    public C31488z(int r6, int r7) {
        if (r6 < (-1)) goto L15;
        if (r6 < 0) goto L6;
        if (r7 >= 0) goto L6;
        throw new IllegalArgumentException(String.format(Locale.US, A00(49, 23, 26), new Object[]{Integer.valueOf(r6), Integer.valueOf(r7)}));
    L6:
        if (r6 != (-1)) goto L8;
        if (r7 == (-1)) goto L8;
        throw new IllegalArgumentException(String.format(Locale.US, A00(72, 24, 68), new Object[]{Integer.valueOf(r7)}));
    L8:
        this.A00 = r6;
        this.A01 = r7;
        return;
    L15:
        throw new IllegalArgumentException(String.format(Locale.US, A00(35, 14, 31), new Object[]{Integer.valueOf(r6)}));
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04(C31488z r3) {
        int r1 = this.A00;
        int r0 = r3.A00;
        if (r1 == r0) goto L7;
        return r1 - r0;
    L7:
        return this.A01 - r3.A01;
    }

    public final C31488z A05(int r6) {
        int r2 = this.A01;
        if ((r6 + r2) < 0) goto L7;
        return new C31488z(this.A00, r2 + r6);
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, A00(0, 35, 63), new Object[]{Integer.valueOf(r6), Integer.valueOf(this.A01)}));
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C31488z) == true) goto L5;
        return false;
    L5:
        C31488z r8 = (C31488z) r7;
        int r4 = r8.A00;
        int r3 = this.A00;
        if (A03[4].charAt(2) != 'U') goto L8;
        String[] r2 = A03;
        r2[2] = "8FF357LC7LaQaiaU3dBgrFv1B";
        r2[5] = "tq4t252ij5wfM6c4Cr38q8OJQ";
        if (r4 == r3) goto L12;
        return false;
    L12:
        if (r8.A01 != this.A01) goto L16;
        return true;
    L16:
        return false;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (this.A00 * 2) + (this.A01 * 3);
    }
}
