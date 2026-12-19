package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    private final g a;
    private final g b;
    private final g c;
    private final g d;
    private final g e;
    private final g f;

    public a() {
        this.a = LongAddables.a();
        this.b = LongAddables.a();
        this.c = LongAddables.a();
        this.d = LongAddables.a();
        this.e = LongAddables.a();
        this.f = LongAddables.a();
    }

    private static long h(long r3) {
        if (r3 >= 0) goto L7;
        return Long.MAX_VALUE;
    L7:
        return r3;
    }

    @Override // com.google.common.cache.b
    public void a(int r4) {
        this.a.add(r4);
    }

    @Override // com.google.common.cache.b
    public void b() {
        this.f.increment();
    }

    @Override // com.google.common.cache.b
    public void c(long r2) {
        this.c.increment();
        this.e.add(r2);
    }

    @Override // com.google.common.cache.b
    public void d(int r4) {
        this.b.add(r4);
    }

    @Override // com.google.common.cache.b
    public void e(long r2) {
        this.d.increment();
        this.e.add(r2);
    }

    @Override // com.google.common.cache.b
    public d f() {
        return new d(h(this.a.sum()), h(this.b.sum()), h(this.c.sum()), h(this.d.sum()), h(this.e.sum()), h(this.f.sum()));
    }

    public void g(b r4) {
        d r5 = r4.f();
        this.a.add(r5.b());
        this.b.add(r5.e());
        this.c.add(r5.d());
        this.d.add(r5.c());
        this.e.add(r5.f());
        this.f.add(r5.a());
    }
}
