package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum Q4 extends Enum<Q4> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ Q4[] A02 = null;
    public static final Q4 A03 = null;
    public static final Q4 A04 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 3);
        if (A01[7].length() != 9) goto L8;
        String[] r2 = A01;
        r2[6] = "4K3nSgRyXAG8o";
        r2[4] = "A3wHnoq4BiJ6LQy7c3XTOTZiL";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{117, 114, 122, 115, 106, 122, 107, 124, 124, 119, 106, 113, 118, 109, 106};
    }

    static {
        A01 = new String[]{"5OO1eWJNP7Y3s5cQVhBQzuf4m1TAFPYu", "jypq8Huvx", "jrpdYYVceDk6A6K9eES7EYlVVXbr1rnB", "0AH7qFhs7PL8sRdpBGyIu3", "QWErYf377ArBGiXitK75JQXJw", "6gjozywHn1tStRqNZ4amJv", "kQUf5kbyDrtyo", "1dtSAN9pZ"};
        A01();
        Q4 r3 = new Q4(A00(4, 11, 58), 0);
        A04 = r3;
        Q4 r1 = new Q4(A00(0, 4, 63), 1);
        A03 = r1;
        A02 = new Q4[]{r3, r1};
    }

    public Q4(String r1, int r2) {
        super(r1, r2);
    }

    public static Q4 valueOf(String r1) {
        return (Q4) Enum.valueOf(Q4.class, r1);
    }

    public static Q4[] values() {
        return (Q4[]) A02.clone();
    }
}
