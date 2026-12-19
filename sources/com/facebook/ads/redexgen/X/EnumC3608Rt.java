package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3608Rt extends Enum<EnumC3608Rt> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC3608Rt[] A03 = null;
    public static final EnumC3608Rt A04 = null;
    public static final EnumC3608Rt A05 = null;
    public String A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 102);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{21, 23, 31, -34, 3, 11, -10, 1, -2, -7, -75, 8, -6, 7, 11, -6, 7, -75, 7, -6, 8, 5, 4, 3, 8, -6, -49, -75, -70, 8, -6, -13, -16, -13, -12, -4, -13, 29, 31, 39, 80, 73, 70, 73, 74, 82, 73};
    }

    static {
        A02 = new String[]{"kIaQKGqX2ZTqEjvfJkZOl1WwOBoH9uFY", "x", "Fa9eXDyIy4elyWfec912IKE0nqoR5HQV", "", "DfNaQJeOEpNPwVx", "9", "0vF5Kqqkw0y14nBhXHX4F0aBgr7OScbz", ""};
        A02();
        EnumC3608Rt r4 = new EnumC3608Rt(A01(0, 3, 110), 0, A01(37, 3, 86));
        A04 = r4;
        EnumC3608Rt r1 = new EnumC3608Rt(A01(30, 7, 63), 1, A01(40, 7, 117));
        A05 = r1;
        A03 = new EnumC3608Rt[]{r4, r1};
    }

    public EnumC3608Rt(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static EnumC3608Rt A00(String r6) {
        EnumC3608Rt[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        EnumC3608Rt r1 = r4[r2];
        if (r1.A00.equals(r6) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L9:
        throw new IllegalArgumentException(String.format(Locale.US, A01(3, 27, 47), new Object[]{r6}));
    }

    public static EnumC3608Rt valueOf(String r1) {
        return (EnumC3608Rt) Enum.valueOf(EnumC3608Rt.class, r1);
    }

    public static EnumC3608Rt[] values() {
        EnumC3608Rt[] r3 = (EnumC3608Rt[]) A03.clone();
        String[] r2 = A02;
        String r1 = r2[7];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L5;
        String[] r4 = A02;
        r4[7] = "";
        r4[3] = "";
        return r3;
    L5:
        throw new RuntimeException();
    }
}
