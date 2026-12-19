package com.huawei.hms.support.log.common;

import com.inmobi.commons.core.configs.AdConfig;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public final class Base64 {
    public static final char[] a = null;
    public static final byte[] b = null;

    static {
        a = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/', '='};
        b = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    public Base64() {
    }

    public static int a(String r4) {
        int r0 = r4.length();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L11;
        char r2 = r4.charAt(r1);
        if (r2 <= 255) goto L8;
    L9:
        r0 = r0 - 1;
    L10:
        r1 = r1 + 1;
        goto L4
    L8:
        if (b[r2] >= 0) goto L10;
    L11:
        return r0;
    }

    public static byte[] decode(String r10) {
        int r0 = a(r10);
        int r1 = (r0 / 4) * 3;
        int r2 = r0 % 4;
        if (r2 != 3) goto L6;
        r1 = r1 + 2;
    L6:
        if (r2 != 2) goto L8;
        r1 = r1 + 1;
    L8:
        byte[] r3 = new byte[r1];
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L10:
        if (r4 >= r10.length()) goto L20;
        char r8 = r10.charAt(r4);
        if (r8 <= 255) goto L14;
        byte r9 = -1;
    L15:
        if (r9 < 0) goto L19;
        r7 = r7 + 6;
        r6 = (r6 << 6) | r9;
        if (r7 < 8) goto L19;
        r7 = r7 - 8;
        r3[r5] = (byte) (255 & (r6 >> r7));
        r5 = r5 + 1;
    L19:
        r4 = r4 + 1;
        goto L10
    L14:
        r9 = b[r8];
        goto L15
    L20:
        if (r5 != r1) goto L22;
        return r3;
    L22:
        return new byte[0];
    }

    public static String encode(byte[] r1) {
        return encode(r1, r1.length);
    }

    public static String encode(byte[] r10, int r11) {
        char[] r0 = new char[((r11 + 2) / 3) * 4];
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r11) goto L21;
        int r4 = (r10[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r5 = r2 + 1;
        boolean r6 = true;
        if (r5 >= r11) goto L7;
        r4 = r4 | (r10[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        boolean r7 = true;
    L8:
        int r8 = r4 << 8;
        int r9 = r2 + 2;
        if (r9 >= r11) goto L11;
        r8 = r8 | (r10[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L12:
        int r12 = r3 + 3;
        char[] r13 = a;
        int r14 = 64;
        if (r6 == false) goto L15;
        int r15 = r8 & 63;
    L16:
        r0[r12] = r13[r15];
        int r16 = r8 >> 6;
        int r17 = r3 + 2;
        if (r7 == false) goto L19;
        r14 = r16 & 63;
    L19:
        r0[r17] = r13[r14];
        int r18 = r16 >> 6;
        r0[r3 + 1] = r13[r18 & 63];
        r0[r3 + 0] = r13[(r18 >> 6) & 63];
        r2 = r2 + 3;
        r3 = r3 + 4;
        goto L3
    L15:
        r15 = 64;
        goto L16
    L11:
        r6 = false;
        goto L12
    L7:
        r7 = false;
        goto L8
    L21:
        return new String(r0);
    }
}
