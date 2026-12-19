package com.xiaomi.push;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class aa {
    private static final String a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static byte[] f77a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static char[] f78a;

    static {
        a = System.getProperty("line.separator");
        f78a = new char[64];
        int r1 = 0;
        char r2 = 'A';
        int r3 = 0;
    L4:
        if (r2 > 'Z') goto L6;
        f78a[r3] = r2;
        r2 = (char) (r2 + 1);
        r3 = r3 + 1;
        goto L4
    L6:
        char r4 = 'a';
    L8:
        if (r4 > 'z') goto L10;
        f78a[r3] = r4;
        r4 = (char) (r4 + 1);
        r3 = r3 + 1;
        goto L8
    L10:
        char r5 = '0';
    L12:
        if (r5 > '9') goto L14;
        f78a[r3] = r5;
        r5 = (char) (r5 + 1);
        r3 = r3 + 1;
        goto L12
    L14:
        char[] r6 = f78a;
        r6[r3] = '+';
        r6[r3 + 1] = '/';
        f77a = new byte[TJ.FLAG_FORCESSE3];
        int r7 = 0;
    L15:
        byte[] r8 = f77a;
        if (r7 >= r8.length) goto L18;
        r8[r7] = -1;
        r7 = r7 + 1;
    L18:
        if (r1 >= 64) goto L20;
        f77a[f78a[r1]] = (byte) r1;
        r1 = r1 + 1;
        goto L18
    }

    public static String a(String r1) {
        return new String(m247a(r1));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m247a(String r0) {
        return a(r0.toCharArray());
    }

    public static byte[] a(char[] r2) {
        return a(r2, 0, r2.length);
    }

    public static byte[] a(char[] r9, int r10, int r11) {
        if ((r11 % 4) != 0) goto L40;
    L4:
        if (r11 <= 0) goto L8;
        if (r9[(r10 + r11) - 1] != '=') goto L8;
        r11 = r11 - 1;
    L8:
        int r0 = (r11 * 3) / 4;
        byte[] r1 = new byte[r0];
        int r12 = r11 + r10;
        int r2 = 0;
    L9:
        if (r10 >= r12) goto L38;
        int r3 = r10 + 1;
        char r13 = r9[r10];
        int r4 = r3 + 1;
        char r5 = r9[r3];
        if (r4 >= r12) goto L13;
        int r6 = r4 + 1;
        char r7 = r9[r4];
    L14:
        if (r6 >= r12) goto L16;
        int r8 = r6 + 1;
        char r14 = r9[r6];
    L18:
        if (r13 > 127) goto L37;
        if (r5 > 127) goto L37;
        if (r7 > 127) goto L37;
        if (r14 > 127) goto L37;
        byte[] r15 = f77a;
        byte r16 = r15[r13];
        byte r17 = r15[r5];
        byte r18 = r15[r7];
        byte r19 = r15[r14];
        if (r16 < 0) goto L35;
        if (r17 < 0) goto L35;
        if (r18 < 0) goto L35;
        if (r19 < 0) goto L35;
        int r110 = (r16 << 2) | (r17 >>> 4);
        int r20 = ((r17 & 15) << 4) | (r18 >>> 2);
        int r21 = ((r18 & 3) << 6) | r19;
        int r22 = r2 + 1;
        r1[r2] = (byte) r110;
        if (r22 >= r0) goto L30;
        r1[r22] = (byte) r20;
        r22 = r22 + 1;
    L30:
        if (r22 >= r0) goto L32;
        r1[r22] = (byte) r21;
        r2 = r22 + 1;
    L33:
        r10 = r8;
        goto L9
    L32:
        r2 = r22;
    L35:
        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
    L37:
        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
    L16:
        r8 = r6;
        r14 = 'A';
        goto L18
    L13:
        r6 = r4;
        r7 = 'A';
        goto L14
    L38:
        return r1;
    L40:
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }

    public static char[] a(byte[] r2) {
        return a(r2, 0, r2.length);
    }

    public static char[] a(byte[] r11, int r12, int r13) {
        int r0 = ((r13 * 4) + 2) / 3;
        char[] r1 = new char[((r13 + 2) / 3) * 4];
        int r14 = r13 + r12;
        int r3 = 0;
    L3:
        if (r12 >= r14) goto L19;
        int r4 = r12 + 1;
        int r15 = r11[r12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r4 >= r14) goto L7;
        int r5 = r4 + 1;
        int r6 = r11[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L8:
        if (r5 >= r14) goto L10;
        int r7 = r5 + 1;
        int r8 = r11[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r5 = r7;
    L11:
        int r9 = r15 >>> 2;
        int r16 = ((r15 & 3) << 4) | (r6 >>> 4);
        int r10 = ((r6 & 15) << 2) | (r8 >>> 6);
        int r17 = r8 & 63;
        int r18 = r3 + 1;
        char[] r19 = f78a;
        r1[r3] = r19[r9];
        int r20 = r18 + 1;
        r1[r18] = r19[r16];
        char r110 = '=';
        if (r20 >= r0) goto L14;
        char r21 = r19[r10];
    L15:
        r1[r20] = r21;
        int r22 = r20 + 1;
        if (r22 >= r0) goto L18;
        r110 = r19[r17];
    L18:
        r1[r22] = r110;
        r3 = r22 + 1;
        r12 = r5;
        goto L3
    L14:
        r21 = '=';
        goto L15
    L10:
        r8 = 0;
        goto L11
    L7:
        r5 = r4;
        r6 = 0;
        goto L8
    L19:
        return r1;
    }
}
