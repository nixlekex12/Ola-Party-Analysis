package com.huawei.agconnect.config.impl;

/* JADX INFO: loaded from: classes4.dex */
public class Hex {
    private static final char[] HEX_CODE = null;

    static {
        HEX_CODE = "0123456789ABCDEF".toCharArray();
    }

    public Hex() {
    }

    private static byte[] decodeHex(char[] r8) {
        if ((r8.length & 1) != 0) goto L18;
        byte[] r0 = new byte[r8.length >> 1];
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= r8.length) goto L16;
        int r3 = Character.digit(r8[r1], 16);
        if (r3 == (-1)) goto L15;
        int r4 = r1 + 1;
        int r5 = Character.digit(r8[r4], 16);
        if (r5 == (-1)) goto L13;
        r1 = r4 + 1;
        r0[r2] = (byte) (((r3 << 4) | r5) & 255);
        r2 = r2 + 1;
        goto L6
    L13:
        throw new IllegalArgumentException("Illegal hexadecimal character at index " + r4);
    L15:
        throw new IllegalArgumentException("Illegal hexadecimal character at index " + r1);
    L16:
        return r0;
    L18:
        throw new IllegalArgumentException("Odd number of characters.");
    }

    public static byte[] decodeHexString(String r0) {
        return decodeHex(r0.toCharArray());
    }

    public static String encodeHexString(byte[] r6) {
        StringBuilder r0 = new StringBuilder(r6.length * 2);
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        byte r3 = r6[r2];
        char[] r4 = HEX_CODE;
        r0.append(r4[(r3 >> 4) & 15]);
        r0.append(r4[r3 & 15]);
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }
}
