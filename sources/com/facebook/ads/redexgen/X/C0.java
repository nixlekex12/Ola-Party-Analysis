package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0 {
    public static byte[] A02;
    public static String[] A03;
    public final C2 A00;
    public final C2 A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A03;
        if (r2[3].charAt(12) != r2[6].charAt(12)) goto L6;
        A03[1] = "eICKKIbMZhBsAVWt1kLewwmF6yp8rXBH";
        if (r7 >= r8) goto L14;
        byte r9 = (byte) ((r3[r7] - r6) - 117);
        if (A03[5].charAt(24) != '4') goto L6;
        String[] r10 = A03;
        r10[3] = "G7JsKoOQIIowgLRlO4ILFQyuaNQJNquj";
        r10[6] = "vJABouZitnLUgZWdQ8VJmHv3StFvgqBT";
        r3[r7] = r9;
        r7 = r7 + 1;
        goto L3
    L14:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{-65, -77, -22, -10};
    }

    static {
        A03 = new String[]{"Gbswf2Oe9t45f6fRXzJLdAUlgQT", "ILNBZUp42FM6TmLhILZx0TrWlxeoP8dK", "KU", "J93uRO2wcICtg9xFmL1Wq8rEF85pJV62", "WBJuDd9qSYCq15FLuSiwKDay7Pd8LUVo", "UmX4zZlFAFbztGwQ3UKbr8sh4otzaxWO", "w0DdKfGqK3izgJmDnX6HRUGA0zrElZm3", "IS4KApUzDZfogKvNlWTv5mOgPbEmupwQ"};
        A01();
    }

    public C0(C2 r1) {
        this(r1, r1);
    }

    public C0(C2 r2, C2 r3) {
        this.A00 = (C2) AbstractC3336Ha.A01(r2);
        this.A01 = (C2) AbstractC3336Ha.A01(r3);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        C0 r6 = (C0) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.A01.equals(r6.A01) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder().append(A00(2, 1, 26)).append(this.A00);
        if (this.A00.equals(this.A01) == false) goto L7;
        String r0 = A00(0, 0, 116);
    L6:
        return r4.append(r0).append(A00(3, 1, 36)).toString();
    L7:
        r0 = A00(0, 2, 30) + this.A01;
        goto L6
    }
}
