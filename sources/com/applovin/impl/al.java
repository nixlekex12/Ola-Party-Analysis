package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class al extends f9 {
    private final long b;

    public al(j8 r3, long r4) {
        super(r3);
        if (r3.f() < r4) goto L5;
        boolean r5 = true;
    L6:
        a1.a(r5);
        this.b = r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.applovin.impl.f9, com.applovin.impl.j8
    public long a() {
        return super.a() - this.b;
    }

    @Override // com.applovin.impl.f9, com.applovin.impl.j8
    public long d() {
        return super.d() - this.b;
    }

    @Override // com.applovin.impl.f9, com.applovin.impl.j8
    public long f() {
        return super.f() - this.b;
    }
}
