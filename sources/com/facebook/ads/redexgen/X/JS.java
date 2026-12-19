package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum JS extends Enum<JS> {
    public static byte[] A04;
    public static final /* synthetic */ JS[] A05 = null;
    public static final JS A06 = null;
    public static final JS A07 = null;

    @Deprecated
    public static final JS A08 = null;

    @Deprecated
    public static final JS A09 = null;
    public static final JS A0A = null;
    public static final JS A0B = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 57);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{-110, -113, -109, -111, -110, -98, -87, 123, 122, 122, -63, -66, -62, -64, -63, -51, -40, -86, -85, -87, -65, -68, -64, -66, -65, -53, -42, -86, -89, -89, -47, -50, -46, -48, -47, -35, -24, -67, -71, -71, -121, -124, -120, -122, -121, -109, -98, 116, 111, -72, -85, -87, -70, -59, -86, -65, -76, -89, -77, -81, -87};
    }

    static {
        A02();
        JS r3 = new JS(A01(0, 10, 17), 0, -1, 100, 1, 0);
        A06 = r3;
        JS r10 = new JS(A01(10, 10, 64), 1, -1, 120, 2, 1);
        A07 = r10;
        JS r14 = new JS(A01(20, 10, 62), 2, -1, 300, 3, 2);
        A08 = r14;
        JS r18 = new JS(A01(30, 10, 80), 3, -1, 400, 4, 3);
        A09 = r18;
        JS r19 = new JS(A01(40, 9, 6), 4, -1, 50, 5, 4);
        A0A = r19;
        JS r20 = new JS(A01(49, 12, 45), 5, -1, -1, 6, 5);
        A0B = r20;
        A05 = new JS[]{r3, r10, r14, r18, r19, r20};
    }

    public JS(String r1, int r2, int r3, int r4, int r5, int r6) {
        super(r1, r2);
        this.A03 = r3;
        this.A01 = r4;
        this.A02 = r5;
        this.A00 = r6;
    }

    public static JS A00(int r5) {
        JS[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        JS r1 = r4[r2];
        if (r1.A00 == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04() {
        return this.A02;
    }

    public final int A05() {
        return this.A03;
    }

    public static JS valueOf(String r1) {
        return (JS) Enum.valueOf(JS.class, r1);
    }

    public static JS[] values() {
        return (JS[]) A05.clone();
    }
}
