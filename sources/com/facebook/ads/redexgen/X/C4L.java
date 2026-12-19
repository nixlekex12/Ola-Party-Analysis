package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4L {
    public static byte[] A06;
    public static String[] A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AnonymousClass56 A04;
    public AnonymousClass56 A05;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 94);
        if (A07[0].length() == 11) goto L9;
        A07[4] = "AHVWCXL94tyjuu8jVJzYXjJpXDntUCwP";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A06 = new byte[]{-52, -64, 6, 18, 15, 13, -8, -35, -103, -115, -45, -33, -36, -38, -58, -86, -18, -30, 48, 39, 57, 10, 49, 46, 38, 39, 52, -1, -77, -89, -5, -10, -33, -60, -70, -82, 2, -3, -25, -53, -52, -15, -22, -9, -16, -18, -46, -9, -17, -8, 4, -8, -11, -19, -47, -8, -11, -19, -18, -5, -58};
    }

    static {
        A07 = new String[]{"xh4Y4QcmM1wa5ldyXwFix7", "nmU7", "oStcn17TrhEMCT80qINsWqFBzeEgJkSk", "ejnuP30nVsgr2lyZF", "TwVj4lrjiRaSjHpnKGXYnUPcFE6raeBX", "wQpR2en2jkfHgW4", "pxsGGNitIZPjAkQbFzIWarOMOhpj3cU0", "7"};
        A01();
    }

    public C4L(AnonymousClass56 r1, AnonymousClass56 r2) {
        this.A05 = r1;
        this.A04 = r2;
    }

    public C4L(AnonymousClass56 r1, AnonymousClass56 r2, int r3, int r4, int r5, int r6) {
        this(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
        this.A03 = r6;
    }

    public final String toString() {
        return A00(40, 21, 43) + this.A05 + A00(16, 12, 100) + this.A04 + A00(0, 8, 66) + this.A00 + A00(8, 8, 15) + this.A01 + A00(28, 6, 41) + this.A02 + A00(34, 6, 48) + this.A03 + '}';
    }
}
