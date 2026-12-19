package com.tradplus.ads.common.serialization.util;

import com.tradplus.ads.common.serialization.JSONException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Properties;
import okio.Utf8;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class IOUtils {
    public static final char[] ASCII_CHARS = null;
    public static final char[] CA = null;
    public static final Properties DEFAULT_PROPERTIES = null;
    public static final char[] DIGITS = null;
    static final char[] DigitOnes = null;
    static final char[] DigitTens = null;
    public static final int[] IA = null;
    public static final Charset UTF8 = null;
    static final char[] digits = null;
    public static final boolean[] firstIdentifierFlags = null;
    public static final boolean[] identifierFlags = null;
    public static final char[] replaceChars = null;
    static final int[] sizeTable = null;
    public static final byte[] specicalFlags_doubleQuotes = null;
    public static final boolean[] specicalFlags_doubleQuotesFlags = null;
    public static final byte[] specicalFlags_singleQuotes = null;
    public static final boolean[] specicalFlags_singleQuotesFlags = null;

    static {
        DEFAULT_PROPERTIES = new Properties();
        UTF8 = Charset.forName("UTF-8");
        DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        firstIdentifierFlags = new boolean[256];
        identifierFlags = new boolean[256];
        char r0 = 0;
    L3:
        boolean[] r3 = firstIdentifierFlags;
        if (r0 >= r3.length) goto L18;
        if (r0 < 'A') goto L8;
        if (r0 > 'Z') goto L8;
        r3[r0] = true;
    L17:
        r0 = (char) (r0 + 1);
    L8:
        if (r0 < 'a') goto L13;
        if (r0 > 'z') goto L13;
        r3[r0] = true;
    L13:
        if (r0 != '_') goto L15;
    L16:
        r3[r0] = true;
        goto L17
    L15:
        if (r0 != '$') goto L17;
    L18:
        char r1 = 0;
    L19:
        boolean[] r4 = identifierFlags;
        if (r1 >= r4.length) goto L65;
        if (r1 < 'A') goto L24;
        if (r1 > 'Z') goto L24;
        r4[r1] = true;
    L36:
        r1 = (char) (r1 + 1);
    L24:
        if (r1 < 'a') goto L29;
        if (r1 > 'z') goto L29;
        r4[r1] = true;
    L29:
        if (r1 != '_') goto L32;
        r4[r1] = true;
        goto L36
    L32:
        if (r1 < '0') goto L36;
        if (r1 > '9') goto L36;
        r4[r1] = true;
        goto L36
    L65:
        loadPropertiesFromFile();     // Catch: Throwable -> L39
    L41:
        byte[] r5 = new byte[161];
        specicalFlags_doubleQuotes = r5;
        byte[] r6 = new byte[161];
        specicalFlags_singleQuotes = r6;
        specicalFlags_doubleQuotesFlags = new boolean[161];
        specicalFlags_singleQuotesFlags = new boolean[161];
        replaceChars = new char[93];
        r5[0] = 4;
        r5[1] = 4;
        r5[2] = 4;
        r5[3] = 4;
        r5[4] = 4;
        r5[5] = 4;
        r5[6] = 4;
        r5[7] = 4;
        r5[8] = 1;
        r5[9] = 1;
        r5[10] = 1;
        r5[11] = 4;
        r5[12] = 1;
        r5[13] = 1;
        r5[34] = 1;
        r5[92] = 1;
        r6[0] = 4;
        r6[1] = 4;
        r6[2] = 4;
        r6[3] = 4;
        r6[4] = 4;
        r6[5] = 4;
        r6[6] = 4;
        r6[7] = 4;
        r6[8] = 1;
        r6[9] = 1;
        r6[10] = 1;
        r6[11] = 4;
        r6[12] = 1;
        r6[13] = 1;
        r6[92] = 1;
        r6[39] = 1;
        int r7 = 14;
    L43:
        if (r7 > 31) goto L45;
        specicalFlags_doubleQuotes[r7] = 4;
        specicalFlags_singleQuotes[r7] = 4;
        r7 = r7 + 1;
        goto L43
    L45:
        int r2 = 127;
    L47:
        if (r2 >= 160) goto L49;
        specicalFlags_doubleQuotes[r2] = 4;
        specicalFlags_singleQuotes[r2] = 4;
        r2 = r2 + 1;
        goto L47
    L49:
        int r8 = 0;
    L50:
        if (r8 >= 161) goto L60;
        boolean[] r9 = specicalFlags_doubleQuotesFlags;
        if (specicalFlags_doubleQuotes[r8] == 0) goto L54;
        boolean r20 = true;
    L55:
        r9[r8] = r20;
        boolean[] r10 = specicalFlags_singleQuotesFlags;
        if (specicalFlags_singleQuotes[r8] == 0) goto L58;
        boolean r21 = true;
    L59:
        r10[r8] = r21;
        r8 = r8 + 1;
        goto L50
    L58:
        r21 = false;
        goto L59
    L54:
        r20 = false;
        goto L55
    L60:
        char[] r11 = replaceChars;
        r11[0] = '0';
        r11[1] = '1';
        r11[2] = '2';
        r11[3] = '3';
        r11[4] = '4';
        r11[5] = '5';
        r11[6] = '6';
        r11[7] = '7';
        r11[8] = 'b';
        r11[9] = 't';
        r11[10] = 'n';
        r11[11] = 'v';
        r11[12] = 'f';
        r11[13] = 'r';
        r11[34] = '\"';
        r11[39] = '\'';
        r11[47] = '/';
        r11[92] = '\\';
        ASCII_CHARS = new char[]{'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
        digits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        DigitTens = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        DigitOnes = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        sizeTable = new int[]{9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
        char[] r12 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = r12;
        int[] r13 = new int[256];
        IA = r13;
        Arrays.fill(r13, -1);
        int r14 = r12.length;
        int r15 = 0;
    L61:
        if (r15 >= r14) goto L63;
        IA[CA[r15]] = r15;
        r15 = r15 + 1;
        goto L61
    L63:
        IA[61] = 0;
        return;
    L39:
        th = move-exception;
        th.printStackTrace();
        goto L41
    }

    public IOUtils() {
    }

    public static void close(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static void dd(CharsetDecoder r1, ByteBuffer r2, CharBuffer r3) {
        CoderResult r4 = r1.decode(r2, r3, true);     // Catch: CharacterCodingException -> L10
        if (r4.isUnderflow() == true) goto L6;
        r4.throwException();     // Catch: CharacterCodingException -> L10
    L6:
        CoderResult r5 = r1.flush(r3);     // Catch: CharacterCodingException -> L10
        if (r5.isUnderflow() == true) goto L15;
        r5.throwException();     // Catch: CharacterCodingException -> L10
        return;
    L15:
        return;
    L10:
        e = move-exception;
        throw new JSONException("utf8 decode error, " + e.getMessage(), e);
    }

    public static byte[] ddb(String r14) {
        int r0 = r14.length();
        int r1 = 0;
        if (r0 == 0) goto L5;
        int r2 = r0 - 1;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L11;
        if (IA[r14.charAt(r3) & 255] >= 0) goto L11;
        r3 = r3 + 1;
    L11:
        if (r2 <= 0) goto L16;
        if (IA[r14.charAt(r2) & 255] >= 0) goto L16;
        r2 = r2 - 1;
    L16:
        if (r14.charAt(r2) == '=') goto L18;
        int r4 = 0;
    L22:
        int r5 = (r2 - r3) + 1;
        if (r0 > 76) goto L25;
        int r6 = 0;
    L30:
        int r7 = (((r5 - r6) * 6) >> 3) - r4;
        byte[] r8 = new byte[r7];
        int r9 = (r7 / 3) * 3;
        int r10 = 0;
    L31:
        int r11 = 0;
    L32:
        if (r10 >= r9) goto L39;
        int[] r12 = IA;
        int r13 = r3 + 1;
        int r15 = r13 + 1;
        int r16 = (r12[r14.charAt(r3)] << 18) | (r12[r14.charAt(r13)] << 12);
        int r17 = r15 + 1;
        int r18 = r16 | (r12[r14.charAt(r15)] << 6);
        int r19 = r17 + 1;
        int r20 = r18 | r12[r14.charAt(r17)];
        int r110 = r10 + 1;
        r8[r10] = (byte) (r20 >> 16);
        int r21 = r110 + 1;
        r8[r110] = (byte) (r20 >> 8);
        int r111 = r21 + 1;
        r8[r21] = (byte) r20;
        if (r6 <= 0) goto L38;
        r11 = r11 + 1;
        if (r11 != 19) goto L38;
        r3 = r19 + 2;
        r10 = r111;
    L38:
        r10 = r111;
        r3 = r19;
        goto L32
    L39:
        if (r10 >= r7) goto L47;
        int r22 = 0;
    L42:
        if (r3 > (r2 - r4)) goto L44;
        r1 = r1 | (IA[r14.charAt(r3)] << (18 - (r22 * 6)));
        r22 = r22 + 1;
        r3 = r3 + 1;
        goto L42
    L44:
        int r112 = 16;
    L45:
        if (r10 >= r7) goto L47;
        r8[r10] = (byte) (r1 >> r112);
        r112 = r112 - 8;
        r10 = r10 + 1;
    L47:
        return r8;
    L25:
        if (r14.charAt(76) != '\r') goto L27;
        int r23 = r5 / 78;
    L28:
        r6 = r23 << 1;
        goto L30
    L27:
        r23 = 0;
        goto L28
    L18:
        if (r14.charAt(r2 - 1) != '=') goto L20;
        r4 = 2;
        goto L22
    L20:
        r4 = 1;
        goto L22
    L5:
        return new byte[0];
    }

    public static byte[] ddb(String r12, int r13, int r14) {
        int r0 = 0;
        if (r14 == 0) goto L5;
        int r1 = (r13 + r14) - 1;
    L7:
        if (r13 >= r1) goto L11;
        if (IA[r12.charAt(r13)] >= 0) goto L11;
        r13 = r13 + 1;
    L11:
        if (r1 <= 0) goto L16;
        if (IA[r12.charAt(r1)] >= 0) goto L16;
        r1 = r1 - 1;
    L16:
        if (r12.charAt(r1) == '=') goto L18;
        int r3 = 0;
    L22:
        int r4 = (r1 - r13) + 1;
        if (r14 > 76) goto L25;
        int r15 = 0;
    L30:
        int r5 = (((r4 - r15) * 6) >> 3) - r3;
        byte[] r6 = new byte[r5];
        int r7 = (r5 / 3) * 3;
        int r8 = 0;
    L31:
        int r9 = 0;
    L32:
        if (r8 >= r7) goto L39;
        int[] r10 = IA;
        int r11 = r13 + 1;
        int r16 = r11 + 1;
        int r17 = (r10[r12.charAt(r13)] << 18) | (r10[r12.charAt(r11)] << 12);
        int r18 = r16 + 1;
        int r19 = r17 | (r10[r12.charAt(r16)] << 6);
        int r110 = r18 + 1;
        int r111 = r19 | r10[r12.charAt(r18)];
        int r20 = r8 + 1;
        r6[r8] = (byte) (r111 >> 16);
        int r21 = r20 + 1;
        r6[r20] = (byte) (r111 >> 8);
        int r22 = r21 + 1;
        r6[r21] = (byte) r111;
        if (r15 <= 0) goto L38;
        r9 = r9 + 1;
        if (r9 != 19) goto L38;
        r13 = r110 + 2;
        r8 = r22;
    L38:
        r8 = r22;
        r13 = r110;
        goto L32
    L39:
        if (r8 >= r5) goto L47;
        int r112 = 0;
    L42:
        if (r13 > (r1 - r3)) goto L44;
        r0 = r0 | (IA[r12.charAt(r13)] << (18 - (r112 * 6)));
        r112 = r112 + 1;
        r13 = r13 + 1;
        goto L42
    L44:
        int r113 = 16;
    L45:
        if (r8 >= r5) goto L47;
        r6[r8] = (byte) (r0 >> r113);
        r113 = r113 - 8;
        r8 = r8 + 1;
    L47:
        return r6;
    L25:
        if (r12.charAt(76) != '\r') goto L27;
        int r114 = r4 / 78;
    L28:
        r15 = r114 << 1;
        goto L30
    L27:
        r114 = 0;
        goto L28
    L18:
        if (r12.charAt(r1 - 1) != '=') goto L20;
        r3 = 2;
        goto L22
    L20:
        r3 = 1;
        goto L22
    L5:
        return new byte[0];
    }

    public static byte[] ddb(char[] r12, int r13, int r14) {
        int r0 = 0;
        if (r14 == 0) goto L5;
        int r1 = (r13 + r14) - 1;
    L7:
        if (r13 >= r1) goto L11;
        if (IA[r12[r13]] >= 0) goto L11;
        r13 = r13 + 1;
    L11:
        if (r1 <= 0) goto L16;
        if (IA[r12[r1]] >= 0) goto L16;
        r1 = r1 - 1;
    L16:
        if (r12[r1] == '=') goto L18;
        int r3 = 0;
    L22:
        int r4 = (r1 - r13) + 1;
        if (r14 > 76) goto L25;
        int r15 = 0;
    L30:
        int r5 = (((r4 - r15) * 6) >> 3) - r3;
        byte[] r6 = new byte[r5];
        int r7 = (r5 / 3) * 3;
        int r8 = 0;
    L31:
        int r9 = 0;
    L32:
        if (r8 >= r7) goto L39;
        int[] r10 = IA;
        int r11 = r13 + 1;
        int r16 = r11 + 1;
        int r17 = (r10[r12[r13]] << 18) | (r10[r12[r11]] << 12);
        int r18 = r16 + 1;
        int r19 = r17 | (r10[r12[r16]] << 6);
        int r110 = r18 + 1;
        int r111 = r19 | r10[r12[r18]];
        int r20 = r8 + 1;
        r6[r8] = (byte) (r111 >> 16);
        int r21 = r20 + 1;
        r6[r20] = (byte) (r111 >> 8);
        int r22 = r21 + 1;
        r6[r21] = (byte) r111;
        if (r15 <= 0) goto L38;
        r9 = r9 + 1;
        if (r9 != 19) goto L38;
        r13 = r110 + 2;
        r8 = r22;
    L38:
        r8 = r22;
        r13 = r110;
        goto L32
    L39:
        if (r8 >= r5) goto L47;
        int r112 = 0;
    L42:
        if (r13 > (r1 - r3)) goto L44;
        r0 = r0 | (IA[r12[r13]] << (18 - (r112 * 6)));
        r112 = r112 + 1;
        r13 = r13 + 1;
        goto L42
    L44:
        int r113 = 16;
    L45:
        if (r8 >= r5) goto L47;
        r6[r8] = (byte) (r0 >> r113);
        r113 = r113 - 8;
        r8 = r8 + 1;
    L47:
        return r6;
    L25:
        if (r12[76] != '\r') goto L27;
        int r114 = r4 / 78;
    L28:
        r15 = r114 << 1;
        goto L30
    L27:
        r114 = 0;
        goto L28
    L18:
        if (r12[r1 - 1] != '=') goto L20;
        r3 = 2;
        goto L22
    L20:
        r3 = 1;
        goto L22
    L5:
        return new byte[0];
    }

    public static int ddu(byte[] r9, int r10, int r11, char[] r12) {
        int r0 = r10 + r11;
        int r13 = Math.min(r11, r12.length);
        int r2 = 0;
    L3:
        if (r2 >= r13) goto L7;
        byte r3 = r9[r10];
        if (r3 < 0) goto L7;
        r10 = r10 + 1;
        r12[r2] = (char) r3;
        r2 = r2 + 1;
    L7:
        if (r10 >= r0) goto L61;
        int r14 = r10 + 1;
        byte r15 = r9[r10];
        if (r15 >= 0) goto L10;
        if ((r15 >> 5) != (-2)) goto L22;
        if ((r15 & 30) == 0) goto L22;
        if (r14 >= r0) goto L20;
        int r4 = r14 + 1;
        byte r16 = r9[r14];
        if ((r16 & 192) != 128) goto L18;
        r12[r2] = (char) (((r15 << 6) ^ r16) ^ Utf8.MASK_2BYTES);
        r10 = r4;
        r2 = r2 + 1;
        goto L7
    L18:
        return -1;
    L20:
        return -1;
    L22:
        if ((r15 >> 4) == (-2)) goto L23;
        if ((r15 >> 3) != (-2)) goto L60;
        if ((r14 + 2) >= r0) goto L60;
        int r5 = r14 + 1;
        byte r17 = r9[r14];
        int r6 = r5 + 1;
        byte r7 = r9[r5];
        int r8 = r6 + 1;
        byte r18 = r9[r6];
        int r19 = (((r15 << 18) ^ (r17 << 12)) ^ (r7 << 6)) ^ (3678080 ^ r18);
        if ((r17 & 192) != 128) goto L60;
        if ((r7 & 192) != 128) goto L60;
        if ((r18 & 192) != 128) goto L60;
        if (r19 < 65536) goto L60;
        if (r19 >= 1114112) goto L60;
        int r110 = r2 + 1;
        r12[r2] = (char) ((r19 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        r2 = r110 + 1;
        r12[r110] = (char) ((r19 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        r10 = r8;
    L60:
        return -1;
    L23:
        int r20 = r14 + 1;
        if (r20 >= r0) goto L43;
        byte r111 = r9[r14];
        int r21 = r20 + 1;
        byte r22 = r9[r20];
        if (r15 != (-32)) goto L30;
        if ((r111 & 224) == 128) goto L43;
    L30:
        if ((r111 & 192) != 128) goto L43;
        if ((r22 & 192) != 128) goto L43;
        char r112 = (char) (((r15 << 12) ^ (r111 << 6)) ^ ((-123008) ^ r22));
        if (r112 >= 55296) goto L37;
    L39:
        boolean r113 = false;
    L40:
        if (r113 == true) goto L41;
        r12[r2] = r112;
        r2 = r2 + 1;
        r10 = r21;
        goto L7
    L41:
        return -1;
    L37:
        if (r112 >= 57344) goto L39;
        r113 = true;
    L43:
        return -1;
    L10:
        r12[r2] = (char) r15;
        r10 = r14;
        r2 = r2 + 1;
        goto L7
    L61:
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16, types: [int] */
    /* JADX WARN: Type inference failed for: r10v24, types: [int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v3, types: [char, int] */
    public static int edu(char[] r9, int r10, int r11, byte[] r12) {
        int r0 = r10 + r11;
        int r1 = 0;
        int r13 = Math.min(r11, r12.length) + 0;
    L4:
        if (r1 >= r13) goto L8;
        char r3 = r9[r10];
        if (r3 >= 128) goto L8;
        r10 = r10 + 1;
        r12[r1] = (byte) r3;
        r1 = r1 + 1;
    L8:
        if (r10 >= r0) goto L40;
        int r14 = r10 + 1;
        char r15 = r9[r10];
        if (r15 < 128(0x80, float:1.8E-43)) goto L11;
        if (r15 < 2048(0x800, float:2.87E-42)) goto L15;
        if (r15 < 55296(0xd800, float:7.7486E-41)) goto L39;
        if (r15 >= 57344(0xe000, float:8.0356E-41)) goto L39;
        int r6 = r14 - 1;
        if (r15 < 55296(0xd800, float:7.7486E-41)) goto L32;
        if (r15 >= 56320(0xdc00, float:7.8921E-41)) goto L32;
        if ((r0 - r6) >= 2) goto L27;
        r15 = -1;
    L36:
        if (r15 >= 0) goto L38;
        int r16 = r1 + 1;
        r12[r1] = Utf8.REPLACEMENT_BYTE;
    L35:
        r1 = r16;
    L16:
        r10 = r14;
        goto L8
    L38:
        int r4 = r1 + 1;
        r12[r1] = (byte) ((r15 >> 18) | 240);
        int r2 = r4 + 1;
        r12[r4] = (byte) (((r15 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        int r5 = r2 + 1;
        r12[r2] = (byte) ((63 & (r15 >> 6)) | TJ.FLAG_FORCESSE3);
        r1 = r5 + 1;
        r12[r5] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
        r14 = r14 + 1;
        goto L16
    L27:
        char r7 = r9[r6 + 1];
        if (r7 < 56320) goto L31;
        if (r7 >= 57344) goto L31;
        r15 = ((r15 << 10) + r7) - 56613888;
    L31:
        r16 = r1 + 1;
        r12[r1] = Utf8.REPLACEMENT_BYTE;
    L32:
        if (r15 < 56320(0xdc00, float:7.8921E-41)) goto L36;
        if (r15 >= 57344(0xe000, float:8.0356E-41)) goto L36;
        r16 = r1 + 1;
        r12[r1] = Utf8.REPLACEMENT_BYTE;
    L39:
        int r8 = r1 + 1;
        r12[r1] = (byte) ((r15 >> 12) | 224);
        int r17 = r8 + 1;
        r12[r8] = (byte) ((63 & (r15 >> 6)) | TJ.FLAG_FORCESSE3);
        int r18 = r17 + 1;
        r12[r17] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
    L12:
        r10 = r14;
        r1 = r18;
        goto L8
    L15:
        int r19 = r1 + 1;
        r12[r1] = (byte) ((r15 >> 6) | 192);
        r1 = r19 + 1;
        r12[r19] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
        goto L16
    L11:
        r18 = r1 + 1;
        r12[r1] = (byte) r15;
        goto L12
    L40:
        return r1;
    }

    public static boolean firstIdentifier(char r2) {
        boolean[] r0 = firstIdentifierFlags;
        if (r2 < r0.length) goto L5;
    L7:
        return false;
    L5:
        if (r0[r2] == false) goto L7;
        return true;
    }

    public static void getChars(byte r4, int r5, char[] r6) {
        if (r4 >= 0) goto L4;
        char r0 = '-';
        int r7 = -r4;
    L5:
        int r1 = (52429 * r7) >>> 19;
        r5 = r5 - 1;
        r6[r5] = digits[r7 - ((r1 << 3) + (r1 << 1))];
        if (r1 == 0) goto L7;
        r7 = r1;
        goto L5
    L7:
        if (r0 == 0) goto L13;
        r6[r5 - 1] = r0;
        return;
    L13:
        return;
    L4:
        r0 = 0;
        r7 = r4;
        goto L5
    }

    public static void getChars(int r4, int r5, char[] r6) {
        if (r4 >= 0) goto L4;
        char r0 = '-';
        r4 = -r4;
    L6:
        if (r4 < 65536) goto L8;
        int r1 = r4 / 100;
        int r7 = r4 - (((r1 << 6) + (r1 << 5)) + (r1 << 2));
        int r8 = r5 - 1;
        r6[r8] = DigitOnes[r7];
        r5 = r8 - 1;
        r6[r5] = DigitTens[r7];
        r4 = r1;
    L8:
        int r2 = (52429 * r4) >>> 19;
        r5 = r5 - 1;
        r6[r5] = digits[r4 - ((r2 << 3) + (r2 << 1))];
        if (r2 == 0) goto L10;
        r4 = r2;
        goto L8
    L10:
        if (r0 == 0) goto L17;
        r6[r5 - 1] = r0;
        return;
    L17:
        return;
    L4:
        r0 = 0;
        goto L6
    }

    public static void getChars(long r7, int r9, char[] r10) {
        if (r7 >= 0) goto L5;
        char r0 = '-';
        r7 = -r7;
    L7:
        if (r7 <= 2147483647L) goto L9;
        long r1 = r7 / 100;
        int r8 = (int) (r7 - (((r1 << 6) + (r1 << 5)) + (r1 << 2)));
        int r11 = r9 - 1;
        r10[r11] = DigitOnes[r8];
        r9 = r11 - 1;
        r10[r9] = DigitTens[r8];
        r7 = r1;
        goto L7
    L9:
        int r12 = (int) r7;
    L11:
        if (r12 < 65536) goto L13;
        int r13 = r12 / 100;
        int r14 = r12 - (((r13 << 6) + (r13 << 5)) + (r13 << 2));
        int r15 = r9 - 1;
        r10[r15] = DigitOnes[r14];
        r9 = r15 - 1;
        r10[r9] = DigitTens[r14];
        r12 = r13;
    L13:
        int r16 = (52429 * r12) >>> 19;
        r9 = r9 - 1;
        r10[r9] = digits[r12 - ((r16 << 3) + (r16 << 1))];
        if (r16 == 0) goto L15;
        r12 = r16;
        goto L13
    L15:
        if (r0 == 0) goto L23;
        r10[r9 - 1] = r0;
        return;
    L23:
        return;
    L5:
        r0 = 0;
        goto L7
    }

    public static String getStringProperty(String r1) {
        String r0 = System.getProperty(r1);     // Catch: SecurityException -> L4
    L5:
        if (r0 == null) goto L7;
        return r0;
    L7:
        return DEFAULT_PROPERTIES.getProperty(r1);
    L4:
        r0 = null;
        goto L5
    }

    public static boolean isIdent(char r2) {
        boolean[] r0 = identifierFlags;
        if (r2 < r0.length) goto L5;
    L7:
        return false;
    L5:
        if (r0[r2] == false) goto L7;
        return true;
    }

    public static boolean isValidJsonpQueryParam(String r5) {
        if (r5 != null) goto L5;
    L17:
        return false;
    L5:
        if (r5.length() == 0) goto L17;
        int r1 = r5.length();
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L15;
        char r3 = r5.charAt(r2);
        if (r3 == '.') goto L14;
        if (isIdent(r3) == true) goto L14;
        return false;
    L14:
        r2 = r2 + 1;
        goto L8
    L15:
        return true;
    }

    public static void loadPropertiesFromFile() {
        InputStream r0 = (InputStream) AccessController.doPrivileged(new AnonymousClass1());
        if (r0 == null) goto L9;
        DEFAULT_PROPERTIES.load(r0);     // Catch: IOException -> L6
        r0.close();     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    public static String readAll(Reader r5) {
        StringBuilder r0 = new StringBuilder();
        char[] r2 = new char[2048];     // Catch: Exception -> L10
    L4:
        int r4 = r5.read(r2, 0, 2048);     // Catch: Exception -> L10
        if (r4 < 0) goto L7;
        r0.append(r2, 0, r4);     // Catch: Exception -> L10
        goto L4
    L7:
        return r0.toString();
    L10:
        e = move-exception;
        throw new JSONException("read string from reader error", e);
    }

    public static int stringSize(int r2) {
        int r0 = 0;
    L3:
        int r1 = sizeTable[r0];
        r0 = r0 + 1;
        if (r2 > r1) goto L3;
        return r0;
    }

    public static int stringSize(long r6) {
        int r0 = 1;
        long r3 = 10;
    L4:
        if (r0 >= 19) goto L9;
        if (r6 < r3) goto L7;
        r3 = r3 * 10;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return 19;
    }
}
