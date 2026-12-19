package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class bl implements k8 {
    private final long a;
    private final k8 b;

    class a implements ej {
        final /* synthetic */ ej a;
        final /* synthetic */ bl b;

        a(bl r1, ej r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.ej
        public ej.a b(long r9) {
            ej.a r10 = this.a.b(r9);
            gj r1 = r10.a;
            gj r0 = new gj(r1.a, r1.b + bl.a(this.b));
            gj r11 = r10.b;
            return new ej.a(r0, new gj(r11.a, r11.b + bl.a(this.b)));
        }

        @Override // com.applovin.impl.ej
        public boolean b() {
            return this.a.b();
        }

        @Override // com.applovin.impl.ej
        public long d() {
            return this.a.d();
        }
    }

    public bl(long r1, k8 r3) {
        this.a = r1;
        this.b = r3;
    }

    static /* synthetic */ long a(bl r2) {
        return r2.a;
    }

    @Override // com.applovin.impl.k8
    public ro a(int r2, int r3) {
        return this.b.a(r2, r3);
    }

    @Override // com.applovin.impl.k8
    public void a(ej r3) {
        this.b.a(new a(this, r3));
    }

    @Override // com.applovin.impl.k8
    public void c() {
        this.b.c();
    }
}
