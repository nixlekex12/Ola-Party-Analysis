package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class dg implements i8 {
    public static final m8 d = null;
    private k8 a;
    private dl b;
    private boolean c;

    static {
        d = new fw();
    }

    public dg() {
    }

    private static yg a(yg r1) {
        r1.f(0);
        return r1;
    }

    private boolean b(j8 r6) {
        fg r0 = new fg();
        if (r0.a(r6, true) == true) goto L5;
    L18:
        return false;
    L5:
        if ((r0.b & 2) != 2) goto L18;
        int r1 = Math.min(r0.i, 8);
        yg r2 = new yg(r1);
        r6.c(r2.c(), 0, r1);
        if (w8.c(a(r2)) == false) goto L12;
        dl r7 = new w8();
    L10:
        this.b = r7;
        return true;
    L12:
        if (fr.c(a(r2)) == false) goto L15;
        r7 = new fr();
        goto L10
    L15:
        if (qg.b(a(r2)) == false) goto L18;
        r7 = new qg();
        goto L10
    }

    private static /* synthetic */ i8[] b() {
        return new i8[]{new dg()};
    }

    public static /* synthetic */ i8[] c() {
        return b();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r5, qh r6) {
        a1.b(this.a);
        if (this.b != null) goto L10;
        if (b(r5) == false) goto L8;
        r5.b();
        goto L10
    L8:
        throw ah.a("Failed to determine bitstream type", null);
    L10:
        if (this.c == true) goto L13;
        ro r0 = this.a.a(0, 1);
        this.a.c();
        this.b.a(this.a, r0);
        this.c = true;
    L13:
        return this.b.a(r5, r6);
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r2, long r4) {
        dl r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r2, r4);
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.a = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r1) {
        return b(r1);
    L4:
        return false;
    }
}
