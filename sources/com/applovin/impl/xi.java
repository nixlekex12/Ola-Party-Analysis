package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class xi implements ro {
    private boolean A;
    private d9 B;
    private d9 C;
    private int D;
    private boolean E;
    private boolean F;
    private long G;
    private boolean H;
    private final wi a;
    private final b b;
    private final nk c;
    private final z6 d;
    private final y6.a e;
    private final Looper f;
    private d g;
    private d9 h;
    private x6 i;
    private int j;
    private int[] k;
    private long[] l;
    private int[] m;
    private int[] n;
    private long[] o;
    private ro.a[] p;
    private int q;
    private int r;
    private int s;
    private int t;
    private long u;
    private long v;
    private long w;
    private boolean x;
    private boolean y;
    private boolean z;

    static /* synthetic */ class a {
    }

    static final class b {
        public int a;
        public long b;
        public ro.a c;

        b() {
        }
    }

    private static final class c {
        public final d9 a;
        public final z6.b b;

        private c(d9 r1, z6.b r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ c(d9 r1, z6.b r2, a r3) {
            this(r1, r2);
        }
    }

    public interface d {
        void a(d9 r1);
    }

    protected xi(n0 r1, Looper r2, z6 r3, y6.a r4) {
        this.f = r2;
        this.d = r3;
        this.e = r4;
        this.a = new wi(r1);
        this.b = new b();
        this.j = 1000;
        this.k = new int[1000];
        this.l = new long[1000];
        this.o = new long[1000];
        this.n = new int[1000];
        this.m = new int[1000];
        this.p = new ro.a[1000];
        this.c = new nk(new ca0());
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = true;
        this.y = true;
    }

    private int a(int r7, int r8, long r9, boolean r11) {
        int r1 = -1;
        int r2 = 0;
    L3:
        if (r2 >= r8) goto L16;
        long r4 = this.o[r7];
        if (r4 > r9) goto L16;
        if (r11 == true) goto L8;
    L9:
        r1 = r2;
        if (r4 == r9) goto L16;
    L12:
        r7 = r7 + 1;
        if (r7 != this.j) goto L15;
        r7 = 0;
    L15:
        r2 = r2 + 1;
        goto L3
    L8:
        if ((this.n[r7] & 1) == 0) goto L12;
    L16:
        return r1;
    }

    private synchronized int a(e9 r5, n5 r6, boolean r7, boolean r8, b r9) {
        monitor-enter(this);
        r6.d = false;     // Catch: Throwable -> L43
        if (h() == true) goto L24;
        if (r8 == true) goto L21;
        if (this.x == true) goto L21;
        d9 r10 = this.C;     // Catch: Throwable -> L43
        if (r10 == null) goto L18;
        if (r7 == false) goto L14;
    L15:
        a((d9) a1.a(r10), r5);     // Catch: Throwable -> L43
        monitor-exit(this);
        return -5;
    L14:
        if (r10 != this.h) goto L15;
    L18:
        monitor-exit(this);
        return -3;
    L21:
        r6.e(4);     // Catch: Throwable -> L43
        monitor-exit(this);
        return -4;
    L24:
        d9 r11 = ((c) this.c.c(e())).a;     // Catch: Throwable -> L43
        if (r7 == false) goto L27;
    L40:
        a(r11, r5);     // Catch: Throwable -> L43
        monitor-exit(this);
        return -5;
    L27:
        if (r11 != this.h) goto L40;
        int r12 = d(this.t);     // Catch: Throwable -> L43
        if (e(r12) == true) goto L34;
        r6.d = true;     // Catch: Throwable -> L43
        monitor-exit(this);
        return -3;
    L34:
        r6.e(this.n[r12]);     // Catch: Throwable -> L43
        long r0 = this.o[r12];     // Catch: Throwable -> L43
        r6.f = r0;     // Catch: Throwable -> L43
        if (r0 >= this.u) goto L37;
        r6.b(Integer.MIN_VALUE);     // Catch: Throwable -> L43
    L37:
        r9.a = this.m[r12];     // Catch: Throwable -> L43
        r9.b = this.l[r12];     // Catch: Throwable -> L43
        r9.c = this.p[r12];     // Catch: Throwable -> L43
        monitor-exit(this);
        return -4;
    L43:
        th = move-exception;
        throw th;
    }

    private synchronized long a() {
        monitor-enter(this);
        int r0 = this.q;     // Catch: Throwable -> L11
        if (r0 == 0) goto L6;
        long r1 = a(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L6:
        monitor-exit(this);
        return -1;
    L11:
        th = move-exception;
        throw th;
    }

    private long a(int r6) {
        this.v = Math.max(this.v, c(r6));
        this.q -= r6;
        int r0 = this.r + r6;
        this.r = r0;
        int r1 = this.s + r6;
        this.s = r1;
        int r2 = this.j;
        if (r1 < r2) goto L5;
        this.s = r1 - r2;
    L5:
        int r3 = this.t - r6;
        this.t = r3;
        if (r3 >= 0) goto L8;
        this.t = 0;
    L8:
        this.c.b(r0);
        if (this.q != 0) goto L16;
        int r7 = this.s;
        if (r7 != 0) goto L13;
        r7 = this.j;
    L13:
        int r8 = r7 - 1;
        return this.l[r8] + ((long) this.m[r8]);
    L16:
        return this.l[this.s];
    }

    private synchronized long a(long r11, boolean r13, boolean r14) {
        monitor-enter(this);
        int r0 = this.q;     // Catch: Throwable -> L22
        if (r0 == 0) goto L20;
        long[] r3 = this.o;     // Catch: Throwable -> L22
        int r5 = this.s;     // Catch: Throwable -> L22
        if (r11 < r3[r5]) goto L20;
        if (r14 == false) goto L12;
        int r15 = this.t;     // Catch: Throwable -> L22
        if (r15 == r0) goto L12;
        r0 = r15 + 1;     // Catch: Throwable -> L22
    L12:
        int r12 = a(r5, r0, r11, r13);     // Catch: Throwable -> L22
        if (r12 != (-1)) goto L17;
        monitor-exit(this);
        return -1;
    L17:
        long r16 = a(r12);     // Catch: Throwable -> L22
        monitor-exit(this);
        return r16;
    L20:
        monitor-exit(this);
        return -1;
    L22:
        th = move-exception;
        throw th;
    }

    public static xi a(n0 r1, Looper r2, z6 r3, y6.a r4) {
        return new xi(r1, (Looper) a1.a(r2), (z6) a1.a(r3), (y6.a) a1.a(r4));
    }

    private synchronized void a(long r9, int r11, long r12, int r14, ro.a r15) {
        monitor-enter(this);
        int r0 = this.q;     // Catch: Throwable -> L28
        if (r0 <= 0) goto L11;
        int r1 = d(r0 - 1);     // Catch: Throwable -> L28
        if ((this.l[r1] + ((long) this.m[r1])) > r12) goto L8;
        boolean r2 = true;
    L9:
        a1.a(r2);     // Catch: Throwable -> L28
        goto L11
    L8:
        r2 = false;
    L11:
        if ((536870912 & r11) == 0) goto L13;
        boolean r3 = true;
    L14:
        this.x = r3;     // Catch: Throwable -> L28
        this.w = Math.max(this.w, r9);     // Catch: Throwable -> L28
        int r4 = d(this.q);     // Catch: Throwable -> L28
        this.o[r4] = r9;     // Catch: Throwable -> L28
        this.l[r4] = r12;     // Catch: Throwable -> L28
        this.m[r4] = r14;     // Catch: Throwable -> L28
        this.n[r4] = r11;     // Catch: Throwable -> L28
        this.p[r4] = r15;     // Catch: Throwable -> L28
        this.k[r4] = this.D;     // Catch: Throwable -> L28
        if (this.c.c() == false) goto L17;
    L18:
        z6 r10 = this.d;     // Catch: Throwable -> L28
        if (r10 == null) goto L21;
        z6.b r13 = r10.b((Looper) a1.a(this.f), this.e, this.C);     // Catch: Throwable -> L28
    L22:
        this.c.a(g(), new c((d9) a1.a(this.C), r13, null));     // Catch: Throwable -> L28
    L23:
        int r16 = this.q + 1;     // Catch: Throwable -> L28
        this.q = r16;     // Catch: Throwable -> L28
        int r17 = this.j;     // Catch: Throwable -> L28
        if (r16 != r17) goto L26;
        int r18 = r17 + 1000;     // Catch: Throwable -> L28
        int[] r19 = new int[r18];     // Catch: Throwable -> L28
        long[] r110 = new long[r18];     // Catch: Throwable -> L28
        long[] r111 = new long[r18];     // Catch: Throwable -> L28
        int[] r112 = new int[r18];     // Catch: Throwable -> L28
        int[] r113 = new int[r18];     // Catch: Throwable -> L28
        ro.a[] r5 = new ro.a[r18];     // Catch: Throwable -> L28
        int r6 = this.s;     // Catch: Throwable -> L28
        int r114 = r17 - r6;     // Catch: Throwable -> L28
        System.arraycopy(this.l, r6, r110, 0, r114);     // Catch: Throwable -> L28
        System.arraycopy(this.o, this.s, r111, 0, r114);     // Catch: Throwable -> L28
        System.arraycopy(this.n, this.s, r112, 0, r114);     // Catch: Throwable -> L28
        System.arraycopy(this.m, this.s, r113, 0, r114);     // Catch: Throwable -> L28
        System.arraycopy(this.p, this.s, r5, 0, r114);     // Catch: Throwable -> L28
        System.arraycopy(this.k, this.s, r19, 0, r114);     // Catch: Throwable -> L28
        int r7 = this.s;     // Catch: Throwable -> L28
        System.arraycopy(this.l, 0, r110, r114, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.o, 0, r111, r114, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.n, 0, r112, r114, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.m, 0, r113, r114, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.p, 0, r5, r114, r7);     // Catch: Throwable -> L28
        System.arraycopy(this.k, 0, r19, r114, r7);     // Catch: Throwable -> L28
        this.l = r110;     // Catch: Throwable -> L28
        this.o = r111;     // Catch: Throwable -> L28
        this.n = r112;     // Catch: Throwable -> L28
        this.m = r113;     // Catch: Throwable -> L28
        this.p = r5;     // Catch: Throwable -> L28
        this.k = r19;     // Catch: Throwable -> L28
        this.s = 0;     // Catch: Throwable -> L28
        this.j = r18;     // Catch: Throwable -> L28
    L26:
        monitor-exit(this);
        return;
    L21:
        r13 = z6.b.a;     // Catch: Throwable -> L28
        goto L22
    L17:
        if (((c) this.c.b()).a.equals(this.C) == true) goto L23;
    L13:
        r3 = false;
    L28:
        th = move-exception;
        throw th;
    }

    private void a(d9 r5, e9 r6) {
        d9 r0 = this.h;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        w6 r2 = null;
    L9:
        this.h = r5;
        w6 r3 = r5.p;
        z6 r4 = this.d;
        if (r4 == null) goto L12;
        d9 r7 = r5.a(r4.a(r5));
    L13:
        r6.b = r7;
        r6.a = this.i;
        if (this.d != null) goto L16;
        return;
    L16:
        if (r1 == false) goto L18;
    L20:
        x6 r8 = this.i;
        x6 r9 = this.d.a((Looper) a1.a(this.f), this.e, r5);
        this.i = r9;
        r6.a = r9;
        if (r8 == null) goto L24;
        r8.a(this.e);
        return;
    L24:
        return;
    L18:
        if (yp.a(r2, r3) == false) goto L20;
        return;
    L12:
        r7 = r5;
        goto L13
    L8:
        r2 = r0.p;
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    private static /* synthetic */ void a(c r0) {
        r0.b.a();
    }

    private synchronized boolean a(long r6) {
        monitor-enter(this);
        boolean r1 = true;
        if (this.q != 0) goto L14;
        if (r6 > this.v) goto L10;
        r1 = false;
    L10:
        monitor-exit(this);
        return r1;
    L14:
        if (d() < r6) goto L17;
        monitor-exit(this);
        return false;
    L17:
        int r7 = b(r6);     // Catch: Throwable -> L20
        b(this.r + r7);     // Catch: Throwable -> L20
        monitor-exit(this);
        return true;
    L20:
        th = move-exception;
        throw th;
    }

    private int b(long r6) {
        int r0 = this.q;
        int r1 = d(r0 - 1);
    L4:
        if (r0 <= this.t) goto L10;
        if (this.o[r1] < r6) goto L10;
        r0 = r0 - 1;
        r1 = r1 - 1;
        if (r1 != (-1)) goto L4;
        r1 = this.j - 1;
    L10:
        return r0;
    }

    private long b(int r9) {
        int r0 = g() - r9;
        boolean r1 = false;
        if (r0 >= 0) goto L5;
    L7:
        boolean r3 = false;
    L8:
        a1.a(r3);
        int r4 = this.q - r0;
        this.q = r4;
        this.w = Math.max(this.v, c(r4));
        if (r0 == 0) goto L11;
    L13:
        this.x = r1;
        this.c.a(r9);
        int r10 = this.q;
        if (r10 == 0) goto L17;
        int r11 = d(r10 - 1);
        return this.l[r11] + ((long) this.m[r11]);
    L17:
        return 0;
    L11:
        if (this.x == false) goto L13;
        r1 = true;
        goto L13
    L5:
        if (r0 > (this.q - this.t)) goto L7;
        r3 = true;
        goto L8
    }

    public static /* synthetic */ void b(c r0) {
        a(r0);
    }

    private long c(int r8) {
        long r0 = Long.MIN_VALUE;
        if (r8 != 0) goto L5;
        return Long.MIN_VALUE;
    L5:
        int r2 = d(r8 - 1);
        int r3 = 0;
    L6:
        if (r3 >= r8) goto L14;
        r0 = Math.max(r0, this.o[r2]);
        if ((this.n[r2] & 1) != 0) goto L14;
        r2 = r2 - 1;
        if (r2 != (-1)) goto L13;
        r2 = this.j - 1;
    L13:
        r3 = r3 + 1;
    L14:
        return r0;
    }

    private synchronized boolean c(d9 r3) {
        monitor-enter(this);
        this.z = false;     // Catch: Throwable -> L17
        if (yp.a(r3, this.C) == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.c.c() == false) goto L11;
    L13:
        this.C = r3;     // Catch: Throwable -> L17
        d9 r4 = this.C;     // Catch: Throwable -> L17
        this.E = df.a(r4.m, r4.j);     // Catch: Throwable -> L17
        this.F = false;     // Catch: Throwable -> L17
        monitor-exit(this);
        return true;
    L11:
        if (((c) this.c.b()).a.equals(r3) == false) goto L13;
        r3 = ((c) this.c.b()).a;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    private int d(int r2) {
        int r0 = this.s + r2;
        int r3 = this.j;
        if (r0 >= r3) goto L6;
        return r0;
    L6:
        return r0 - r3;
    }

    private boolean e(int r3) {
        x6 r0 = this.i;
        if (r0 != null) goto L5;
    L12:
        return true;
    L5:
        if (r0.b() == 4) goto L12;
        if ((this.n[r3] & 1073741824) == 0) goto L9;
    L11:
        return false;
    L9:
        if (this.i.c() == false) goto L11;
        goto L11
    }

    private boolean h() {
        if (this.t == this.q) goto L5;
        return true;
    L5:
        return false;
    }

    private void m() {
        x6 r0 = this.i;
        if (r0 == null) goto L6;
        r0.a(this.e);
        this.i = null;
        this.h = null;
        return;
    }

    private synchronized void o() {
        monitor-enter(this);
        this.t = 0;     // Catch: Throwable -> L7
        this.a.c();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized int a(long r9, boolean r11) {
        monitor-enter(this);
        int r2 = d(this.t);     // Catch: Throwable -> L23
        if (h() == true) goto L6;
    L21:
        monitor-exit(this);
        return 0;
    L6:
        if (r9 < this.o[r2]) goto L21;
        if (r9 <= this.w) goto L15;
        if (r11 == false) goto L15;
        int r10 = this.q - this.t;
        monitor-exit(this);
        return r10;
    L15:
        int r12 = a(r2, this.q - this.t, r9, true);     // Catch: Throwable -> L23
        monitor-exit(this);
        if (r12 != (-1)) goto L20;
        return 0;
    L20:
        return r12;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.ro
    public /* synthetic */ int a(e5 r1, int r2, boolean r3) {
        return j60.a(this, r1, r2, r3);
    }

    @Override // com.applovin.impl.ro
    public final int a(e5 r1, int r2, boolean r3, int r4) {
        return this.a.a(r1, r2, r3);
    }

    public int a(e9 r10, n5 r11, int r12, boolean r13) {
        boolean r1 = false;
        if ((r12 & 2) == 0) goto L5;
        boolean r6 = true;
    L6:
        int r14 = a(r10, r11, r6, r13, this.b);
        if (r14 == (-4)) goto L9;
    L21:
        return r14;
    L9:
        if (r11.e() == true) goto L21;
        if ((r12 & 1) == 0) goto L14;
        r1 = true;
    L14:
        if ((r12 & 4) != 0) goto L19;
        wi r15 = this.a;
        b r16 = this.b;
        if (r1 == false) goto L18;
        r15.a(r11, r16);
        goto L19
    L18:
        r15.b(r11, r16);
    L19:
        if (r1 == true) goto L21;
        this.t++;
        goto L21
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.applovin.impl.ro
    public void a(long r12, int r14, int r15, int r16, ro.a r17) {
        if (this.A == false) goto L5;
        a((d9) a1.b(this.B));
    L5:
        int r0 = r14 & 1;
        if (r0 == 0) goto L8;
        boolean r3 = true;
    L10:
        if (this.y == false) goto L14;
        if (r3 == true) goto L13;
        return;
    L13:
        this.y = false;
    L14:
        long r4 = this.G + r12;
        if (this.E == true) goto L17;
    L24:
        int r6 = r14;
    L26:
        if (this.H == false) goto L33;
        if (r3 == true) goto L29;
        return;
    L29:
        if (a(r4) == false) goto L35;
        this.H = false;
        goto L33
    L35:
        return;
    L33:
        a(r4, r6, (this.a.a() - ((long) r15)) - ((long) r16), r15, r17);
        return;
    L17:
        if (r4 >= this.u) goto L19;
        return;
    L19:
        if (r0 != 0) goto L24;
        if (this.F == true) goto L23;
        kc.d("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.C);
        this.F = true;
    L23:
        r6 = r14 | 1;
        goto L26
    L8:
        r3 = false;
        goto L10
    }

    @Override // com.applovin.impl.ro
    public final void a(d9 r3) {
        d9 r0 = b(r3);
        this.A = false;
        this.B = r3;
        boolean r4 = c(r0);
        d r1 = this.g;
        if (r1 == null) goto L7;
        if (r4 == false) goto L8;
        r1.a(r0);
        return;
    L8:
        return;
    }

    public final void a(d r1) {
        this.g = r1;
    }

    @Override // com.applovin.impl.ro
    public /* synthetic */ void a(yg r1, int r2) {
        j60.b(this, r1, r2);
    }

    @Override // com.applovin.impl.ro
    public final void a(yg r1, int r2, int r3) {
        this.a.a(r1, r2);
    }

    public synchronized boolean a(boolean r3) {
        monitor-enter(this);
        boolean r1 = true;
        if (h() == true) goto L17;
        if (r3 == false) goto L7;
    L14:
        monitor-exit(this);
        return r1;
    L7:
        if (this.x == true) goto L14;
        d9 r4 = this.C;     // Catch: Throwable -> L23
        if (r4 != null) goto L11;
    L13:
        r1 = false;
        goto L14
    L11:
        if (r4 == this.h) goto L13;
    L17:
        if (((c) this.c.c(e())).a == this.h) goto L20;
        monitor-exit(this);
        return true;
    L20:
        boolean r5 = e(d(this.t));     // Catch: Throwable -> L23
        monitor-exit(this);
        return r5;
    L23:
        th = move-exception;
        throw th;
    }

    protected d9 b(d9 r6) {
        if (this.G != 0) goto L5;
        return r6;
    L5:
        if (r6.q != Long.MAX_VALUE) goto L7;
        return r6;
    L7:
        return r6.a().a(r6.q + this.G).a();
    }

    public final void b() {
        this.a.a(a());
    }

    public final void b(long r2, boolean r4, boolean r5) {
        this.a.a(a(r2, r4, r5));
    }

    public void b(boolean r5) {
        this.a.b();
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.y = true;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.x = false;
        this.c.a();
        if (r5 == false) goto L6;
        this.B = null;
        this.C = null;
        this.z = true;
        return;
    }

    public final synchronized boolean b(long r9, boolean r11) {
        monitor-enter(this);
        o();     // Catch: Throwable -> L22
        int r2 = d(this.t);     // Catch: Throwable -> L22
        if (h() == true) goto L6;
    L20:
        monitor-exit(this);
        return false;
    L6:
        if (r9 < this.o[r2]) goto L20;
        if (r9 <= this.w) goto L11;
        if (r11 == false) goto L20;
    L11:
        int r12 = a(r2, this.q - this.t, r9, true);     // Catch: Throwable -> L22
        if (r12 != (-1)) goto L16;
        monitor-exit(this);
        return false;
    L16:
        this.u = r9;     // Catch: Throwable -> L22
        this.t += r12;     // Catch: Throwable -> L22
        monitor-exit(this);
        return true;
    L22:
        th = move-exception;
        throw th;
    }

    public final synchronized long c() {
        monitor-enter(this);
        long r0 = this.w;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void c(long r1) {
        this.u = r1;
    }

    public final synchronized long d() {
        monitor-enter(this);
        long r0 = Math.max(this.v, c(this.t));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final int e() {
        return this.r + this.t;
    }

    public final synchronized d9 f() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.z == false) goto L6;
        d9 r0 = null;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = this.C;     // Catch: Throwable -> L9
        goto L7
    }

    public final synchronized void f(int r3) {
        monitor-enter(this);
        if (r3 >= 0) goto L15;
    L9:
        boolean r0 = false;
    L10:
        a1.a(r0);     // Catch: Throwable -> L7
        this.t += r3;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L15:
        if ((this.t + r3) > this.q) goto L9;
        r0 = true;
        goto L10
    }

    public final int g() {
        return this.r + this.q;
    }

    public final synchronized boolean i() {
        monitor-enter(this);
        boolean r0 = this.x;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public void j() {
        x6 r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() == 1) goto L8;
        return;
    L8:
        throw ((x6.a) a1.a(this.i.getError()));
    }

    public void k() {
        b();
        m();
    }

    public void l() {
        b(true);
        m();
    }

    public final void n() {
        b(false);
    }
}
