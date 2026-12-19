package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pl extends wg implements kl {
    private kl d;
    private long f;

    public pl() {
    }

    @Override // com.applovin.impl.kl
    public int a() {
        return ((kl) a1.a(this.d)).a();
    }

    @Override // com.applovin.impl.kl
    public int a(long r4) {
        return ((kl) a1.a(this.d)).a(r4 - this.f);
    }

    @Override // com.applovin.impl.kl
    public long a(int r5) {
        return ((kl) a1.a(this.d)).a(r5) + this.f;
    }

    public void a(long r3, kl r5, long r6) {
        this.b = r3;
        this.d = r5;
        if (r6 == Long.MAX_VALUE) goto L6;
        r3 = r6;
    L6:
        this.f = r3;
    }

    @Override // com.applovin.impl.kl
    public List b(long r4) {
        return ((kl) a1.a(this.d)).b(r4 - this.f);
    }

    @Override // com.applovin.impl.j2
    public void b() {
        super.b();
        this.d = null;
    }
}
