package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class yk implements bd {
    private final j3 a;
    private boolean b;
    private long c;
    private long d;
    private mh f;

    public yk(j3 r1) {
        this.a = r1;
        this.f = mh.d;
    }

    @Override // com.applovin.impl.bd
    public mh a() {
        return this.f;
    }

    public void a(long r1) {
        this.c = r1;
        if (this.b == false) goto L6;
        this.d = this.a.c();
        return;
    }

    @Override // com.applovin.impl.bd
    public void a(mh r3) {
        if (this.b == false) goto L5;
        a(p());
    L5:
        this.f = r3;
    }

    public void b() {
        if (this.b == true) goto L6;
        this.d = this.a.c();
        this.b = true;
        return;
    }

    public void c() {
        if (this.b == false) goto L6;
        a(p());
        this.b = false;
        return;
    }

    @Override // com.applovin.impl.bd
    public long p() {
        long r0 = this.c;
        if (this.b == false) goto L10;
        long r2 = this.a.c() - this.d;
        mh r4 = this.f;
        if (r4.a != 1.0f) goto L7;
        long r3 = r2.a(r2);
    L9:
        return r0 + r3;
    L7:
        r3 = r4.a(r2);
        goto L9
    L10:
        return r0;
    }
}
