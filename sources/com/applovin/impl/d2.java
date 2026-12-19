package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class d2 implements li, mi {
    private final int a;
    private final e9 b;
    private ni c;
    private int d;
    private int f;
    private yi g;
    private d9[] h;
    private long i;
    private long j;
    private long k;
    private boolean l;
    private boolean m;

    public d2(int r3) {
        this.a = r3;
        this.b = new e9();
        this.k = Long.MIN_VALUE;
    }

    protected final int a(e9 r6, n5 r7, int r8) {
        int r9 = ((yi) a1.a(this.g)).a(r6, r7, r8);
        if (r9 != (-4)) goto L13;
        if (r7.e() == false) goto L11;
        this.k = Long.MIN_VALUE;
        if (this.l == true) goto L18;
        return -3;
    L18:
        return -4;
    L11:
        long r0 = r7.f + this.i;
        r7.f = r0;
        this.k = Math.max(this.k, r0);
    L17:
        return r9;
    L13:
        if (r9 != (-5)) goto L17;
        d9 r10 = (d9) a1.a(r6.b);
        if (r10.q == Long.MAX_VALUE) goto L17;
        r6.b = r10.a().a(r10.q + this.i).a();
        goto L17
    }

    protected final y7 a(Throwable r2, d9 r3, int r4) {
        return a(r2, r3, false, r4);
    }

    protected final y7 a(Throwable r10, d9 r11, boolean r12, int r13) {
        if (r11 != null) goto L4;
    L12:
        int r6 = 4;
    L14:
        return y7.a(r10, getName(), s(), r11, r6, r12, r13);
    L4:
        if (this.m == true) goto L12;
        this.m = true;
        int r1 = a00.d(a(r11));     // Catch: Throwable -> L8 y7 -> L11
        this.m = false;
        r6 = r1;
        goto L14
    L11:
        this.m = false;
    L8:
        th = move-exception;
        this.m = false;
        throw th;
    }

    @Override // com.applovin.impl.li
    public /* synthetic */ void a(float r1, float r2) {
        sz.a(this, r1, r2);
    }

    @Override // com.applovin.impl.oh.b
    public void a(int r1, Object r2) {
    }

    @Override // com.applovin.impl.li
    public final void a(long r2) {
        this.l = false;
        this.j = r2;
        this.k = r2;
        a(r2, false);
    }

    protected abstract void a(long r1, boolean r3);

    @Override // com.applovin.impl.li
    public final void a(ni r12, d9[] r13, yi r14, long r15, boolean r17, boolean r18, long r19, long r21) {
        if (this.f != 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.c = r12;
        this.f = 1;
        this.j = r15;
        a(r17, r18);
        a(r13, r14, r19, r21);
        a(r15, r17);
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected void a(boolean r1, boolean r2) {
    }

    protected abstract void a(d9[] r1, long r2, long r4);

    @Override // com.applovin.impl.li
    public final void a(d9[] r7, yi r8, long r9, long r11) {
        a1.b(!this.l);
        this.g = r8;
        if (this.k != Long.MIN_VALUE) goto L5;
        this.k = r9;
    L5:
        this.h = r7;
        this.i = r11;
        a(r7, r9, r11);
    }

    @Override // com.applovin.impl.li
    public final int b() {
        return this.f;
    }

    protected int b(long r4) {
        return ((yi) a1.a(this.g)).a(r4 - this.i);
    }

    @Override // com.applovin.impl.li
    public final void b(int r1) {
        this.d = r1;
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public final int e() {
        return this.a;
    }

    @Override // com.applovin.impl.li
    public final void f() {
        boolean r1 = true;
        if (this.f == 1) goto L6;
        r1 = false;
    L6:
        a1.b(r1);
        this.b.a();
        this.f = 0;
        this.g = null;
        this.h = null;
        this.l = false;
        v();
    }

    @Override // com.applovin.impl.li
    public final void g() {
        this.l = true;
    }

    @Override // com.applovin.impl.li
    public final void h() {
        ((yi) a1.a(this.g)).a();
    }

    @Override // com.applovin.impl.li
    public final long i() {
        return this.k;
    }

    @Override // com.applovin.impl.li
    public final boolean j() {
        if (this.k != Long.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.li
    public final boolean k() {
        return this.l;
    }

    @Override // com.applovin.impl.li
    public bd l() {
        return null;
    }

    @Override // com.applovin.impl.mi
    public int m() {
        return 0;
    }

    @Override // com.applovin.impl.li
    public final mi n() {
        return this;
    }

    @Override // com.applovin.impl.li
    public final yi o() {
        return this.g;
    }

    protected final ni q() {
        return (ni) a1.a(this.c);
    }

    protected final e9 r() {
        this.b.a();
        return this.b;
    }

    @Override // com.applovin.impl.li
    public final void reset() {
        if (this.f != 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.b.a();
        w();
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected final int s() {
        return this.d;
    }

    @Override // com.applovin.impl.li
    public final void start() {
        boolean r1 = true;
        if (this.f == 1) goto L6;
        r1 = false;
    L6:
        a1.b(r1);
        this.f = 2;
        x();
    }

    @Override // com.applovin.impl.li
    public final void stop() {
        if (this.f != 2) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.f = 1;
        y();
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected final d9[] t() {
        return (d9[]) a1.a(this.h);
    }

    protected final boolean u() {
        if (j() == false) goto L6;
        return this.l;
    L6:
        return ((yi) a1.a(this.g)).d();
    }

    protected abstract void v();

    protected void w() {
    }

    protected void x() {
    }

    protected void y() {
    }
}
