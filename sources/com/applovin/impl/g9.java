package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class g9 extends go {
    protected final go c;

    public g9(go r1) {
        this.c = r1;
    }

    @Override // com.applovin.impl.go
    public int a() {
        return this.c.a();
    }

    @Override // com.applovin.impl.go
    public int a(int r2, int r3, boolean r4) {
        return this.c.a(r2, r3, r4);
    }

    @Override // com.applovin.impl.go
    public int a(Object r2) {
        return this.c.a(r2);
    }

    @Override // com.applovin.impl.go
    public int a(boolean r2) {
        return this.c.a(r2);
    }

    @Override // com.applovin.impl.go
    public go.b a(int r2, go.b r3, boolean r4) {
        return this.c.a(r2, r3, r4);
    }

    @Override // com.applovin.impl.go
    public go.d a(int r2, go.d r3, long r4) {
        return this.c.a(r2, r3, r4);
    }

    @Override // com.applovin.impl.go
    public int b() {
        return this.c.b();
    }

    @Override // com.applovin.impl.go
    public int b(int r2, int r3, boolean r4) {
        return this.c.b(r2, r3, r4);
    }

    @Override // com.applovin.impl.go
    public int b(boolean r2) {
        return this.c.b(r2);
    }

    @Override // com.applovin.impl.go
    public Object b(int r2) {
        return this.c.b(r2);
    }
}
