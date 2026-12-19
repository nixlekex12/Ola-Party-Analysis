package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class rc implements rd, rd.a {
    public final wd.a a;
    private final long b;
    private final n0 c;
    private wd d;
    private rd f;
    private rd.a g;
    private long h;

    public rc(wd.a r1, n0 r2, long r3) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
        this.h = -9223372036854775807L;
    }

    private long d(long r6) {
        long r0 = this.h;
        if (r0 != (-9223372036854775807L)) goto L5;
        return r6;
    L5:
        return r0;
    }

    @Override // com.applovin.impl.rd
    public long a(long r2) {
        return ((rd) yp.a(this.f)).a(r2);
    }

    @Override // com.applovin.impl.rd
    public long a(long r2, fj r4) {
        return ((rd) yp.a(this.f)).a(r2, r4);
    }

    @Override // com.applovin.impl.rd
    public long a(f8[] r16, boolean[] r17, yi[] r18, boolean[] r19, long r20) {
        long r1 = this.h;
        if (r1 != (-9223372036854775807L)) goto L5;
    L7:
        long r13 = r20;
    L9:
        return ((rd) yp.a(this.f)).a(r16, r17, r18, r19, r13);
    L5:
        if (r20 != this.b) goto L7;
        this.h = -9223372036854775807L;
        r13 = r1;
        goto L9
    }

    @Override // com.applovin.impl.rd
    public void a(long r2, boolean r4) {
        ((rd) yp.a(this.f)).a(r2, r4);
    }

    @Override // com.applovin.impl.lj.a
    public /* bridge */ /* synthetic */ void a(lj r1) {
        b((rd) r1);
    }

    @Override // com.applovin.impl.rd
    public void a(rd.a r1, long r2) {
        this.g = r1;
        rd r3 = this.f;
        if (r3 == null) goto L6;
        r3.a(this, d(this.b));
        return;
    }

    @Override // com.applovin.impl.rd.a
    public void a(rd r1) {
        ((rd.a) yp.a(this.g)).a(this);
    }

    public void a(wd.a r5) {
        long r0 = d(this.b);
        rd r6 = ((wd) a1.a(this.d)).a(r5, this.c, r0);
        this.f = r6;
        if (this.g == null) goto L6;
        r6.a(this, r0);
        return;
    }

    public void a(wd r2) {
        if (this.d != null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.d = r2;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.rd
    public boolean a() {
        rd r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a() == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.rd
    public qo b() {
        return ((rd) yp.a(this.f)).b();
    }

    public void b(rd r1) {
        ((rd.a) yp.a(this.g)).a(this);
    }

    @Override // com.applovin.impl.rd
    public boolean b(long r2) {
        rd r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.b(r2) == false) goto L7;
        return true;
    }

    public long c() {
        return this.h;
    }

    @Override // com.applovin.impl.rd
    public void c(long r2) {
        ((rd) yp.a(this.f)).c(r2);
    }

    public long d() {
        return this.b;
    }

    @Override // com.applovin.impl.rd
    public long e() {
        return ((rd) yp.a(this.f)).e();
    }

    public void e(long r1) {
        this.h = r1;
    }

    @Override // com.applovin.impl.rd
    public void f() {
        rd r0 = this.f;
        if (r0 == null) goto L5;
        r0.f();
        return;
    L5:
        wd r1 = this.d;
        if (r1 == null) goto L10;
        r1.b();
        return;
    }

    @Override // com.applovin.impl.rd
    public long g() {
        return ((rd) yp.a(this.f)).g();
    }

    @Override // com.applovin.impl.rd
    public long h() {
        return ((rd) yp.a(this.f)).h();
    }

    public void i() {
        if (this.f == null) goto L6;
        ((wd) a1.a(this.d)).a(this.f);
        return;
    }
}
