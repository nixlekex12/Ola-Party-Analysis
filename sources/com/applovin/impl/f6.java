package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class f6 implements bd {
    private final yk a;
    private final a b;
    private li c;
    private bd d;
    private boolean f;
    private boolean g;

    public interface a {
        void a(mh r1);
    }

    public f6(a r1, j3 r2) {
        this.b = r1;
        this.a = new yk(r2);
        this.f = true;
    }

    private boolean a(boolean r2) {
        li r0 = this.c;
        if (r0 != null) goto L5;
    L13:
        return true;
    L5:
        if (r0.c() == true) goto L13;
        if (this.c.d() == true) goto L12;
        if (r2 == true) goto L13;
        if (this.c.j() == true) goto L13;
    L12:
        return false;
    }

    private void c(boolean r6) {
        if (a(r6) == false) goto L8;
        this.f = true;
        if (this.g == false) goto L21;
        this.a.b();
        return;
    L21:
        return;
    L8:
        bd r7 = (bd) a1.a(this.d);
        long r0 = r7.p();
        if (this.f == true) goto L11;
    L17:
        this.a.a(r0);
        mh r8 = r7.a();
        if (r8.equals(this.a.a()) == true) goto L22;
        this.a.a(r8);
        this.b.a(r8);
        return;
    L22:
        return;
    L11:
        if (r0 >= this.a.p()) goto L14;
        this.a.c();
        return;
    L14:
        this.f = false;
        if (this.g == false) goto L17;
        this.a.b();
        goto L17
    }

    @Override // com.applovin.impl.bd
    public mh a() {
        bd r0 = this.d;
        if (r0 == null) goto L6;
        return r0.a();
    L6:
        return this.a.a();
    }

    public void a(long r2) {
        this.a.a(r2);
    }

    public void a(li r2) {
        if (r2 != this.c) goto L6;
        this.d = null;
        this.c = null;
        this.f = true;
        return;
    }

    @Override // com.applovin.impl.bd
    public void a(mh r2) {
        bd r0 = this.d;
        if (r0 == null) goto L5;
        r0.a(r2);
        r2 = this.d.a();
    L5:
        this.a.a(r2);
    }

    public long b(boolean r3) {
        c(r3);
        return p();
    }

    public void b() {
        this.g = true;
        this.a.b();
    }

    public void b(li r3) {
        bd r0 = r3.l();
        if (r0 == null) goto L10;
        bd r1 = this.d;
        if (r0 == r1) goto L11;
        if (r1 != null) goto L9;
        this.d = r0;
        this.c = r3;
        r0.a(this.a.a());
        return;
    L9:
        throw y7.a(new IllegalStateException("Multiple renderer media clocks enabled."));
    L11:
        return;
    }

    public void c() {
        this.g = false;
        this.a.c();
    }

    @Override // com.applovin.impl.bd
    public long p() {
        if (this.f == false) goto L6;
        return this.a.p();
    L6:
        return ((bd) a1.a(this.d)).p();
    }
}
