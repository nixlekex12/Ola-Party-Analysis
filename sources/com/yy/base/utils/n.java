package com.yy.base.utils;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    private static final char[] a = null;
    private static final char[] b = null;

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    private static void a(byte r2, StringBuffer r3) {
        char[] r0 = a;
        char r1 = r0[(r2 & 240) >> 4];
        char r4 = r0[r2 & 15];
        r3.append(r1);
        r3.append(r4);
    }

    public static String b(byte[] r2) {
        return c(r2, 0, r2.length);
    }

    private static String c(byte[] r2, int r3, int r4) {
        StringBuffer r0 = new StringBuffer(r4 * 2);
        int r5 = r4 + r3;
    L3:
        if (r3 >= r5) goto L6;
        a(r2[r3], r0);
        r3 = r3 + 1;
        goto L3
    L6:
        return r0.toString();
    }
}
