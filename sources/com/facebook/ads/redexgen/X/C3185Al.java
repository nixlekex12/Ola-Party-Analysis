package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3185Al extends Exception {
    public static byte[] A01;
    public static String[] A02;
    public final int A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[0].length() == 27) goto L11;
        String[] r2 = A02;
        r2[2] = "6WQS05Wn9adH8q8wYpq1YrK9XoQHj10A";
        r2[3] = "Vk4pv7cTpcIIvcYbjBZcz8uea28NHwOt";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 95);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{-91, -49, -61, -100, -112, -77, -33, -34, -42, -39, -41, -104, -50, 2, -15, -10, -4, -31, -1, -18, -16, -8, -83, -10, -5, -10, 1, -83, -13, -18, -10, -7, -14, -15, -57, -83};
    }

    static {
        A02 = new String[]{"LLL1AZ8LOai", "2B7qWnr6lboK1kzNzncdoP0B0brMv5Si", "Q6PB2WDRc4LRgt1IrB9ncLf4ycwP07EY", "7CWVV5CGm74gAvba93StX50LTK78ikzM", "ynv3Ef9TkO7iFkFcQiaLVAQ", "TH7Ylqo7zGIsqo5phZR", "ycuhnMWtVGGkzzPjnxpnYEgK0npEXwg2", "tZyIzHWr5GKf5F95sWHTJWAqY8lomPh4"};
        A01();
    }

    public C3185Al(int r5, int r6, int r7, int r8) {
        StringBuilder r3 = new StringBuilder().append(A00(12, 24, 46)).append(r5).append(A00(3, 9, 17)).append(r6);
        String r1 = A00(1, 2, 68);
        super(r3.append(r1).append(r7).append(r1).append(r8).append(A00(0, 1, 29)).toString());
        this.A00 = r5;
    }
}
