package com.yy.base.utils;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static String a = "";
    private static String b = "";
    private static String c = "";
    private static String d = "";

    static abstract class a {
        public byte[] a;
        public int b;

        a() {
        }
    }

    /* JADX INFO: renamed from: com.yy.base.utils.b$b, reason: collision with other inner class name */
    static class C0845b extends a {
        private static final int[] f = null;
        private static final int[] g = null;
        private final int[] c;
        private int d;
        private int e;

        static {
            f = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
            g = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        }

        public C0845b(int r1, byte[] r2) {
            this.a = r2;
            if ((r1 & 8) != 0) goto L5;
            int[] r3 = f;
        L6:
            this.c = r3;
            this.d = 0;
            this.e = 0;
            return;
        L5:
            r3 = g;
            goto L6
        }

        public boolean a(byte[] r17, int r18, int r19, boolean r20) {
            int r1 = this.d;
            if (r1 != 6) goto L5;
            return false;
        L5:
            int r4 = r19 + r18;
            int r5 = this.e;
            byte[] r6 = this.a;
            int[] r7 = this.c;
            int r8 = r5;
            int r9 = 0;
            int r10 = r1;
            int r2 = r18;
        L7:
            if (r2 >= r4) goto L60;
            if (r10 != 0) goto L16;
        L9:
            int r14 = r2 + 4;
            if (r14 > r4) goto L14;
            r8 = (((r7[r17[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 18) | (r7[r17[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 12)) | (r7[r17[r2 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 6)) | r7[r17[r2 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (r8 < 0) goto L14;
            r6[r9 + 2] = (byte) r8;
            r6[r9 + 1] = (byte) (r8 >> 8);
            r6[r9] = (byte) (r8 >> 16);
            r9 = r9 + 3;
            r2 = r14;
        L14:
            if (r2 >= r4) goto L60;
        L16:
            int r15 = r2 + 1;
            int r3 = r7[r17[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (r10 == 0) goto L54;
            if (r10 == 1) goto L48;
            if (r10 == 2) goto L41;
            if (r10 == 3) goto L34;
            if (r10 == 4) goto L29;
            if (r10 != 5) goto L59;
            if (r3 == (-1)) goto L59;
        L26:
            this.d = 6;
            return false;
        L59:
            r2 = r15;
            goto L7
        L29:
            if (r3 != (-2)) goto L31;
            r10 = r10 + 1;
            goto L59
        L31:
            if (r3 == (-1)) goto L59;
            this.d = 6;
            return false;
        L34:
            if (r3 < 0) goto L36;
            int r11 = r3 | (r8 << 6);
            r6[r9 + 2] = (byte) r11;
            r6[r9 + 1] = (byte) (r11 >> 8);
            r6[r9] = (byte) (r11 >> 16);
            r9 = r9 + 3;
            r8 = r11;
            r10 = 0;
            goto L59
        L36:
            if (r3 != (-2)) goto L38;
            r6[r9 + 1] = (byte) (r8 >> 2);
            r6[r9] = (byte) (r8 >> 10);
            r9 = r9 + 2;
            r10 = 5;
            goto L59
        L38:
            if (r3 == (-1)) goto L59;
        L39:
            this.d = 6;
            return false;
        L41:
            if (r3 >= 0) goto L49;
            if (r3 != (-2)) goto L45;
            r6[r9] = (byte) (r8 >> 4);
            r9 = r9 + 1;
            r10 = 4;
            goto L59
        L45:
            if (r3 == (-1)) goto L59;
        L49:
            r3 = r3 | (r8 << 6);
        L55:
            r10 = r10 + 1;
            r8 = r3;
            goto L59
        L48:
            if (r3 >= 0) goto L49;
            if (r3 == (-1)) goto L59;
            this.d = 6;
            return false;
        L54:
            if (r3 >= 0) goto L55;
            if (r3 == (-1)) goto L59;
            this.d = 6;
            return false;
        L60:
            if (r20 == true) goto L64;
            this.d = r10;
            this.e = r8;
        L62:
            this.b = r9;
            return true;
        L64:
            if (r10 == 1) goto L39;
            if (r10 == 2) goto L70;
            if (r10 == 3) goto L69;
            if (r10 == 4) goto L39;
        L71:
            this.d = r10;
            goto L62
        L69:
            int r12 = r9 + 1;
            r6[r9] = (byte) (r8 >> 10);
            r9 = r12 + 1;
            r6[r12] = (byte) (r8 >> 2);
            goto L71
        L70:
            r6[r9] = (byte) (r8 >> 4);
            r9 = r9 + 1;
            goto L71
        }
    }

    static class c extends a {
        private static final byte[] j = null;
        private static final byte[] k = null;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        private final byte[] f;
        private final byte[] g;
        int h;
        private int i;

        static {
            j = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
            k = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        }

        public c(int r4, byte[] r5) {
            this.a = r5;
            boolean r1 = true;
            if ((r4 & 1) != 0) goto L5;
            boolean r6 = true;
        L6:
            this.c = r6;
            if ((r4 & 2) != 0) goto L9;
            boolean r7 = true;
        L10:
            this.d = r7;
            if ((r4 & 4) != 0) goto L14;
            r1 = false;
        L14:
            this.e = r1;
            if ((r4 & 8) != 0) goto L17;
            byte[] r8 = j;
        L18:
            this.g = r8;
            this.f = new byte[2];
            this.h = 0;
            if (r7 == false) goto L21;
            int r9 = 19;
        L22:
            this.i = r9;
            return;
        L21:
            r9 = -1;
            goto L22
        L17:
            r8 = k;
            goto L18
        L9:
            r7 = false;
            goto L10
        L5:
            r6 = false;
            goto L6
        }

        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            byte[] r1 = this.g;
            byte[] r2 = this.a;
            int r3 = this.i;
            int r4 = r20 + r19;
            int r5 = this.h;
            int r7 = 0;
            if (r5 == 1) goto L10;
            if (r5 != 2) goto L12;
            int r6 = r19 + 1;
            if (r6 > r4) goto L12;
            byte[] r10 = this.f;
            int r11 = (((r10[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r10[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | (r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.h = 0;
            int r12 = r6;
        L14:
            if (r11 == (-1)) goto L24;
            r2[0] = r1[(r11 >> 18) & 63];
            r2[1] = r1[(r11 >> 12) & 63];
            r2[2] = r1[(r11 >> 6) & 63];
            r2[3] = r1[r11 & 63];
            r3 = r3 - 1;
            if (r3 == 0) goto L18;
            int r8 = 4;
        L25:
            int r13 = r12 + 3;
            if (r13 > r4) goto L34;
            int r9 = (((r18[r12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r18[r12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | (r18[r12 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            r2[r8] = r1[(r9 >> 18) & 63];
            r2[r8 + 1] = r1[(r9 >> 12) & 63];
            r2[r8 + 2] = r1[(r9 >> 6) & 63];
            r2[r8 + 3] = r1[r9 & 63];
            r8 = r8 + 4;
            r3 = r3 - 1;
            if (r3 == 0) goto L30;
            r12 = r13;
            goto L25
        L30:
            if (this.e == false) goto L32;
            int r14 = r8 + 1;
            r2[r8] = 13;
        L32:
            r2[r14] = 10;
            r8 = r14 + 1;
            r12 = r13;
        L22:
            r3 = 19;
            goto L25
        L86:
            r2[r8] = 10;
            r8 = r8 + 1;
            r12 = r13;
            goto L22
        L34:
            if (r21 == false) goto L79;
            int r15 = this.h;
            if ((r12 - r15) != (r4 - 1)) goto L51;
            if (r15 <= 0) goto L39;
            byte r16 = this.f[0];
            r7 = 1;
        L40:
            int r17 = (r16 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
            this.h = r15 - r7;
            int r22 = r8 + 1;
            r2[r8] = r1[(r17 >> 6) & 63];
            r8 = r22 + 1;
            r2[r22] = r1[r17 & 63];
            if (this.c == false) goto L44;
            int r23 = r8 + 1;
            r2[r8] = 61;
            r8 = r23 + 1;
            r2[r23] = 61;
        L44:
            if (this.d == true) goto L46;
        L84:
            this.b = r8;
            this.i = r3;
            return true;
        L46:
            if (this.e == false) goto L48;
            r2[r8] = 13;
            r8 = r8 + 1;
        L48:
            int r24 = r8 + 1;
            r2[r8] = 10;
        L49:
            r8 = r24;
            goto L84
        L39:
            r16 = r18[r12];
            goto L40
        L51:
            if ((r12 - r15) != (r4 - 2)) goto L70;
            if (r15 <= 1) goto L54;
            byte r25 = this.f[0];
            r7 = 1;
        L55:
            int r26 = (r25 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
            if (r15 <= 0) goto L58;
            int r110 = r7 + 1;
            byte r27 = this.f[r7];
        L59:
            int r28 = r26 | ((r27 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2);
            this.h = r15 - r110;
            int r29 = r8 + 1;
            r2[r8] = r1[(r28 >> 12) & 63];
            int r30 = r29 + 1;
            r2[r29] = r1[(r28 >> 6) & 63];
            int r31 = r30 + 1;
            r2[r30] = r1[r28 & 63];
            if (this.c == false) goto L63;
            r2[r31] = 61;
            r31 = r31 + 1;
        L63:
            if (this.d == true) goto L65;
        L68:
            r8 = r31;
            goto L84
        L65:
            if (this.e == false) goto L67;
            r2[r31] = 13;
            r31 = r31 + 1;
        L67:
            r2[r31] = 10;
            r31 = r31 + 1;
            goto L68
        L58:
            byte r111 = r18[r12];
            r110 = r7;
            r27 = r111;
            goto L59
        L54:
            byte r112 = r18[r12];
            r12 = r12 + 1;
            r25 = r112;
            goto L55
        L70:
            if (this.d == false) goto L84;
            if (r8 <= 0) goto L84;
            if (r3 == 19) goto L84;
            if (this.e == false) goto L77;
            r2[r8] = 13;
            r8 = r8 + 1;
        L77:
            r24 = r8 + 1;
            r2[r8] = 10;
            goto L49
        L79:
            if (r12 != (r4 - 1)) goto L82;
            byte[] r32 = this.f;
            int r33 = this.h;
            this.h = r33 + 1;
            r32[r33] = r18[r12];
            goto L84
        L82:
            if (r12 != (r4 - 2)) goto L84;
            byte[] r34 = this.f;
            int r35 = this.h;
            int r36 = r35 + 1;
            r34[r35] = r18[r12];
            this.h = r36 + 1;
            r34[r36] = r18[r12 + 1];
            goto L84
        L18:
            if (this.e == false) goto L20;
            int r37 = 5;
            r2[4] = 13;
        L21:
            r8 = r37 + 1;
            r2[r37] = 10;
            goto L22
        L20:
            r37 = 4;
            goto L21
        L24:
            r8 = 0;
        L12:
            r12 = r19;
            r11 = -1;
            goto L14
        L10:
            if ((r19 + 2) > r4) goto L12;
            int r113 = r19 + 1;
            r12 = r113 + 1;
            r11 = (r18[r113] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((this.f[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
            this.h = 0;
            goto L14
        }
    }

    static {
    }

    public static byte[] a(String r0, int r1) {
        if (r0 != null) goto L6;
        return new byte[0];
    L6:
        return b(r0.getBytes(), r1);
    }

    public static byte[] b(byte[] r2, int r3) {
        if (r2 != null) goto L7;
        return new byte[0];
    L7:
        return c(r2, 0, r2.length, r3);
    }

    public static byte[] c(byte[] r3, int r4, int r5, int r6) {
        if (r3 == null) goto L5;
        C0845b r1 = new C0845b(r6, new byte[(r5 * 3) / 4]);
        if (r1.a(r3, r4, r5, true) == false) goto L14;
        int r7 = r1.b;
        byte[] r8 = r1.a;
        if (r7 != r8.length) goto L11;
        return r8;
    L11:
        byte[] r9 = new byte[r7];
        System.arraycopy(r8, 0, r9, 0, r7);
        return r9;
    L14:
        throw new IllegalArgumentException("bad base-64");
    L5:
        return new byte[0];
    }

    public static byte[] d(byte[] r2, int r3) {
        return e(r2, 0, r2.length, r3);
    }

    public static byte[] e(byte[] r5, int r6, int r7, int r8) {
        c r0 = new c(r8, null);
        int r9 = (r7 / 3) * 4;
        int r2 = 2;
        if (r0.c == true) goto L5;
        int r1 = r7 % 3;
        if (r1 == 1) goto L12;
        if (r1 != 2) goto L14;
        r9 = r9 + 3;
    L14:
        if (r0.d == false) goto L21;
        if (r7 <= 0) goto L21;
        int r3 = ((r7 - 1) / 57) + 1;
        if (r0.e == true) goto L20;
        r2 = 1;
    L20:
        r9 = r9 + (r3 * r2);
    L21:
        r0.a = new byte[r9];
        r0.a(r5, r6, r7, true);
        return r0.a;
    L12:
        r9 = r9 + 2;
        goto L14
    L5:
        if ((r7 % 3) <= 0) goto L14;
        r9 = r9 + 4;
        goto L14
    }

    public static String f(byte[] r1, int r2) {
        return new String(d(r1, r2), "US-ASCII");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public static String g(String r4) {
        if (i(r4) == true) goto L16;
        if (r4 != null) goto L13;
        return "";
    L13:
        return new String(Base64.encode(r4.getBytes("utf-8"), 2), "utf-8");
    L8:
        e = move-exception;
        e.printStackTrace();
        return r4;
    L16:
        return r4;
    }

    public static String h(String r5) {
        String r0 = a;
        monitor-enter(r0);
        String r1 = "";
        if (p1.G(b) == false) goto L17;
        if (p1.G(a) == false) goto L17;
        if (p1.k(r5, b) == false) goto L17;
        if (com.yy.base.a.b == false) goto L13;
        com.yy.base.a.l("Base64Util", "命中缓存：%s", new Object[]{r5});     // Catch: Throwable -> L43
    L13:
        String r6 = a;     // Catch: Throwable -> L43
        monitor-exit(r0);     // Catch: Throwable -> L43
        return r6;
    L17:
        if (p1.G(d) == true) goto L19;
    L28:
        if (r5 != null) goto L30;
    L41:
        monitor-exit(r0);     // Catch: Throwable -> L43
        return r1;
    L30:
        if (p1.G(r5) == false) goto L41;
        if (i(r5) == true) goto L46;
        r1 = r5;
    L40:
        c = a;     // Catch: Throwable -> L43
        d = b;     // Catch: Throwable -> L43
        a = r1;     // Catch: Throwable -> L43
        b = r5;     // Catch: Throwable -> L43
        goto L41
    L46:
        r1 = new String(Base64.decode(r5, 2), "utf-8");     // Catch: Exception -> L35 Throwable -> L43
    L35:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L43
        return r5;
    L19:
        if (p1.G(c) == false) goto L28;
        if (p1.k(r5, d) == false) goto L28;
        if (com.yy.base.a.b == false) goto L25;
        com.yy.base.a.l("Base64Util", "命中缓存：%s", new Object[]{r5});     // Catch: Throwable -> L43
    L25:
        String r7 = c;     // Catch: Throwable -> L43
        monitor-exit(r0);     // Catch: Throwable -> L43
        return r7;
    L43:
        th = move-exception;
        throw th;
    }

    public static boolean i(String r4) {
        if (f(new String(a(r4, 2)).getBytes(), 2).equals(r4) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public static void j() {
        String r0 = a;
        monitor-enter(r0);
        c = "";     // Catch: Throwable -> L7
        d = "";     // Catch: Throwable -> L7
        a = "";     // Catch: Throwable -> L7
        b = "";     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
