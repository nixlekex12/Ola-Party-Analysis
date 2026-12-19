package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class gr {

    private static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int r1, int r2, long[] r3, int r4, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String r1, String[] r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9, byte[] r10) {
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
        }
    }

    public static int a(int r1) {
        int r0 = 0;
    L3:
        if (r1 <= 0) goto L5;
        r0 = r0 + 1;
        r1 = r1 >>> 1;
        goto L3
    L5:
        return r0;
    }

    private static long a(long r2, long r4) {
        return (long) Math.floor(Math.pow(r2, 1.0d / r4));
    }

    private static a a(dr r15) {
        if (r15.a(24) != 5653314) goto L37;
        int r4 = r15.a(16);
        int r5 = r15.a(24);
        long[] r6 = new long[r5];
        boolean r8 = r15.c();
        long r0 = 0;
        int r3 = 0;
        if (r8 == true) goto L15;
        boolean r10 = r15.c();
    L7:
        if (r3 >= r5) goto L22;
        if (r10 == true) goto L10;
        r6[r3] = r15.a(5) + 1;
    L14:
        r3 = r3 + 1;
        goto L7
    L10:
        if (r15.c() == false) goto L12;
        r6[r3] = r15.a(5) + 1;
        goto L14
    L12:
        r6[r3] = 0;
    L22:
        int r7 = r15.a(4);
        if (r7 > 2) goto L35;
        if (r7 == 1) goto L26;
        if (r7 == 2) goto L26;
    L33:
        return new a(r4, r5, r6, r7, r8);
    L26:
        r15.b(32);
        r15.b(32);
        int r2 = r15.a(4) + 1;
        r15.b(1);
        if (r7 != 1) goto L30;
        if (r4 == 0) goto L31;
        r0 = a(r5, r4);
    L31:
        r15.b((int) (r0 * ((long) r2)));
        goto L33
    L30:
        r0 = ((long) r5) * ((long) r4);
        goto L31
    L35:
        throw ah.a("lookup type greater than 2 not decodable: " + r7, null);
    L15:
        int r9 = r15.a(5) + 1;
        int r11 = 0;
    L16:
        if (r11 >= r5) goto L22;
        int r12 = r15.a(a(r5 - r11));
        int r13 = 0;
    L18:
        if (r13 >= r12) goto L21;
        if (r11 >= r5) goto L21;
        r6[r11] = r9;
        r11 = r11 + 1;
        r13 = r13 + 1;
    L21:
        r9 = r9 + 1;
        goto L16
    L37:
        throw ah.a("expected code book to start with [0x56, 0x43, 0x42] at " + r15.b(), null);
    }

    public static b a(yg r1) {
        return a(r1, true, true);
    }

    public static b a(yg r8, boolean r9, boolean r10) {
        int r0 = 0;
        if (r9 == false) goto L5;
        a(3, r8, false);
    L5:
        String r11 = r8.c((int) r8.p());
        int r1 = r11.length();
        long r2 = r8.p();
        String[] r4 = new String[(int) r2];
        int r3 = r1 + 15;
    L7:
        if (r0 >= r2) goto L9;
        String r5 = r8.c((int) r8.p());
        r4[r0] = r5;
        r3 = (r3 + 4) + r5.length();
        r0 = r0 + 1;
        goto L7
    L9:
        if (r10 == false) goto L16;
        if ((r8.w() & 1) != 0) goto L16;
        throw ah.a("framing bit expected to be set", null);
    L16:
        return new b(r11, r4, r3 + 1);
    }

    private static void a(int r11, dr r12) {
        int r0 = r12.a(6) + 1;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L28;
        int r4 = r12.a(16);
        if (r4 == 0) goto L8;
        kc.b("VorbisUtil", "mapping type other than 0 not supported: " + r4);
    L25:
        r3 = r3 + 1;
        goto L3
    L8:
        if (r12.c() == false) goto L10;
        int r5 = r12.a(4) + 1;
    L12:
        if (r12.c() == false) goto L17;
        int r6 = r12.a(8) + 1;
        int r8 = 0;
    L14:
        if (r8 >= r6) goto L17;
        int r9 = r11 - 1;
        r12.b(a(r9));
        r12.b(a(r9));
        r8 = r8 + 1;
    L17:
        if (r12.a(2) != 0) goto L27;
        if (r5 <= 1) goto L22;
        int r7 = 0;
    L20:
        if (r7 >= r11) goto L22;
        r12.b(4);
        r7 = r7 + 1;
    L22:
        int r10 = 0;
    L23:
        if (r10 >= r5) goto L25;
        r12.b(8);
        r12.b(8);
        r12.b(8);
        r10 = r10 + 1;
        goto L23
    L27:
        throw ah.a("to reserved bits must be zero after mapping coupling steps", null);
    L10:
        r5 = 1;
        goto L12
    }

    public static boolean a(int r4, yg r5, boolean r6) {
        if (r5.a() >= 7) goto L9;
        if (r6 == false) goto L7;
        return false;
    L7:
        throw ah.a("too short header: " + r5.a(), null);
    L9:
        if (r5.w() == r4) goto L15;
        if (r6 == false) goto L13;
        return false;
    L13:
        throw ah.a("expected header type " + Integer.toHexString(r4), null);
    L15:
        if (r5.w() == 118) goto L17;
    L29:
        if (r6 == false) goto L32;
        return false;
    L32:
        throw ah.a("expected characters 'vorbis'", null);
    L17:
        if (r5.w() != 111) goto L29;
        if (r5.w() != 114) goto L29;
        if (r5.w() != 98) goto L29;
        if (r5.w() != 105) goto L29;
        if (r5.w() != 115) goto L29;
        return true;
    }

    public static c[] a(yg r4, int r5) {
        int r1 = 0;
        a(5, r4, false);
        int r0 = r4.w() + 1;
        dr r2 = new dr(r4.c());
        r2.b(r4.d() * 8);
        int r6 = 0;
    L3:
        if (r6 >= r0) goto L5;
        a(r2);
        r6 = r6 + 1;
        goto L3
    L5:
        int r7 = r2.a(6) + 1;
    L7:
        if (r1 >= r7) goto L13;
        if (r2.a(16) != 0) goto L12;
        r1 = r1 + 1;
        goto L7
    L12:
        throw ah.a("placeholder of time domain transforms not zeroed out", null);
    L13:
        b(r2);
        d(r2);
        a(r5, r2);
        c[] r8 = c(r2);
        if (r2.c() == false) goto L17;
        return r8;
    L17:
        throw ah.a("framing bit after modes not set as expected", null);
    }

    public static d b(yg r16) {
        boolean r0 = true;
        a(1, r16, false);
        int r3 = r16.q();
        int r4 = r16.w();
        int r5 = r16.q();
        int r6 = r16.m();
        if (r6 > 0) goto L5;
        r6 = -1;
    L5:
        int r8 = r16.m();
        if (r8 > 0) goto L8;
        r8 = -1;
    L8:
        int r9 = r16.m();
        if (r9 > 0) goto L11;
        r9 = -1;
    L11:
        int r7 = r16.w();
        int r10 = (int) Math.pow(2.0d, r7 & 15);
        int r11 = (int) Math.pow(2.0d, (r7 & 240) >> 4);
        if ((r16.w() & 1) > 0) goto L16;
        r0 = false;
    L16:
        return new d(r3, r4, r5, r6, r8, r9, r10, r11, r0, Arrays.copyOf(r16.c(), r16.e()));
    }

    private static void b(dr r15) {
        int r1 = r15.a(6) + 1;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L36;
        int r6 = r15.a(16);
        if (r6 == 0) goto L32;
        if (r6 != 1) goto L31;
        int r5 = r15.a(5);
        int r7 = -1;
        int[] r9 = new int[r5];
        int r10 = 0;
    L8:
        if (r10 >= r5) goto L13;
        int r11 = r15.a(4);
        r9[r10] = r11;
        if (r11 <= r7) goto L12;
        r7 = r11;
    L12:
        r10 = r10 + 1;
        goto L8
    L13:
        int r8 = r7 + 1;
        int[] r12 = new int[r8];
        int r13 = 0;
    L15:
        if (r13 >= r8) goto L24;
        r12[r13] = r15.a(3) + 1;
        int r14 = r15.a(2);
        if (r14 <= 0) goto L19;
        r15.b(8);
    L19:
        int r16 = 0;
    L21:
        if (r16 >= (1 << r14)) goto L23;
        r15.b(8);
        r16 = r16 + 1;
        goto L21
    L23:
        r13 = r13 + 1;
        goto L15
    L24:
        r15.b(2);
        int r17 = r15.a(4);
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
    L25:
        if (r18 >= r5) goto L35;
        r19 = r19 + r12[r9[r18]];
    L27:
        if (r110 >= r19) goto L29;
        r15.b(r17);
        r110 = r110 + 1;
        goto L27
    L29:
        r18 = r18 + 1;
    L35:
        r4 = r4 + 1;
        goto L3
    L31:
        throw ah.a("floor type greater than 1 not decodable: " + r6, null);
    L32:
        r15.b(8);
        r15.b(16);
        r15.b(16);
        r15.b(6);
        r15.b(8);
        int r20 = r15.a(4) + 1;
        int r21 = 0;
    L33:
        if (r21 >= r20) goto L35;
        r15.b(8);
        r21 = r21 + 1;
        goto L33
    }

    private static c[] c(dr r8) {
        int r0 = r8.a(6) + 1;
        c[] r1 = new c[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = new c(r8.c(), r8.a(16), r8.a(16), r8.a(8));
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    private static void d(dr r12) {
        int r1 = r12.a(6) + 1;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L25;
        if (r12.a(16) > 2) goto L24;
        r12.b(24);
        r12.b(24);
        r12.b(24);
        int r5 = r12.a(6) + 1;
        r12.b(8);
        int[] r7 = new int[r5];
        int r8 = 0;
    L7:
        if (r8 >= r5) goto L13;
        int r9 = r12.a(3);
        if (r12.c() == false) goto L11;
        int r10 = r12.a(5);
    L12:
        r7[r8] = (r10 * 8) + r9;
        r8 = r8 + 1;
        goto L7
    L11:
        r10 = 0;
        goto L12
    L13:
        int r11 = 0;
    L14:
        if (r11 >= r5) goto L22;
        int r13 = 0;
    L16:
        if (r13 >= 8) goto L21;
        if ((r7[r11] & (1 << r13)) == 0) goto L20;
        r12.b(8);
    L20:
        r13 = r13 + 1;
        goto L16
    L21:
        r11 = r11 + 1;
        goto L14
    L22:
        r4 = r4 + 1;
        goto L3
    L24:
        throw ah.a("residueType greater than 2 is not decodable", null);
    }
}
