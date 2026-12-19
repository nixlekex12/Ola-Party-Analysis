package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class uf {
    public static final byte[] a = null;
    public static final float[] b = null;
    private static final Object c = null;
    private static int[] d;

    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int r1, int r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final float g;
        public final boolean h;
        public final boolean i;
        public final int j;
        public final int k;
        public final int l;
        public final boolean m;

        public b(int r1, int r2, int r3, int r4, int r5, int r6, float r7, boolean r8, boolean r9, int r10, int r11, int r12, boolean r13) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
            this.k = r11;
            this.l = r12;
            this.m = r13;
        }
    }

    static {
        a = new byte[]{0, 0, 0, 1};
        b = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        c = new Object();
        d = new int[10];
    }

    public static int a(byte[] r0, int r1) {
        return (r0[r1 + 3] & 126) >> 1;
    }

    private static int a(byte[] r2, int r3, int r4) {
    L3:
        if (r3 >= (r4 - 2)) goto L12;
        if (r2[r3] != 0) goto L11;
        if (r2[r3 + 1] != 0) goto L11;
        if (r2[r3 + 2] != 3) goto L11;
        return r3;
    L11:
        r3 = r3 + 1;
        goto L3
    L12:
        return r4;
    }

    public static int a(byte[] r8, int r9, int r10, boolean[] r11) {
        int r0 = r10 - r9;
        boolean r1 = false;
        if (r0 < 0) goto L5;
        boolean r3 = true;
    L6:
        a1.b(r3);
        if (r0 != 0) goto L10;
        return r10;
    L10:
        if (r11[0] == false) goto L14;
        a(r11);
        return r9 - 3;
    L14:
        if (r0 > 1) goto L16;
    L21:
        if (r0 > 2) goto L23;
    L30:
        int r4 = r10 - 1;
        int r12 = r9 + 2;
    L31:
        if (r12 >= r4) goto L44;
        byte r5 = r8[r12];
        if ((r5 & 254) != 0) goto L43;
        int r6 = r12 - 2;
        if (r8[r6] == 0) goto L38;
    L42:
        r12 = r12 - 2;
        goto L43
    L38:
        if (r8[r12 - 1] != 0) goto L42;
        if (r5 != 1) goto L42;
        a(r11);
        return r6;
    L43:
        r12 = r12 + 3;
        goto L31
    L44:
        if (r0 > 2) goto L46;
        if (r0 != 2) goto L61;
        if (r11[2] == true) goto L56;
    L65:
        boolean r13 = false;
    L66:
        r11[0] = r13;
        if (r0 <= 1) goto L74;
        if (r8[r10 - 2] == 0) goto L71;
    L78:
        boolean r14 = false;
    L79:
        r11[1] = r14;
        if (r8[r4] != 0) goto L82;
        r1 = true;
    L82:
        r11[2] = r1;
        return r10;
    L71:
        if (r8[r4] != 0) goto L78;
    L77:
        r14 = true;
        goto L79
    L74:
        if (r11[2] == false) goto L78;
        if (r8[r4] != 0) goto L78;
    L56:
        if (r8[r10 - 2] != 0) goto L65;
        if (r8[r4] != 1) goto L65;
    L64:
        r13 = true;
        goto L66
    L61:
        if (r11[1] == false) goto L65;
        if (r8[r4] != 1) goto L65;
    L46:
        if (r8[r10 - 3] != 0) goto L65;
        if (r8[r10 - 2] != 0) goto L65;
        if (r8[r4] != 1) goto L65;
    L23:
        if (r11[2] == false) goto L30;
        if (r8[r9] != 0) goto L30;
        if (r8[r9 + 1] != 1) goto L30;
        a(r11);
        return r9 - 1;
    L16:
        if (r11[1] == false) goto L21;
        if (r8[r9] != 1) goto L21;
        a(r11);
        return r9 - 2;
    L5:
        r3 = false;
        goto L6
    }

    private static void a(zg r3, int r4) {
        int r0 = 8;
        int r1 = 8;
        int r2 = 0;
    L3:
        if (r2 >= r4) goto L10;
        if (r0 == 0) goto L6;
        r0 = ((r3.e() + r1) + 256) % 256;
    L6:
        if (r0 == 0) goto L9;
        r1 = r0;
    L9:
        r2 = r2 + 1;
        goto L3
    }

    public static void a(ByteBuffer r9) {
        int r0 = r9.position();
        int r2 = 0;
        int r3 = 0;
    L3:
        int r4 = r2 + 1;
        if (r4 >= r0) goto L18;
        int r5 = r9.get(r2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 == 3) goto L8;
        if (r5 != 0) goto L15;
        r3 = r3 + 1;
    L15:
        if (r5 == 0) goto L17;
        r3 = 0;
    L17:
        r2 = r4;
        goto L3
    L8:
        if (r5 != 1) goto L15;
        if ((r9.get(r4) & 31) != 7) goto L15;
        ByteBuffer r6 = r9.duplicate();
        r6.position(r2 - 3);
        r6.limit(r0);
        r9.position(0);
        r9.put(r6);
        return;
    L18:
        r9.clear();
    }

    public static void a(boolean[] r2) {
        r2[0] = false;
        r2[1] = false;
        r2[2] = false;
    }

    public static boolean a(String r3, byte r4) {
        if ("video/avc".equals(r3) == false) goto L7;
        if ((r4 & 31) != 6) goto L7;
        return true;
    L7:
        if ("video/hevc".equals(r3) == true) goto L9;
    L11:
        return false;
    L9:
        if (((r4 & 126) >> 1) != 39) goto L11;
        return true;
    }

    public static int b(byte[] r0, int r1) {
        return r0[r1 + 3] & 31;
    }

    public static a b(byte[] r1, int r2, int r3) {
        zg r0 = new zg(r1, r2, r3);
        r0.d(8);
        int r4 = r0.f();
        int r5 = r0.f();
        r0.g();
        return new a(r4, r5, r0.c());
    }

    public static int c(byte[] r8, int r9) {
        Object r0 = c;
        monitor-enter(r0);
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r2 >= r9) goto L14;
        r2 = a(r8, r2, r9);     // Catch: Throwable -> L12
        if (r2 >= r9) goto L5;
        int[] r4 = d;     // Catch: Throwable -> L12
        if (r4.length > r3) goto L11;
        d = Arrays.copyOf(r4, r4.length * 2);     // Catch: Throwable -> L12
    L11:
        d[r3] = r2;     // Catch: Throwable -> L12
        r2 = r2 + 3;     // Catch: Throwable -> L12
        r3 = r3 + 1;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L14:
        int r10 = r9 - r3;     // Catch: Throwable -> L12
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L15:
        if (r5 >= r3) goto L17;
        int r11 = d[r5] - r6;     // Catch: Throwable -> L12
        System.arraycopy(r8, r6, r8, r7, r11);     // Catch: Throwable -> L12
        int r12 = r7 + r11;     // Catch: Throwable -> L12
        int r13 = r12 + 1;     // Catch: Throwable -> L12
        r8[r12] = 0;     // Catch: Throwable -> L12
        r7 = r12 + 2;     // Catch: Throwable -> L12
        r8[r13] = 0;     // Catch: Throwable -> L12
        r6 = r6 + (r11 + 3);     // Catch: Throwable -> L12
        r5 = r5 + 1;     // Catch: Throwable -> L12
        goto L15
    L17:
        System.arraycopy(r8, r6, r8, r7, r10 - r7);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r10;
    }

    public static b c(byte[] r22, int r23, int r24) {
        zg r0 = new zg(r22, r23, r24);
        r0.d(8);
        int r3 = r0.b(8);
        int r4 = r0.b(8);
        int r5 = r0.b(8);
        int r6 = r0.f();
        int r9 = 1;
        if (r3 != 100) goto L5;
    L24:
        int r10 = r0.f();
        if (r10 != 3) goto L27;
        boolean r11 = r0.c();
    L28:
        r0.f();
        r0.f();
        r0.g();
        if (r0.c() == false) goto L43;
        if (r10 == 3) goto L32;
        int r12 = 8;
    L33:
        int r13 = 0;
    L34:
        if (r13 >= r12) goto L43;
        if (r0.c() == false) goto L42;
        if (r13 >= 6) goto L40;
        int r14 = 16;
    L41:
        a(r0, r14);
        goto L42
    L40:
        r14 = 64;
    L42:
        r13 = r13 + 1;
        goto L34
    L32:
        r12 = 12;
    L43:
        int r15 = r0.f() + 4;
        int r16 = r0.f();
        if (r16 != 0) goto L46;
        int r17 = r0.f() + 4;
    L53:
        boolean r18 = false;
    L54:
        r0.f();
        r0.g();
        int r1 = r0.f() + 1;
        int r2 = r0.f() + 1;
        boolean r19 = r0.c();
        int r7 = 2 - (r19 ? 1 : 0);
        int r8 = r2 * r7;
        if (r19 == true) goto L57;
        r0.g();
    L57:
        r0.g();
        int r20 = r1 * 16;
        int r21 = r8 * 16;
        if (r0.c() == false) goto L70;
        int r25 = r0.f();
        int r110 = r0.f();
        int r111 = r0.f();
        int r112 = r0.f();
        if (r10 != 0) goto L63;
    L69:
        r20 = r20 - ((r25 + r110) * r9);
        r21 = r21 - ((r111 + r112) * r7);
        goto L70
    L63:
        if (r10 != 3) goto L65;
        int r26 = 1;
        int r27 = 1;
    L66:
        if (r10 != r26) goto L68;
        r26 = 2;
    L68:
        r7 = r7 * r26;
        r9 = r27;
        goto L69
    L65:
        r26 = 1;
        r27 = 2;
    L70:
        int r28 = r20;
        int r29 = r21;
        if (r0.c() == true) goto L73;
    L84:
        float r30 = 1.0f;
    L86:
        return new b(r3, r4, r5, r6, r28, r29, r30, r11, r19, r15, r16, r17, r18);
    L73:
        if (r0.c() == false) goto L84;
        int r31 = r0.b(8);
        if (r31 != 255) goto L80;
        int r32 = r0.b(16);
        int r33 = r0.b(16);
        if (r32 == 0) goto L84;
        if (r33 == 0) goto L84;
        r30 = r32 / r33;
        goto L86
    L80:
        float[] r34 = b;
        if (r31 >= r34.length) goto L83;
        r30 = r34[r31];
        goto L86
    L83:
        kc.d("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + r31);
        goto L84
    L46:
        if (r16 != 1) goto L52;
        boolean r113 = r0.c();
        r0.e();
        r0.e();
        long r35 = r0.f();
        int r114 = 0;
    L49:
        if (r114 >= r35) goto L51;
        r0.f();
        r114 = r114 + 1;
        goto L49
    L51:
        r18 = r113;
        r17 = 0;
        goto L54
    L52:
        r17 = 0;
        goto L53
    L27:
        r11 = false;
        goto L28
    L5:
        if (r3 == 110) goto L24;
        if (r3 == 122) goto L24;
        if (r3 == 244) goto L24;
        if (r3 == 44) goto L24;
        if (r3 == 83) goto L24;
        if (r3 == 86) goto L24;
        if (r3 == 118) goto L24;
        if (r3 == 128) goto L24;
        if (r3 == 138) goto L24;
        r10 = 1;
        r11 = false;
        goto L43
    }
}
