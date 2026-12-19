package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.20, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AnonymousClass20 extends Enum<AnonymousClass20> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ AnonymousClass20[] A02 = null;
    public static final AnonymousClass20 A03 = null;
    public static final AnonymousClass20 A04 = null;
    public static final AnonymousClass20 A05 = null;
    public static final AnonymousClass20 A06 = null;
    public static final AnonymousClass20 A07 = null;
    public static final AnonymousClass20 A08 = null;
    public static final AnonymousClass20 A09 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 13);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-91, -76, -89, -93, -74, -89, -90, -57, -56, -42, -41, -43, -46, -36, -56, -57, 117, -126, -126, 127, -126, -111, -108, -122, -119, -118, -119, -50, -47, -61, -58, -53, -48, -55, 110, 99, 106, 114, 100, 105, 98, -40, -51, -44, -36, -45};
        if (A01[1].charAt(25) == 'M') goto L7;
        A01[1] = "ORHYqq2J4PQNu3tNdzrtPOmYFobQNh7q";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"qS0jzzy053U49Su1PxhqxbWBiRBDhrlz", "Xt2DRLlKFdB95NsINvyqeyDnMxOOuDLx", "yf08nX9dIZfcKypKRld4zDkH94BCZAU7", "tfbakkmOh5dxCJghzZjKfCWWzPpI", "7IyHNSQ2TJBMgpMVEgH3C5YFRcP1ce7U", "xEQSxTjWMbA9c974QplA5JGviijwmXcM", "x69Rlf5MxzDhXyXzxEdLcnVcx3iMgH2Y", "aVnA9Ux0owpYjW5hlcDkLBIQBKS6Kuco"};
        A01();
        AnonymousClass20 r13 = new AnonymousClass20(A00(0, 7, 85), 0);
        A03 = r13;
        AnonymousClass20 r11 = new AnonymousClass20(A00(27, 7, 117), 1);
        A07 = r11;
        AnonymousClass20 r9 = new AnonymousClass20(A00(21, 6, 56), 2);
        A06 = r9;
        AnonymousClass20 r7 = new AnonymousClass20(A00(34, 7, 14), 3);
        A08 = r7;
        AnonymousClass20 r5 = new AnonymousClass20(A00(41, 5, 120), 4);
        A09 = r5;
        AnonymousClass20 r3 = new AnonymousClass20(A00(7, 9, 118), 5);
        A04 = r3;
        AnonymousClass20 r1 = new AnonymousClass20(A00(16, 5, 35), 6);
        A05 = r1;
        A02 = new AnonymousClass20[]{r13, r11, r9, r7, r5, r3, r1};
    }

    public AnonymousClass20(String r1, int r2) {
        super(r1, r2);
    }

    public static AnonymousClass20 valueOf(String r1) {
        return (AnonymousClass20) Enum.valueOf(AnonymousClass20.class, r1);
    }

    public static AnonymousClass20[] values() {
        return (AnonymousClass20[]) A02.clone();
    }
}
