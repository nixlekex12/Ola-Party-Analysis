package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class qi {
    private static final byte[] a = null;
    private static final byte[] b = null;

    public static final enum a extends Enum {
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] f = null;
        private final int a;

        static {
            b = new a("NONE", 0, -1);
            c = new a("DEFAULT", 1, 0);
            d = new a("V2", 2, 1);
            f = a();
        }

        private a(String r1, int r2, int r3) {
            super(r1, r2);
            this.a = r3;
        }

        public static a a(int r1) {
            if (r1 != 0) goto L6;
            return c;
        L6:
            if (r1 != 1) goto L10;
            return d;
        L10:
            return c;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{b, c, d};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) f.clone();
        }

        public int b() {
            return this.a;
        }
    }

    static {
        a = new byte[]{-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};
        byte[] r0 = new byte[32];
        b = r0;
        System.arraycopy(new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, 0, r0, 0, 21);
    }

    private static int a(byte[] r3, byte r4) {
        if (r3 != null) goto L5;
    L14:
        return -1;
    L5:
        if (r3.length == 0) goto L14;
        int r1 = 0;
    L9:
        if (r1 >= r3.length) goto L14;
        if (r3[r1] == r4) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return r1;
    }

    private static String a(String r2) {
        return r2.replace('-', '+').replace('_', '/').replace('*', '=');
    }

    private static String a(String r32, String r33, com.applovin.impl.sdk.k r34) {
        String[] r4 = r32.split(":");
        char r5 = 0;
    L25:
        e = move-exception;
        r34.B().a("AppLovinSdk", "decode", e);
        throw new RuntimeException("UTF-8 encoding not found", e);
    L22:
        e = move-exception;
        com.applovin.impl.sdk.t.b("AppLovinSdk", "Failed to read bytes", e);
        r34.B().a("AppLovinSdk", "decode", e);
        return null;
    L4:
        if ("1".equals(r4[0]) == false) goto L21;
        if (r4.length == 4) goto L8;
        return null;
    L8:
        String r9 = r4[1];     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        String r11 = r4[2];     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        byte[] r6 = b(r4[3]);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        if (r33.endsWith(r11) == true) goto L11;
        return null;
    L11:
        byte[] r12 = a;     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        if (a(r12, r34).equals(r9) == false) goto L19;
        char r10 = ' ';
        byte[] r0 = a(r33.substring(0, 32), r12, r34);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        ByteArrayInputStream r13 = new ByteArrayInputStream(r6);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        char r7 = '\b';
        long r8 = (((((((((r13.read() ^ r0[1]) & 255) << 8) | ((r13.read() ^ r0[0]) & 255)) | (((long) ((r13.read() ^ r0[2]) & 255)) << 16)) | (((long) ((r13.read() ^ r0[3]) & 255)) << 24)) | (((long) ((r13.read() ^ r0[4]) & 255)) << 32)) | (((long) ((r13.read() ^ r0[5]) & 255)) << 40)) | (((long) ((r13.read() ^ r0[6]) & 255)) << 48)) | (((long) ((r13.read() ^ r0[7]) & 255)) << 56);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        ByteArrayOutputStream r14 = new ByteArrayOutputStream();     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        byte[] r15 = new byte[8];     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        int r22 = r13.read(r15);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        int r16 = 0;
    L14:
        if (r22 < 0) goto L16;
        ByteArrayInputStream r23 = r13;
        long r17 = ((long) r16) + r8;     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        long r18 = (r17 ^ (r17 >> 33)) * (-4417276706812531889L);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        long r19 = (r18 ^ (r18 >> 29)) * (-8796714831421723037L);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        long r110 = r19 ^ (r19 >> r10);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r15[r5] ^ r0[r16 % r0.length])) ^ (r110 & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r0[(r16 + 1) % r0.length] ^ r15[1])) ^ ((r110 >> r7) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r0[(r16 + 2) % r0.length] ^ r15[2])) ^ ((r110 >> 16) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r15[3] ^ r0[(r16 + 3) % r0.length])) ^ ((r110 >> 24) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r0[(r16 + 4) % r0.length] ^ r15[4])) ^ ((r110 >> 32) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        long r28 = r8;
        r14.write((byte) (((long) (r0[(r16 + 5) % r0.length] ^ r15[5])) ^ ((r110 >> 40) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r0[(r16 + 6) % r0.length] ^ r15[6])) ^ ((r110 >> 48) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r14.write((byte) (((long) (r15[7] ^ r0[(r16 + 7) % r0.length])) ^ ((r110 >> 56) & 255)));     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r16 = r16 + 8;     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r13 = r23;
        r22 = r23.read(r15);     // Catch: IOException -> L22 UnsupportedEncodingException -> L25
        r8 = r28;
        r7 = '\b';
        r5 = 0;
        r10 = ' ';
        goto L14
    L16:
        return new String(r14.toByteArray(), "UTF-8").trim();
    L19:
        return null;
    L21:
        return null;
    }

    private static String a(byte[] r2) {
        return new String(r2, "UTF-8").replace('+', '-').replace('/', '_').replace('=', '*');
    }

    private static String a(byte[] r2, com.applovin.impl.sdk.k r3) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-1");     // Catch: NoSuchAlgorithmException -> L4
        r0.update(r2);     // Catch: NoSuchAlgorithmException -> L4
        return StringUtils.toHexString(r0.digest());
    L4:
        e = move-exception;
        r3.B().a("AppLovinSdk", "SHA1", e);
        throw new RuntimeException("SHA-1 algorithm not found", e);
    }

    private static String a(byte[] r9, String r10, com.applovin.impl.sdk.k r11) {
        int r3 = c(r9, r10, r11);     // Catch: IOException -> L11 UnsupportedEncodingException -> L14
        if (r3 != 0) goto L6;
        return null;
    L6:
        byte[] r12 = Arrays.copyOfRange(r9, r3, r9.length);     // Catch: IOException -> L11 UnsupportedEncodingException -> L14
        if (r12.length >= 16) goto L9;
        return null;
    L9:
        long r5 = zp.a(r12, 8);     // Catch: IOException -> L11 UnsupportedEncodingException -> L14
        byte[] r13 = a(r10.substring(0, 32), b, r11);     // Catch: IOException -> L11 UnsupportedEncodingException -> L14
        long r6 = r5 ^ zp.c(r13);     // Catch: IOException -> L11 UnsupportedEncodingException -> L14
        return new String(zp.d(a(Arrays.copyOfRange(r12, 16, r12.length), r6, r13)), "UTF-8");
    L14:
        e = move-exception;
        r11.B().a("AppLovinSdk", "decode2", e);
        throw new RuntimeException("UTF-8 encoding not found", e);
    L11:
        e = move-exception;
        com.applovin.impl.sdk.t.b("AppLovinSdk", "Failed to ungzip decode", e);
        r11.B().a("AppLovinSdk", "decode2", e);
        return null;
    }

    public static byte[] a(String r7, long r8, a r10, String r11, com.applovin.impl.sdk.k r12) {
        if (r11 == null) goto L22;
        if (r11.length() < 80) goto L20;
        if (TextUtils.isEmpty(r7) == false) goto L10;
        return new byte[0];
    L10:
        if (a.b != r10) goto L14;
        return r7.getBytes();
    L14:
        if (a.d != r10) goto L18;
        return a(r7, r8, false, r11, r12);
    L18:
        return a(r7, r8, r11, r12);
    L20:
        throw new IllegalArgumentException("SDK key is too short");
    L22:
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static byte[] a(String r22, long r23, String r25, com.applovin.impl.sdk.k r26) {
        char r4 = ' ';
        String r5 = r25.substring(32);     // Catch: UnsupportedEncodingException -> L41
        String r0 = r25.substring(0, 32);     // Catch: UnsupportedEncodingException -> L41
        byte[] r7 = r22.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L41
        byte[] r1 = a(r0, a, r26);     // Catch: UnsupportedEncodingException -> L41
        ByteArrayOutputStream r8 = new ByteArrayOutputStream();     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) (r23 & 255)) ^ r1[0]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 8) & 255)) ^ r1[1]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 16) & 255)) ^ r1[2]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 24) & 255)) ^ r1[3]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 32) & 255)) ^ r1[4]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 40) & 255)) ^ r1[5]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 48) & 255)) ^ r1[6]);     // Catch: UnsupportedEncodingException -> L41
        r8.write(((byte) ((r23 >> 56) & 255)) ^ r1[7]);     // Catch: UnsupportedEncodingException -> L41
        int r14 = 0;
    L5:
        if (r14 >= r7.length) goto L39;
        long r12 = r23 + ((long) r14);     // Catch: UnsupportedEncodingException -> L41
        long r13 = (r12 ^ (r12 >> 33)) * (-4417276706812531889L);     // Catch: UnsupportedEncodingException -> L41
        long r15 = (r13 ^ (r13 >> 29)) * (-8796714831421723037L);     // Catch: UnsupportedEncodingException -> L41
        long r16 = r15 ^ (r15 >> r4);     // Catch: UnsupportedEncodingException -> L41
        if (r14 < r7.length) goto L9;
        byte r6 = 0;
    L10:
        String r19 = r5;
        r8.write((byte) (((long) (r6 ^ r1[r14 % r1.length])) ^ (r16 & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r9 = r14 + 1;     // Catch: UnsupportedEncodingException -> L41
        if (r9 < r7.length) goto L13;
        byte r10 = 0;
    L14:
        r8.write((byte) (((long) (r1[r9 % r1.length] ^ r10)) ^ ((r16 >> 8) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r11 = r14 + 2;     // Catch: UnsupportedEncodingException -> L41
        if (r11 < r7.length) goto L17;
        byte r17 = 0;
    L18:
        r8.write((byte) (((long) (r1[r11 % r1.length] ^ r17)) ^ ((r16 >> 16) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r18 = r14 + 3;     // Catch: UnsupportedEncodingException -> L41
        if (r18 < r7.length) goto L21;
        byte r20 = 0;
    L22:
        r8.write((byte) (((long) (r1[r18 % r1.length] ^ r20)) ^ ((r16 >> 24) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r21 = r14 + 4;     // Catch: UnsupportedEncodingException -> L41
        if (r21 < r7.length) goto L25;
        byte r24 = 0;
    L26:
        r8.write((byte) (((long) (r1[r21 % r1.length] ^ r24)) ^ ((r16 >> 32) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r27 = r14 + 5;     // Catch: UnsupportedEncodingException -> L41
        if (r27 < r7.length) goto L29;
        byte r28 = 0;
    L30:
        r8.write((byte) (((long) (r1[r27 % r1.length] ^ r28)) ^ ((r16 >> 40) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r29 = r14 + 6;     // Catch: UnsupportedEncodingException -> L41
        if (r29 < r7.length) goto L33;
        byte r30 = 0;
    L34:
        r8.write((byte) (((long) (r1[r29 % r1.length] ^ r30)) ^ ((r16 >> 48) & 255)));     // Catch: UnsupportedEncodingException -> L41
        int r31 = r14 + 7;     // Catch: UnsupportedEncodingException -> L41
        if (r31 < r7.length) goto L37;
        byte r32 = 0;
    L38:
        r8.write((byte) (((long) (r1[r31 % r1.length] ^ r32)) ^ ((r16 >> 56) & 255)));     // Catch: UnsupportedEncodingException -> L41
        r14 = r14 + 8;     // Catch: UnsupportedEncodingException -> L41
        r5 = r19;
        r4 = ' ';
        goto L5
    L37:
        r32 = r7[r31];     // Catch: UnsupportedEncodingException -> L41
        goto L38
    L33:
        r30 = r7[r29];     // Catch: UnsupportedEncodingException -> L41
        goto L34
    L29:
        r28 = r7[r27];     // Catch: UnsupportedEncodingException -> L41
        goto L30
    L25:
        r24 = r7[r21];     // Catch: UnsupportedEncodingException -> L41
        goto L26
    L21:
        r20 = r7[r18];     // Catch: UnsupportedEncodingException -> L41
        goto L22
    L17:
        r17 = r7[r11];     // Catch: UnsupportedEncodingException -> L41
        goto L18
    L13:
        r10 = r7[r9];     // Catch: UnsupportedEncodingException -> L41
        goto L14
    L9:
        r6 = r7[r14];     // Catch: UnsupportedEncodingException -> L41
        goto L10
    L39:
        String r110 = r5;
        String r2 = c(r8.toByteArray());     // Catch: UnsupportedEncodingException -> L41
        return ("1:" + a(a, r26) + ":" + r110 + ":" + r2).getBytes("UTF-8");
    L41:
        e = move-exception;
        r26.B().a("AppLovinSdk", "encode", e);
        return null;
    }

    private static byte[] a(String r10, long r11, boolean r13, String r14, com.applovin.impl.sdk.k r15) {
        byte[] r12 = r10.getBytes("UTF-8");     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        int r2 = r12.length;     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        String r4 = r14.substring(32);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        String r16 = r14.substring(0, 32);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        byte[] r3 = b;     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        byte[] r17 = a(r16, r3, r15);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        long r6 = zp.c(r17) ^ r11;     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        byte[] r5 = String.format("2:%s:%s:", new Object[]{a(r3, r15), r4}).getBytes();     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        ByteBuffer r7 = ByteBuffer.allocate(16);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r7.order(ByteOrder.LITTLE_ENDIAN);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r7.putLong(r2);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r7.putLong(r6);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r7.flip();     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        byte[] r18 = a(zp.a(r12), r11, r17);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        if (r13 == false) goto L6;
        byte[] r19 = c(r7.array()).getBytes();     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        byte[] r110 = c(r18).getBytes();     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        ByteBuffer r111 = ByteBuffer.allocate((r5.length + r19.length) + r110.length);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r5);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r19);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r110);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
    L7:
        r111.flip();     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        return r111.array();
    L6:
        r111 = ByteBuffer.allocate((r5.length + r7.remaining()) + r18.length);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r5);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r7);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
        r111.put(r18);     // Catch: IOException -> L9 UnsupportedEncodingException -> L12
    L12:
        e = move-exception;
        r15.B().a("AppLovinSdk", "encode2", e);
        throw new RuntimeException("UTF-8 encoding not found", e);
    L9:
        e = move-exception;
        r15.B().a("AppLovinSdk", "encode2", e);
        return null;
    }

    private static byte[] a(String r1, byte[] r2, com.applovin.impl.sdk.k r3) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L4
        r0.update(r2);     // Catch: NoSuchAlgorithmException -> L4
        r0.update(r1.getBytes("UTF-8"));     // Catch: NoSuchAlgorithmException -> L4
        return r0.digest();
    L4:
        e = move-exception;
        r3.B().a("AppLovinSdk", "SHA256", e);
        throw new RuntimeException("SHA-256 algorithm not found", e);
    }

    private static byte[] a(byte[] r11, long r12, byte[] r14) {
        byte[] r0 = Arrays.copyOf(r11, r11.length);
        int r1 = 0;
        long r2 = r12;
    L4:
        if (r1 >= r11.length) goto L9;
        int r4 = r1 % 8;
        if (r4 != 0) goto L8;
        long r3 = ((long) r1) + r12;
        long r5 = (r3 ^ (r3 >>> 33)) * (-4417276706812531889L);
        long r6 = (r5 ^ (r5 >>> 29)) * (-8796714831421723037L);
        r2 = r6 ^ (r6 >>> 32);
    L8:
        byte r7 = r0[r1];
        r0[r1] = (byte) (((long) r7) ^ (((r2 >> (r4 * 8)) & 255) ^ ((long) r14[r1 % r14.length])));
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    public static a b(byte[] r1) {
        if (r1 == null) goto L17;
        if (r1.length == 0) goto L17;
        char r2 = (char) r1[0];
        if (r2 != '2') goto L11;
        return a.d;
    L11:
        if (r2 != '{') goto L15;
        return a.b;
    L15:
        return a.c;
    L17:
        return a.b;
    }

    public static String b(String r7, long r8, a r10, String r11, com.applovin.impl.sdk.k r12) {
        if (r11 == null) goto L23;
        if (r11.length() < 80) goto L21;
        if (TextUtils.isEmpty(r7) == false) goto L9;
        return r7;
    L9:
        if (a.b != r10) goto L12;
        return r7;
    L12:
        if (a.d != r10) goto L14;
        byte[] r9 = a(r7, r8, true, r11, r12);
    L15:
        if (r9 != null) goto L17;
        return null;
    L17:
        return new String(r9);
    L14:
        r9 = a(r7, r8, r11, r12);
        goto L15
    L21:
        throw new IllegalArgumentException("SDK key is too short");
    L23:
        throw new IllegalArgumentException("No SDK key specified");
    }

    public static String b(byte[] r2, String r3, com.applovin.impl.sdk.k r4) {
        if (r3 == null) goto L25;
        if (r3.length() < 80) goto L23;
        if (r2 != null) goto L9;
        return null;
    L9:
        if (r2.length != 0) goto L12;
        return "";
    L12:
        a r0 = b(r2);
        if (a.b != r0) goto L17;
        return new String(r2);
    L17:
        if (r0 != a.d) goto L21;
        return a(r2, r3, r4);
    L21:
        return a(new String(r2), r3, r4);
    L23:
        throw new IllegalArgumentException("SDK key is too short");
    L25:
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static byte[] b(String r1) {
        return Base64.decode(a(r1), 0);
    }

    private static int c(byte[] r5, String r6, com.applovin.impl.sdk.k r7) {
        if (r5 != null) goto L5;
    L29:
        return 0;
    L5:
        if (r5.length == 0) goto L29;
        if (TextUtils.isEmpty(r6) == true) goto L29;
        int r1 = a(r5, (byte) 58);
        if (r1 >= 0) goto L12;
        return 0;
    L12:
        byte[] r8 = a(b, r7).getBytes();
        int r2 = r1 + 1;
        int r3 = r8.length + r2;
        if (r5.length <= r3) goto L29;
        if (r5[r3] != 58) goto L29;
        int r4 = r3 + 55;
        if (r5.length <= r4) goto L29;
        if (r5[r4] != 58) goto L29;
        if (Arrays.equals(Arrays.copyOfRange(r5, r2, r8.length + r2), r8) == true) goto L25;
        return 0;
    L25:
        int r9 = r3 + 56;
        if ((r3 + 64) <= r5.length) goto L28;
        return 0;
    L28:
        return r9;
    }

    private static String c(byte[] r1) {
        return a(Base64.encode(r1, 2));
    }
}
