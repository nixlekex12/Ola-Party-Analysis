package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T6 extends KT {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ T4 A00;
    public final /* synthetic */ AnonymousClass93 A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 118;
        if (A03[5].length() != 31) goto L8;
        String[] r2 = A03;
        r2[0] = "MzDMZ7tTu5yBCDFfOWXXt";
        r2[1] = "2jCL4DZ8aFTQz1DFqzIUv";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A02 = new byte[]{-68, -17, -32, -32, -33, -20, -29, -24, -31, -102, -29, -24, -34, -33, -32, -29, -24, -29, -18, -33, -26, -13};
    }

    static {
        A03 = new String[]{"4qrMQlq4f90xl1sy4BzZM", "TcWoGCf457Qot5JyT1l2C", "saLQkhnkoxI5nJaIrtjAxQtmEyR3", "z6v9quSHtiIGt9EK5mEYj706uJD6", "bFad0nk8xPS9ndShlqLlSujGxs36pdRI", "6trDbbUtZicDuXYkeWIP0roMCqYrQYo", "jn4cH53pZ3UPJni0h7BbN5PLusC2Bi2v", "yFv6h44bSGU1wJ6ZfOcWL3O4oMR1XmQT"};
        A02();
    }

    public T6(T4 r1, AnonymousClass93 r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (T4.A07(this.A00).getState() == RB.A02) goto L5;
        return;
    L5:
        if (T4.A07(this.A00).getCurrentPositionInMillis() != A00()) goto L9;
        T4.A06(this.A00).ADX(A00(0, 22, 4));
        return;
    }
}
