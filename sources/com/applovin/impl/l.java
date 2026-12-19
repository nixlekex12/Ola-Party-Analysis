package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class l implements i8 {
    public static final m8 d = null;
    private final m a;
    private final yg b;
    private boolean c;

    static {
        d = new pz();
    }

    public l() {
        this.a = new m();
        this.b = new yg(16384);
    }

    private static /* synthetic */ i8[] b() {
        return new i8[]{new l()};
    }

    public static /* synthetic */ i8[] c() {
        return b();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r4, qh r5) {
        int r6 = r4.a(this.b.c(), 0, 16384);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        this.b.f(0);
        this.b.e(r6);
        if (this.c == true) goto L8;
        this.a.a(0, 4);
        this.c = true;
    L8:
        this.a.a(this.b);
        return 0;
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r1, long r3) {
        this.c = false;
        this.a.a();
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r5) {
        this.a.a(r5, new ep.d(0, 1));
        r5.c();
        r5.a(new ej.b(-9223372036854775807L));
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r9) {
        yg r0 = new yg(10);
        int r3 = 0;
    L3:
        r9.c(r0.c(), 0, 10);
        r0.f(0);
        if (r0.z() != 4801587) goto L5;
        r0.g(3);
        int r4 = r0.v();
        r3 = r3 + (r4 + 10);
        r9.c(r4);
        goto L3
    L5:
        r9.b();
        r9.c(r3);
        int r5 = r3;
    L6:
        int r1 = 0;
    L7:
        r9.c(r0.c(), 0, 7);
        r0.f(0);
        int r6 = r0.C();
        if (r6 != 44096) goto L10;
    L15:
        r1 = r1 + 1;
        if (r1 >= 4) goto L17;
        int r7 = n.a(r0.c(), r6);
        if (r7 == (-1)) goto L20;
        r9.c(r7 - 7);
        goto L7
    L20:
        return false;
    L17:
        return true;
    L10:
        if (r6 == 44097) goto L15;
        r9.b();
        r5 = r5 + 1;
        if ((r5 - r3) >= 8192) goto L13;
        r9.c(r5);
        goto L6
    L13:
        return false;
    }
}
