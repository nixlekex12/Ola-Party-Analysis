package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DC {
    public static byte[] A05;
    public int A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final String A04;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{12, 24, 26, 17, 26, 13, 30, 11, 26, 49, 26, 8, 54, 27, 87, 86, 95, 18, 10, 12, 11, 95, 29, 26, 95, 28, 30, 19, 19, 26, 27, 95, 29, 26, 25, 16, 13, 26, 95, 13, 26, 11, 13, 22, 26, 9, 22, 17, 24, 95, 22, 27, 12, 81};
    }

    public DC(int r2, int r3) {
        this(Integer.MIN_VALUE, r2, r3);
    }

    public DC(int r6, int r7, int r8) {
        if (r6 == Integer.MIN_VALUE) goto L7;
        String r0 = r6 + A00(0, 1, 31);
    L5:
        this.A04 = r0;
        this.A02 = r7;
        this.A03 = r8;
        this.A00 = Integer.MIN_VALUE;
        return;
    L7:
        r0 = A00(0, 0, 77);
        goto L5
    }

    private void A01() {
        if (this.A00 == Integer.MIN_VALUE) goto L6;
        return;
    L6:
        throw new IllegalStateException(A00(1, 53, 67));
    }

    public final int A03() {
        A01();
        return this.A00;
    }

    public final String A04() {
        A01();
        return this.A01;
    }

    public final void A05() {
        int r1 = this.A00;
        if (r1 != Integer.MIN_VALUE) goto L7;
        int r2 = this.A02;
    L5:
        this.A00 = r2;
        this.A01 = this.A04 + this.A00;
        return;
    L7:
        r2 = r1 + this.A03;
        goto L5
    }
}
