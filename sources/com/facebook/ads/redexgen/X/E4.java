package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class E4 implements XV {
    public static byte[] A05;
    public static String[] A06;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static E4 A01(long r13, long r15, By r17, C3361Hz r18) {
        int r5 = r17.A04;
        int r4 = r17.A03;
        int r3 = r18.A08();
        if ((r3 & 1) != 1) goto L6;
        int r0 = r18.A0H();
        if (r0 == 0) goto L23;
        long r8 = IF.A0F(r0, ((long) r5) * 1000000, r4);
        if ((r3 & 6) != 6) goto L11;
        long r10 = r18.A0H();
        long[] r12 = new long[100];
        int r6 = 0;
    L13:
        if (r6 >= 100) goto L16;
        r12[r6] = r18.A0E();
        r6 = r6 + 1;
        goto L13
    L16:
        if (r13 == (-1)) goto L21;
        if (r13 == (r15 + r10)) goto L21;
        Log.w(A02(27, 10, 25), A02(2, 25, 119) + r13 + A02(0, 2, 77) + (r15 + r10));
    L21:
        return new E4(r15, r17.A02, r8, r10, r12);
    L11:
        return new E4(r15, r17.A02, r8);
    L23:
        return null;
    L6:
        return null;
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 111);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A05 = new byte[]{-24, -36, 62, 47, 52, 45, 6, 74, 71, 90, 71, 6, 89, 79, 96, 75, 6, 83, 79, 89, 83, 71, 90, 73, 78, 32, 6, -32, -15, -10, -17, -37, -19, -19, -13, -19, -6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.XV
    public final long A88(long r14) {
        long r15 = r14 - this.A02;
        if (A9I() == false) goto L8;
        int r3 = this.A00;
        String[] r2 = A06;
        if (r2[5].charAt(8) == r2[2].charAt(8)) goto L21;
        String[] r4 = A06;
        r4[5] = "W8nk4dNFk5UYs2ixe7nvUw2jVo0XpVlf";
        r4[2] = "94Ku6bJ3HPlMD7WZMvisRyq3A9jYmrd2";
        if (r15 <= r3) goto L22;
        double r5 = (r15 * 256.0d) / this.A01;
        int r9 = IF.A0B(this.A04, (long) r5, true, true);
        long r11 = A00(r9);
        long r7 = this.A04[r9];
        long r6 = A00(r9 + 1);
        if (r9 != 99) goto L19;
        long r10 = 256;
    L14:
        if (r7 != r10) goto L18;
        double r8 = 0.0d;
    L17:
        return Math.round((r6 - r11) * r8) + r11;
    L18:
        r8 = (r5 - r7) / (r10 - r7);
        goto L17
    L19:
        r10 = this.A04[r9 + 1];
        goto L14
    L22:
        return 0;
    L21:
        throw new RuntimeException();
    L8:
        return 0;
    }

    static {
        A06 = new String[]{"ilqNaxLa84KwPxLclQkuXaDAjXKjVBay", "YYRGnxFlW9XodSzMr5d0AgWnEUGN8SAb", "TFjL0s25LaCBEteV0vZTEC31LOIwZtzx", "GUmZTVO9tTTKl3Mpcsedxo5lbewk1Lj3", "rxyeYW6RMQKKTnfalukPqNZ2KBfsB6S5", "mDRU4t7MoPNm7z5QI5KjgmazMAxk28NE", "eki8tF0EBXj6l5GM9f5RfEnwS82fHKRK", "1REkWmsZMDj0bgzORsQu3VEtsLn99tZ6"};
        A03();
    }

    public E4(long r10, int r12, long r13) {
        this(r10, r12, r13, -1, null);
    }

    public E4(long r1, int r3, long r4, long r6, long[] r8) {
        this.A02 = r1;
        this.A00 = r3;
        this.A03 = r4;
        this.A01 = r6;
        this.A04 = r8;
    }

    private long A00(int r5) {
        return (this.A03 * ((long) r5)) / 100;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r17) {
        if (A9I() == false) goto L5;
        long r2 = IF.A0E(r17, 0, this.A03);
        double r9 = (r2 * 100.0d) / this.A03;
        if (r9 > 0.0d) goto L12;
        double scaledPosition = 0.0d;
    L9:
        long r5 = Math.round((scaledPosition / 256.0d) * this.A01);
        long positionOffset = this.A00;
        return new C0(new C2(r2, this.A02 + IF.A0E(r5, positionOffset, this.A01 - 1)));
    L12:
        if (r9 < 100.0d) goto L14;
        scaledPosition = 256.0d;
        goto L9
    L14:
        int r11 = (int) r9;
        long[] r6 = this.A04;
        double prevScaledPosition = r6[r11];
        if (r11 != 99) goto L21;
        double r7 = 256.0d;
    L17:
        double r0 = r11;
        String[] r13 = A06;
        if (r13[1].charAt(15) != r13[6].charAt(15)) goto L20;
        String[] r14 = A06;
        r14[5] = "OMtgh7AGIO6dejZGwnLWpymQ4IFINQQk";
        r14[2] = "IsjlGA9bpSadN6h09kE1zH4HNrdroVjr";
        scaledPosition = ((r7 - prevScaledPosition) * (r9 - r0)) + prevScaledPosition;
        goto L9
    L20:
        throw new RuntimeException();
    L21:
        r7 = r6[r11 + 1];
        goto L17
    L5:
        return new C0(new C2(0, this.A02 + ((long) this.A00)));
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        if (this.A04 == null) goto L6;
        return true;
    L6:
        return false;
    }
}
