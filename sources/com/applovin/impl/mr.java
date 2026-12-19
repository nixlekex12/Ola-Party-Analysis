package com.applovin.impl;

import android.util.Pair;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class mr implements i8 {
    public static final m8 f = null;
    private k8 a;
    private ro b;
    private b c;
    private int d;
    private long e;

    private static final class a implements b {
        private static final int[] m = null;
        private static final int[] n = null;
        private final k8 a;
        private final ro b;
        private final nr c;
        private final int d;
        private final byte[] e;
        private final yg f;
        private final int g;
        private final d9 h;
        private int i;
        private long j;
        private int k;
        private long l;

        static {
            m = new int[]{-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
            n = new int[]{7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        }

        public a(k8 r5, ro r6, nr r7) {
            this.a = r5;
            this.b = r6;
            this.c = r7;
            int r8 = Math.max(1, r7.c / 10);
            this.g = r8;
            yg r0 = new yg(r7.g);
            r0.r();
            int r1 = r0.r();
            this.d = r1;
            int r2 = r7.b;
            int r3 = (((r7.e - (r2 * 4)) * 8) / (r7.f * r2)) + 1;
            if (r1 != r3) goto L7;
            int r9 = yp.a(r8, r1);
            this.e = new byte[r7.e * r9];
            this.f = new yg(r9 * a(r1, r2));
            int r10 = ((r7.c * r7.e) * 8) / r1;
            this.h = new d9.b().f("audio/raw").b(r10).k(r10).i(a(r8, r2)).c(r7.b).n(r7.c).j(2).a();
            return;
        L7:
            throw ah.a("Expected frames per block: " + r3 + "; got: " + r1, null);
        }

        private int a(int r2) {
            return r2 / (this.c.b * 2);
        }

        private static int a(int r0, int r1) {
            return (r0 * 2) * r1;
        }

        private void a(byte[] r11, int r12, int r13, byte[] r14) {
            nr r0 = this.c;
            int r1 = r0.e;
            int r2 = r0.b;
            int r3 = (r12 * r1) + (r13 * 4);
            int r4 = (r2 * 4) + r3;
            int r5 = (r1 / r2) - 4;
            int r6 = (short) (((r11[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r11[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            int r7 = Math.min(r11[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, 88);
            int r8 = n[r7];
            int r15 = (((r12 * this.d) * r2) + r13) * 2;
            r14[r15] = (byte) (r6 & 255);
            r14[r15 + 1] = (byte) (r6 >> 8);
            int r9 = 0;
        L4:
            if (r9 >= (r5 * 2)) goto L13;
            byte r10 = r11[((((r9 / 8) * r2) * 4) + r4) + ((r9 / 2) % 4)];
            int r16 = r10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if ((r9 % 2) != 0) goto L8;
            int r17 = r10 & 15;
        L9:
            int r18 = ((((r17 & 7) * 2) + 1) * r8) >> 3;
            if ((r17 & 8) == 0) goto L12;
            r18 = -r18;
        L12:
            r6 = yp.a(r6 + r18, -32768, 32767);
            r15 = r15 + (r2 * 2);
            r14[r15] = (byte) (r6 & 255);
            r14[r15 + 1] = (byte) (r6 >> 8);
            int r19 = r7 + m[r17];
            int[] r20 = n;
            r7 = yp.a(r19, 0, r20.length - 1);
            r8 = r20[r7];
            r9 = r9 + 1;
            goto L4
        L8:
            r17 = r16 >> 4;
            goto L9
        }

        private void a(byte[] r5, int r6, yg r7) {
            int r1 = 0;
        L3:
            if (r1 >= r6) goto L9;
            int r2 = 0;
        L6:
            if (r2 >= this.c.b) goto L8;
            a(r5, r1, r2, r7.c());
            r2 = r2 + 1;
            goto L6
        L8:
            r1 = r1 + 1;
            goto L3
        L9:
            int r8 = b(this.d * r6);
            r7.f(0);
            r7.e(r8);
        }

        private int b(int r2) {
            return a(r2, this.c.b);
        }

        private void c(int r12) {
            long r5 = this.j + yp.c(this.l, 1000000, this.c.c);
            int r0 = b(r12);
            this.b.a(r5, 1, r0, this.k - r0, null);
            this.l += (long) r12;
            this.k -= r0;
        }

        @Override // com.applovin.impl.mr.b
        public void a(int r10, long r11) {
            this.a.a(new pr(this.c, this.d, r10, r11));
            this.b.a(this.h);
        }

        @Override // com.applovin.impl.mr.b
        public void a(long r2) {
            this.i = 0;
            this.j = r2;
            this.k = 0;
            this.l = 0;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:11:0x0038). Please report as a decompilation issue!!! */
        @Override // com.applovin.impl.mr.b
        public boolean a(j8 r7, long r8) {
            int r0 = yp.a(this.g - a(this.k), this.d) * this.c.e;
            if (r8 != 0) goto L5;
            a r2 = this;
        L11:
            boolean r1 = true;
        L6:
            if (r1 == true) goto L13;
            int r3 = r2.i;
            if (r3 >= r0) goto L13;
            int r4 = r7.a(r2.e, r2.i, (int) Math.min(r0 - r3, r8));
            if (r4 == (-1)) goto L11;
            r2.i += r4;
        L13:
            int r9 = r2.i / r2.c.e;
            if (r9 <= 0) goto L18;
            r2.a(r2.e, r9, r2.f);
            r2.i -= r9 * r2.c.e;
            int r10 = r2.f.e();
            r2.b.a(r2.f, r10);
            int r11 = r2.k + r10;
            r2.k = r11;
            int r12 = r2.a(r11);
            int r13 = r2.g;
            if (r12 < r13) goto L18;
            r2.c(r13);
        L18:
            if (r1 == false) goto L22;
            int r14 = r2.a(r2.k);
            if (r14 <= 0) goto L22;
            r2.c(r14);
        L22:
            return r1;
        L5:
            r1 = false;
            r2 = this;
            goto L6
        }
    }

    private interface b {
        void a(int r1, long r2);

        void a(long r1);

        boolean a(j8 r1, long r2);
    }

    private static final class c implements b {
        private final k8 a;
        private final ro b;
        private final nr c;
        private final d9 d;
        private final int e;
        private long f;
        private int g;
        private long h;

        public c(k8 r2, ro r3, nr r4, String r5, int r6) {
            this.a = r2;
            this.b = r3;
            this.c = r4;
            int r7 = (r4.b * r4.f) / 8;
            if (r4.e != r7) goto L7;
            int r8 = r4.c * r7;
            int r0 = r8 * 8;
            int r9 = Math.max(r7, r8 / 10);
            this.e = r9;
            this.d = new d9.b().f(r5).b(r0).k(r0).i(r9).c(r4.b).n(r4.c).j(r6).a();
            return;
        L7:
            throw ah.a("Expected block size: " + r7 + "; got: " + r4.e, null);
        }

        @Override // com.applovin.impl.mr.b
        public void a(int r10, long r11) {
            this.a.a(new pr(this.c, 1, r10, r11));
            this.b.a(this.d);
        }

        @Override // com.applovin.impl.mr.b
        public void a(long r1) {
            this.f = r1;
            this.g = 0;
            this.h = 0;
        }

        @Override // com.applovin.impl.mr.b
        public boolean a(j8 r19, long r20) {
            long r3 = r20;
        L4:
            if (r3 <= 0) goto L11;
            int r7 = this.g;
            int r8 = this.e;
            if (r7 >= r8) goto L11;
            int r5 = this.b.a(r19, (int) Math.min(r8 - r7, r3), true);
            if (r5 == (-1)) goto L9;
            this.g += r5;
            r3 = r3 - ((long) r5);
            goto L4
        L9:
            r3 = 0;
        L11:
            nr r1 = this.c;
            int r2 = r1.e;
            int r4 = this.g / r2;
            if (r4 <= 0) goto L14;
            long r12 = this.f + yp.c(this.h, 1000000, r1.c);
            int r15 = r4 * r2;
            int r6 = this.g - r15;
            this.b.a(r12, 1, r15, r6, null);
            this.h += (long) r4;
            this.g = r6;
        L14:
            if (r3 <= 0) goto L25;
            return false;
        L25:
            return true;
        }
    }

    static {
        f = new b00();
    }

    public mr() {
        this.d = -1;
        this.e = -1;
    }

    private void b() {
        a1.b(this.b);
        yp.a(this.a);
    }

    private static /* synthetic */ i8[] c() {
        return new i8[]{new mr()};
    }

    public static /* synthetic */ i8[] d() {
        return c();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r7, qh r8) {
        b();
        if (this.c != null) goto L24;
        nr r3 = or.a(r7);
        if (r3 == null) goto L22;
        int r9 = r3.a;
        if (r9 != 17) goto L11;
        b r10 = new a(this.a, this.b, r3);
    L9:
        this.c = r10;
        goto L24
    L11:
        if (r9 != 6) goto L14;
        r10 = new c(this.a, this.b, r3, "audio/g711-alaw", -1);
        goto L9
    L14:
        if (r9 != 7) goto L16;
        r10 = new c(this.a, this.b, r3, "audio/g711-mlaw", -1);
        goto L9
    L16:
        int r5 = qr.a(r9, r3.f);
        if (r5 == 0) goto L20;
        r10 = new c(this.a, this.b, r3, "audio/raw", r5);
        goto L9
    L20:
        throw ah.a("Unsupported WAV format type: " + r3.a);
    L22:
        throw ah.a("Unsupported or unrecognized wav header.", null);
    L24:
        if (this.d != (-1)) goto L27;
        Pair r11 = or.b(r7);
        this.d = ((Long) r11.first).intValue();
        long r1 = ((Long) r11.second).longValue();
        this.e = r1;
        this.c.a(this.d, r1);
    L30:
        if (this.e == (-1)) goto L32;
        boolean r2 = true;
    L33:
        a1.b(r2);
        if (this.c.a(r7, this.e - r7.f()) == true) goto L38;
        return 0;
    L38:
        return -1;
    L32:
        r2 = false;
        goto L33
    L27:
        if (r7.f() != 0) goto L30;
        r7.a(this.d);
        goto L30
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r1, long r3) {
        b r2 = this.c;
        if (r2 == null) goto L6;
        r2.a(r3);
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r3) {
        this.a = r3;
        this.b = r3.a(0, 1);
        r3.c();
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r1) {
        if (or.a(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }
}
