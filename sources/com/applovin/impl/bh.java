package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class bh implements cj {
    private d9 a;
    private io b;
    private ro c;

    public bh(String r2) {
        this.a = new d9.b().f(r2).a();
    }

    private void a() {
        a1.b(this.b);
        yp.a(this.c);
    }

    @Override // com.applovin.impl.cj
    public void a(io r1, k8 r2, ep.d r3) {
        this.b = r1;
        r3.a();
        ro r4 = r2.a(r3.c(), 5);
        this.c = r4;
        r4.a(this.a);
    }

    @Override // com.applovin.impl.cj
    public void a(yg r9) {
        a();
        long r2 = this.b.b();
        long r0 = this.b.c();
        if (r2 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        if (r0 == (-9223372036854775807L)) goto L13;
        d9 r4 = this.a;
        if (r0 == r4.q) goto L10;
        d9 r1 = r4.a().a(r0).a();
        this.a = r1;
        this.c.a(r1);
    L10:
        int r5 = r9.a();
        this.c.a(r9, r5);
        this.c.a(r2, 1, r5, 0, null);
        return;
    }
}
