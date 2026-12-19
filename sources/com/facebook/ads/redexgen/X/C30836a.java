package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30836a {
    public static byte[] A08;
    public static String[] A09;
    public C6i A00;
    public String A01;
    public boolean A02;
    public final int A03;
    public final int A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 34);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        String[] r2 = A09;
        String r1 = r2[1];
        String r3 = r2[2];
        if (r1.charAt(7) == r3.charAt(7)) goto L7;
        String[] r4 = A09;
        r4[0] = "MYUg0L4zDuLwpF69sKnSAkLFZGAyisTY";
        r4[3] = "z6mwSfGh97";
        A08 = new byte[]{11, 8, 6, 3};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A09 = new String[]{"XfFEJYzZGPN2q5HAGj6MgKNVfzLwmSZX", "IEOpES1QDH9OfLZ6kJp7GuGkL18XBoIG", "WALKiAt1LYWQmYrQVF547JQW7ZyvBxoS", "camCesiVcQ", "gegEJgEL8kfxybdRvZS3nVx2Pjrjbaxz", "VPdzUQ79XvyfUeAOXKMfgbC8CxalnODj", "j10tNg164Uuijv40qzFG2IFbsKPXtge5", "FPgW5aqA35oZNLthCad5U5lgXJ4OAu7U"};
        A01();
    }

    public C30836a(String r4, int r5, int r6, String r7, String r8) {
        this.A01 = A00(0, 4, 69);
        this.A07 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A06 = r7;
        this.A05 = r8;
        this.A02 = false;
    }
}
