package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IH {
    public static byte[] A05;
    public static String[] A06;
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final List<byte[]> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static IH A00(C3361Hz r8) throws C31699v {
        r8.A0Z(4);     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r5 = (r8.A0E() & 3) + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        if (r5 == 3) goto L23;
        ArrayList r4 = new ArrayList();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r3 = r8.A0E() & 31;     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r1 = 0;
    L6:
        if (r1 >= r3) goto L8;
        r4.add(A03(r8));     // Catch: ArrayIndexOutOfBoundsException -> L24
        r1 = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L6
    L8:
        int r2 = r8.A0E();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r6 = 0;
    L9:
        if (r6 >= r2) goto L11;
        r4.add(A03(r8));     // Catch: ArrayIndexOutOfBoundsException -> L24
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L9
    L11:
        int r7 = -1;
        int r9 = -1;
        float r10 = 1.0f;
        if (r3 > 0) goto L19;
        String[] r11 = A06;
        String r12 = r11[3];
        String r0 = r11[7];
        if (r12.length() != r0.length()) goto L17;
        String[] r13 = A06;
        r13[2] = "uBIRbiuvHYy0oHv2RJvgJqXQ4A";
        r13[5] = "sPpQgCzWXqIb9lVIC566YsDxxs";
    L21:
        return new IH(r4, r5, r7, r9, r10);
    L17:
        throw new RuntimeException();
    L19:
        byte[] r14 = (byte[]) r4.get(0);     // Catch: ArrayIndexOutOfBoundsException -> L24
        C3356Hu r15 = AbstractC3357Hv.A06((byte[]) r4.get(0), r5, r14.length);     // Catch: ArrayIndexOutOfBoundsException -> L24
        r7 = r15.A06;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r9 = r15.A02;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r10 = r15.A00;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L21
    L23:
        throw new IllegalStateException();     // Catch: ArrayIndexOutOfBoundsException -> L24
    L24:
        e = move-exception;
        throw new C31699v(A01(0, 24, 65), e);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 108);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{-14, 31, 31, 28, 31, -51, 29, 14, 31, 32, 22, 27, 20, -51, -18, 3, -16, -51, 16, 28, 27, 19, 22, 20};
    }

    static {
        A06 = new String[]{"BmLXPPjgF3W3yl6sHxYVjODx4Gc4ZSvN", "I4b0P0MoHEzHAP7yyYIBBQ151YdBHOwS", "TnUUZ2ELhZytD28RyaEX2mWW0X", "N95", "x88QxZ2XVEltUSPssGjwLeARzs7qYdf0", "T8gtGJunXdUSumjdX3X9mxIBVL", "lBAIpAErMYY7sFwVqjboSux", "Abd"};
        A02();
    }

    public IH(List<byte[]> initializationData, int r2, int r3, int r4, float r5) {
        this.A04 = initializationData;
        this.A02 = r2;
        this.A03 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    public static byte[] A03(C3361Hz r3) {
        int r2 = r3.A0I();
        int offset = r3.A06();
        r3.A0Z(r2);
        return AbstractC3340He.A08(r3.A00, offset, r2);
    }
}
