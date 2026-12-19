package com.applovin.impl;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class wi {
    private final n0 a;
    private final int b;
    private final yg c;
    private a d;
    private a e;
    private a f;
    private long g;

    private static final class a {
        public final long a;
        public final long b;
        public boolean c;
        public m0 d;
        public a e;

        public a(long r3, int r5) {
            this.a = r3;
            this.b = r3 + ((long) r5);
        }

        public int a(long r3) {
            return ((int) (r3 - this.a)) + this.d.b;
        }

        public a a() {
            this.d = null;
            a r1 = this.e;
            this.e = null;
            return r1;
        }

        public void a(m0 r1, a r2) {
            this.d = r1;
            this.e = r2;
            this.c = true;
        }
    }

    public wi(n0 r4) {
        this.a = r4;
        int r5 = r4.c();
        this.b = r5;
        this.c = new yg(32);
        a r0 = new a(0, r5);
        this.d = r0;
        this.e = r0;
        this.f = r0;
    }

    private static a a(a r3, long r4) {
    L3:
        if (r4 < r3.b) goto L5;
        r3 = r3.e;
        goto L3
    L5:
        return r3;
    }

    private static a a(a r3, long r4, ByteBuffer r6, int r7) {
        a r5 = a(r3, r4);
    L3:
        if (r7 <= 0) goto L7;
        int r0 = Math.min(r7, (int) (r5.b - r4));
        r6.put(r5.d.a, r5.a(r4), r0);
        r7 = r7 - r0;
        r4 = r4 + ((long) r0);
        if (r4 != r5.b) goto L3;
        r5 = r5.e;
        goto L3
    L7:
        return r5;
    }

    private static a a(a r5, long r6, byte[] r8, int r9) {
        a r7 = a(r5, r6);
        int r0 = r9;
    L3:
        if (r0 <= 0) goto L7;
        int r1 = Math.min(r0, (int) (r7.b - r6));
        System.arraycopy(r7.d.a, r7.a(r6), r8, r9 - r0, r1);
        r0 = r0 - r1;
        r6 = r6 + ((long) r1);
        if (r6 != r7.b) goto L3;
        r7 = r7.e;
        goto L3
    L7:
        return r7;
    }

    private static a a(a r18, n5 r19, xi.b r20, yg r21) {
        long r2 = r20.b;
        r21.d(1);
        a r5 = a(r18, r2, r21.c(), 1);
        long r3 = r2 + 1;
        int r7 = 0;
        byte r6 = r21.c()[0];
        if ((r6 & 128) == 0) goto L5;
        boolean r8 = true;
    L6:
        int r9 = r6 & 127;
        y4 r10 = r19.b;
        byte[] r11 = r10.a;
        if (r11 != null) goto L9;
        r10.a = new byte[16];
    L10:
        a r12 = a(r5, r3, r10.a, r9);
        long r4 = r3 + ((long) r9);
        if (r8 == false) goto L13;
        r21.d(2);
        r12 = a(r12, r4, r21.c(), 2);
        r4 = r4 + 2;
        int r13 = r21.C();
    L14:
        int[] r14 = r10.d;
        if (r14 != null) goto L17;
    L18:
        r14 = new int[r13];
    L19:
        int[] r15 = r14;
        int[] r16 = r10.e;
        if (r16 != null) goto L22;
    L23:
        r16 = new int[r13];
    L24:
        int[] r17 = r16;
        if (r8 == false) goto L29;
        int r22 = r13 * 6;
        r21.d(r22);
        r12 = a(r12, r4, r21.c(), r22);
        r4 = r4 + ((long) r22);
        r21.f(0);
    L27:
        if (r7 >= r13) goto L30;
        r15[r7] = r21.C();
        r17[r7] = r21.A();
        r7 = r7 + 1;
    L30:
        ro.a r1 = (ro.a) yp.a(r20.c);
        r10.a(r13, r15, r17, r1.b, r10.a, r1.a, r1.c, r1.d);
        long r23 = r20.b;
        int r24 = (int) (r4 - r23);
        r20.b = r23 + ((long) r24);
        r20.a -= r24;
        return r12;
    L29:
        r15[0] = 0;
        r17[0] = r20.a - ((int) (r4 - r20.b));
        goto L30
    L22:
        if (r16.length >= r13) goto L24;
    L17:
        if (r14.length >= r13) goto L19;
    L13:
        r13 = 1;
        goto L14
    L9:
        Arrays.fill(r11, (byte) 0);
        goto L10
    L5:
        r8 = false;
        goto L6
    }

    private void a(int r6) {
        long r0 = this.g + ((long) r6);
        this.g = r0;
        a r7 = this.f;
        if (r0 != r7.b) goto L6;
        this.f = r7.e;
        return;
    }

    private void a(a r7) {
        if (r7.c == true) goto L5;
        return;
    L5:
        a r0 = this.f;
        boolean r1 = r0.c;
        int r2 = ((int) (r0.a - r7.a)) / this.b;
        int r3 = (r1 ? 1 : 0) + r2;
        m0[] r4 = new m0[r3];
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L8;
        r4[r5] = r7.d;
        r7 = r7.a();
        r5 = r5 + 1;
        goto L6
    L8:
        this.a.a(r4);
    }

    private int b(int r7) {
        a r0 = this.f;
        if (r0.c == true) goto L6;
        r0.a(this.a.b(), new a(this.f.b, this.b));
    L6:
        return Math.min(r7, (int) (this.f.b - this.g));
    }

    private static a b(a r5, n5 r6, xi.b r7, yg r8) {
        if (r6.h() == false) goto L6;
        r5 = a(r5, r6, r7, r8);
    L6:
        if (r6.c() == false) goto L8;
        r8.d(4);
        a r9 = a(r5, r7.b, r8.c(), 4);
        int r10 = r8.A();
        r7.b += 4;
        r7.a -= 4;
        r6.g(r10);
        r5 = a(r9, r7.b, r6.c, r10);
        r7.b += (long) r10;
        int r0 = r7.a - r10;
        r7.a = r0;
        r6.h(r0);
        long r1 = r7.b;
        ByteBuffer r11 = r6.g;
    L10:
        return a(r5, r1, r11, r7.a);
    L8:
        r6.g(r7.a);
        r1 = r7.b;
        r11 = r6.c;
        goto L10
    }

    public int a(e5 r5, int r6, boolean r7) {
        int r8 = b(r6);
        a r0 = this.f;
        int r9 = r5.a(r0.d.a, r0.a(this.g), r8);
        if (r9 != (-1)) goto L8;
        if (r7 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        a(r9);
        return r9;
    }

    public long a() {
        return this.g;
    }

    public void a(long r5) {
        if (r5 != (-1)) goto L5;
        return;
    L5:
        a r0 = this.d;
        if (r5 < r0.b) goto L9;
        this.a.a(r0.d);
        this.d = this.d.a();
        goto L5
    L9:
        if (this.e.a >= r0.a) goto L13;
        this.e = r0;
        return;
    }

    public void a(n5 r3, xi.b r4) {
        b(this.e, r3, r4, this.c);
    }

    public void a(yg r6, int r7) {
    L2:
        if (r7 <= 0) goto L4;
        int r0 = b(r7);
        a r1 = this.f;
        r6.a(r1.d.a, r1.a(this.g), r0);
        r7 = r7 - r0;
        a(r0);
        goto L2
    }

    public void b() {
        a(this.d);
        a r0 = new a(0, this.b);
        this.d = r0;
        this.e = r0;
        this.f = r0;
        this.g = 0;
        this.a.a();
    }

    public void b(n5 r3, xi.b r4) {
        this.e = b(this.e, r3, r4, this.c);
    }

    public void c() {
        this.e = this.d;
    }
}
