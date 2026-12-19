package com.zing.zalo.zalosdk.core.helper;

import okio.Utf8;

/* JADX INFO: loaded from: classes10.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte[] ALPHABET = null;
    private static final byte[] DECODABET = null;
    private static final byte[] WEBSAFE_ALPHABET = null;
    private static final byte[] WEBSAFE_DECODABET = null;

    static {
        ALPHABET = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        WEBSAFE_ALPHABET = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        DECODABET = new byte[]{-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
        WEBSAFE_DECODABET = new byte[]{-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, Utf8.REPLACEMENT_BYTE, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    }

    private Base64() {
    }

    public static byte[] decode(String r2) throws Base64DecoderException {
        byte[] r3 = r2.getBytes();
        return decode(r3, 0, r3.length);
    }

    public static byte[] decode(byte[] r2) throws Base64DecoderException {
        return decode(r2, 0, r2.length);
    }

    public static byte[] decode(byte[] r1, int r2, int r3) throws Base64DecoderException {
        return decode(r1, r2, r3, DECODABET);
    }

    public static byte[] decode(byte[] r16, int r17, int r18, byte[] r19) throws Base64DecoderException {
        byte[] r2 = new byte[((r18 * 3) / 4) + 2];
        byte[] r5 = new byte[4];
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r7 >= r18) goto L36;
        int r12 = r7 + r17;
        byte r13 = (byte) (r16[r12] & 127);
        byte r14 = r19[r13];
        if (r14 < (-5)) goto L35;
        if (r14 < (-1)) goto L33;
        if (r13 == 61) goto L10;
        int r10 = r8 + 1;
        r5[r8] = r13;
        if (r10 != 4) goto L32;
        r9 = r9 + decode4to3(r5, 0, r2, r9, r19);
        r8 = 0;
        goto L33
    L32:
        r8 = r10;
        goto L33
    L10:
        int r15 = r18 - r7;
        byte r110 = (byte) (r16[(r18 - 1) + r17] & 127);
        if (r8 == 0) goto L28;
        if (r8 == 1) goto L28;
        if (r8 != 3) goto L16;
        if (r15 <= 2) goto L16;
    L20:
        throw new Base64DecoderException("padding byte '=' falsely signals end of encoded value at offset " + r7);
    L16:
        if (r8 != 4) goto L21;
        if (r15 > 1) goto L20;
    L21:
        if (r110 == 61) goto L36;
        if (r110 == 10) goto L36;
        throw new Base64DecoderException("encoded value has invalid trailing byte");
    L28:
        throw new Base64DecoderException("invalid padding byte '=' at byte offset " + r7);
    L33:
        r7 = r7 + 1;
        goto L4
    L35:
        throw new Base64DecoderException("Bad Base64 input character at " + r7 + ": " + r16[r12] + "(decimal)");
    L36:
        if (r8 == 0) goto L41;
        if (r8 == 1) goto L40;
        r5[r8] = 61;
        r9 = r9 + decode4to3(r5, 0, r2, r9, r19);
        goto L41
    L40:
        throw new Base64DecoderException("single trailing character at offset " + (r18 - 1));
    L41:
        byte[] r0 = new byte[r9];
        System.arraycopy(r2, 0, r0, 0, r9);
        return r0;
    }

    private static int decode4to3(byte[] r5, int r6, byte[] r7, int r8, byte[] r9) {
        byte r0 = r5[r6 + 2];
        if (r0 != 61) goto L6;
        int r1 = (r9[r5[r6]] << 24) >>> 6;
        r7[r8] = (byte) ((((r9[r5[r6 + 1]] << 24) >>> 12) | r1) >>> 16);
        return 1;
    L6:
        byte r3 = r5[r6 + 3];
        if (r3 != 61) goto L10;
        int r2 = (r9[r5[r6]] << 24) >>> 6;
        int r10 = (((r9[r5[r6 + 1]] << 24) >>> 12) | r2) | ((r9[r0] << 24) >>> 18);
        r7[r8] = (byte) (r10 >>> 16);
        r7[r8 + 1] = (byte) (r10 >>> 8);
        return 2;
    L10:
        int r4 = (r9[r5[r6]] << 24) >>> 6;
        int r11 = ((((r9[r5[r6 + 1]] << 24) >>> 12) | r4) | ((r9[r0] << 24) >>> 18)) | ((r9[r3] << 24) >>> 24);
        r7[r8] = (byte) (r11 >> 16);
        r7[r8 + 1] = (byte) (r11 >> 8);
        r7[r8 + 2] = (byte) r11;
        return 3;
    }

    public static byte[] decodeWebSafe(String r2) throws Base64DecoderException {
        byte[] r3 = r2.getBytes();
        return decodeWebSafe(r3, 0, r3.length);
    }

    public static byte[] decodeWebSafe(byte[] r2) throws Base64DecoderException {
        return decodeWebSafe(r2, 0, r2.length);
    }

    public static byte[] decodeWebSafe(byte[] r1, int r2, int r3) throws Base64DecoderException {
        return decode(r1, r2, r3, WEBSAFE_DECODABET);
    }

    public static String encode(byte[] r4) {
        return encode(r4, 0, r4.length, ALPHABET, true);
    }

    public static String encode(byte[] r1, int r2, int r3, byte[] r4, boolean r5) {
        byte[] r6 = encode(r1, r2, r3, r4, Integer.MAX_VALUE);
        int r7 = r6.length;
    L3:
        if (r5 == true) goto L10;
        if (r7 <= 0) goto L10;
        if (r6[r7 - 1] != 61) goto L10;
        r7 = r7 - 1;
    L10:
        return new String(r6, 0, r7);
    }

    public static byte[] encode(byte[] r11, int r12, int r13, byte[] r14, int r15) {
        int r0 = ((r13 + 2) / 3) * 4;
        byte[] r1 = new byte[r0 + (r0 / r15)];
        int r2 = r13 - 2;
        int r3 = 0;
        int r7 = 0;
        int r8 = 0;
    L4:
        if (r3 >= r2) goto L9;
        int r4 = (((r11[r3 + r12] << 24) >>> 8) | ((r11[(r3 + 1) + r12] << 24) >>> 16)) | ((r11[(r3 + 2) + r12] << 24) >>> 24);
        r1[r7] = r14[r4 >>> 18];
        int r5 = r7 + 1;
        r1[r5] = r14[(r4 >>> 12) & 63];
        r1[r7 + 2] = r14[(r4 >>> 6) & 63];
        r1[r7 + 3] = r14[r4 & 63];
        r8 = r8 + 4;
        if (r8 != r15) goto L8;
        r1[r7 + 4] = 10;
        r7 = r5;
        r8 = 0;
    L8:
        r3 = r3 + 3;
        r7 = r7 + 4;
        goto L4
    L9:
        if (r3 >= r13) goto L13;
        encode3to4(r11, r3 + r12, r13 - r3, r1, r7, r14);
        if ((r8 + 4) != r15) goto L13;
        r1[r7 + 4] = 10;
    L13:
        return r1;
    }

    private static byte[] encode3to4(byte[] r4, int r5, int r6, byte[] r7, int r8, byte[] r9) {
        int r0 = 0;
        if (r6 <= 0) goto L5;
        int r1 = (r4[r5] << 24) >>> 8;
    L7:
        if (r6 <= 1) goto L9;
        int r3 = (r4[r5 + 1] << 24) >>> 16;
    L10:
        int r2 = r1 | r3;
        if (r6 <= 2) goto L13;
        r0 = (r4[r5 + 2] << 24) >>> 24;
    L13:
        int r10 = r2 | r0;
        if (r6 == 1) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        return r7;
    L18:
        r7[r8] = r9[r10 >>> 18];
        r7[r8 + 1] = r9[(r10 >>> 12) & 63];
        r7[r8 + 2] = r9[(r10 >>> 6) & 63];
        r7[r8 + 3] = r9[r10 & 63];
        return r7;
    L20:
        r7[r8] = r9[r10 >>> 18];
        r7[r8 + 1] = r9[(r10 >>> 12) & 63];
        r7[r8 + 2] = r9[(r10 >>> 6) & 63];
        r7[r8 + 3] = 61;
        return r7;
    L22:
        r7[r8] = r9[r10 >>> 18];
        r7[r8 + 1] = r9[(r10 >>> 12) & 63];
        r7[r8 + 2] = 61;
        r7[r8 + 3] = 61;
        return r7;
    L9:
        r3 = 0;
        goto L10
    L5:
        r1 = 0;
        goto L7
    }

    public static String encodeWebSafe(byte[] r3, boolean r4) {
        return encode(r3, 0, r3.length, WEBSAFE_ALPHABET, r4);
    }
}
