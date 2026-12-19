package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3377Ir extends Enum<EnumC3377Ir> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC3377Ir[] A02 = null;
    public static final EnumC3377Ir A03 = null;
    public static final EnumC3377Ir A04 = null;
    public static final EnumC3377Ir A05 = null;
    public static final EnumC3377Ir A06 = null;
    public static final EnumC3377Ir A07 = null;
    public static final EnumC3377Ir A08 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 86);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{0, -5, 3, 6, -1, -2, -43, -40, -48, -48, -50, -51, -55, -52, -60, -60, -58, -53, -60, -70, -67, -75, -75, -73, -68, -75, -51, -70, -77, -63, -63, -51, -63, -62, -64, -73, -79, -62, -92, -91, -86, -75, -94, -91, -99, -99, -101, -102, -73, -84, -75, -85, -80, -75, -82};
        if (A01[2].length() == 4) goto L7;
        String[] r2 = A01;
        r2[1] = "Y6chWCHiEHN0DdaKB8VVwvMQijKJ1yIC";
        r2[6] = "jbJMvCo49VWYI4oJAoDoWItgvmTGViMF";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"CoeI5qxpy1nzBU2HqPuBP2EjNKXl", "2QVULSr2cnp6GdJqlDXRW8b5XXXh3hMX", "813w1lpmsq", "162t", "yQveOSeoJgK3GG", "9w5E8CzY6m1n4hygXrseg7VRB7EsZT51", "L2DlJsKGhh650sdNsXzHdsi3nonkomMk", "9e896LaDKrRwUGEGxpikTCFLA2EDc0Ve"};
        A01();
        EnumC3377Ir r11 = new EnumC3377Ir(A00(38, 10, 0), 0);
        A07 = r11;
        EnumC3377Ir r9 = new EnumC3377Ir(A00(48, 7, 17), 1);
        A08 = r9;
        EnumC3377Ir r7 = new EnumC3377Ir(A00(12, 7, 39), 2);
        A05 = r7;
        EnumC3377Ir r5 = new EnumC3377Ir(A00(19, 19, 24), 3);
        A06 = r5;
        EnumC3377Ir r3 = new EnumC3377Ir(A00(6, 6, 51), 4);
        A04 = r3;
        EnumC3377Ir r1 = new EnumC3377Ir(A00(0, 6, 100), 5);
        A03 = r1;
        A02 = new EnumC3377Ir[]{r11, r9, r7, r5, r3, r1};
    }

    public EnumC3377Ir(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3377Ir valueOf(String r1) {
        return (EnumC3377Ir) Enum.valueOf(EnumC3377Ir.class, r1);
    }

    public static EnumC3377Ir[] values() {
        return (EnumC3377Ir[]) A02.clone();
    }
}
