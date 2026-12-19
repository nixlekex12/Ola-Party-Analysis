package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IN {
    public static byte[] A02;
    public static String[] A03;
    public final int A00;
    public final List<byte[]> A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 87);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{83, 100, 100, 121, 100, 54, 102, 119, 100, 101, 127, 120, 113, 54, 94, 83, 64, 85, 54, 117, 121, 120, 112, 127, 113};
    }

    static {
        A03 = new String[]{"ByJYsTLYuoR6uc8r", "JtyXwt9Aly6TcqGHtKIVJmBsk4OeLfoM", "a9HBAd1W81XiearAjjAT3V1ZsLEmO9Oi", "EXNlrjnsmLCbvnLTR5jNuRmyx9d0ZBX8", "CaQoJFxeqSTbWtIeh0kRdnuLPh9NlfCW", "NDFH7JBJhJBLaqfKHqozYt4fbxKVNhf7", "NTYlS1n6YEIgBX9wiCzSTuRNkv1W0ADe", "oBB1NAAyCwUYb6ONAQdFrjyju4xXh"};
        A02();
    }

    public IN(List<byte[]> initializationData, int r2) {
        this.A01 = initializationData;
        this.A00 = r2;
    }

    public static IN A00(C3361Hz r13) throws C31699v {
        r13.A0Z(21);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r12 = r13.A0E() & 3;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int i = r13.A0E();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int j = 0;
        int r8 = r13.A06();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int i2 = 0;
    L5:
        if (i2 >= i) goto L10;
        r13.A0Z(1);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int csdStartPosition = r13.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int csdLength = 0;
    L7:
        if (csdLength >= csdStartPosition) goto L9;
        int numberOfArrays = r13.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int lengthSizeMinusOne = numberOfArrays + 4;     // Catch: ArrayIndexOutOfBoundsException -> L26
        j = j + lengthSizeMinusOne;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r13.A0Z(numberOfArrays);     // Catch: ArrayIndexOutOfBoundsException -> L26
        csdLength = csdLength + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L7
    L9:
        i2 = i2 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L5
    L10:
        r13.A0Y(r8);     // Catch: ArrayIndexOutOfBoundsException -> L26
        byte[] buffer = new byte[j];     // Catch: ArrayIndexOutOfBoundsException -> L26
        int csdStartPosition2 = 0;
        String[] r2 = A03;
        String r1 = r2[2];
        String r3 = r2[4];
        int numberOfArrays2 = r1.charAt(26);
        int lengthSizeMinusOne2 = r3.charAt(26);
        if (numberOfArrays2 == lengthSizeMinusOne2) goto L25;
        A03[7] = "2";
        int lengthSizeMinusOne3 = 0;
    L14:
        if (lengthSizeMinusOne3 >= i) goto L19;
        r13.A0Z(1);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int r10 = r13.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L26
        int j2 = 0;
    L16:
        if (j2 >= r10) goto L18;
        int numberOfNalUnits = r13.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L26
        byte[] r11 = AbstractC3357Hv.A03;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int csdLength2 = AbstractC3357Hv.A03.length;     // Catch: ArrayIndexOutOfBoundsException -> L26
        System.arraycopy(r11, 0, buffer, csdStartPosition2, csdLength2);     // Catch: ArrayIndexOutOfBoundsException -> L26
        int numberOfArrays3 = AbstractC3357Hv.A03.length;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int csdStartPosition3 = csdStartPosition2 + numberOfArrays3;     // Catch: ArrayIndexOutOfBoundsException -> L26
        byte[] r4 = r13.A00;     // Catch: ArrayIndexOutOfBoundsException -> L26
        int numberOfArrays4 = r13.A06();     // Catch: ArrayIndexOutOfBoundsException -> L26
        System.arraycopy(r4, numberOfArrays4, buffer, csdStartPosition3, numberOfNalUnits);     // Catch: ArrayIndexOutOfBoundsException -> L26
        csdStartPosition2 = csdStartPosition3 + numberOfNalUnits;     // Catch: ArrayIndexOutOfBoundsException -> L26
        r13.A0Z(numberOfNalUnits);     // Catch: ArrayIndexOutOfBoundsException -> L26
        j2 = j2 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L16
    L18:
        lengthSizeMinusOne3 = lengthSizeMinusOne3 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L14
    L19:
        if (j != 0) goto L21;
        List r5 = null;
    L22:
        int numberOfArrays5 = r12 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L26
        return new IN(r5, numberOfArrays5);
    L21:
        r5 = Collections.singletonList(buffer);     // Catch: ArrayIndexOutOfBoundsException -> L26
        goto L22
    L25:
        throw new RuntimeException();
    L26:
        e = move-exception;
        throw new C31699v(A01(0, 25, 65), e);
    }
}
