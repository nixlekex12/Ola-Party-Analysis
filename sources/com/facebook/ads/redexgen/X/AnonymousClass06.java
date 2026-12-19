package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.06, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass06 {
    public static byte[] A0B;
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public String A04;
    public boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 111);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0B = new byte[]{4, -3, -6, -3, -2, 6, -3};
    }

    public AnonymousClass06(AnonymousClass06 r4) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4.A09;
        this.A08 = r4.A08;
        this.A06 = r4.A06;
        this.A07 = r4.A07;
        this.A02 = r4.A02;
        this.A03 = r4.A03;
        this.A0A = r4.A0A;
    }

    public AnonymousClass06(String r4) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4;
        String r1 = A00(0, 7, 32);
        this.A08 = r1;
        this.A06 = r1;
        this.A07 = r1;
        this.A02 = null;
        this.A03 = r1;
        this.A0A = false;
    }

    public AnonymousClass06(String r4, String r5, String r6, String r7, String r8, boolean r9) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4;
        this.A08 = r5;
        this.A06 = r6;
        this.A07 = r7;
        this.A02 = null;
        this.A03 = r8;
        this.A0A = r9;
    }
}
