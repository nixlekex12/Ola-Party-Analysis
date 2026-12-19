package com.huawei.hms.utils;

/* JADX INFO: loaded from: classes4.dex */
public final class HEX {
    public static final char[] a = null;
    public static final char[] b = null;

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public HEX() {
    }

    public static char[] a(byte[] r7, char[] r8) {
        int r0 = r7.length;
        char[] r1 = new char[r0 << 1];
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L5;
        int r4 = r3 + 1;
        byte r5 = r7[r2];
        r1[r3] = r8[(r5 & 240) >>> 4];
        r3 = r4 + 1;
        r1[r4] = r8[r5 & 15];
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public static char[] encodeHex(byte[] r1) {
        return encodeHex(r1, false);
    }

    public static char[] encodeHex(byte[] r0, boolean r1) {
        if (r1 == false) goto L4;
        char[] r2 = b;
    L6:
        return a(r0, r2);
    L4:
        r2 = a;
        goto L6
    }

    public static String encodeHexString(byte[] r1, boolean r2) {
        return new String(encodeHex(r1, r2));
    }
}
