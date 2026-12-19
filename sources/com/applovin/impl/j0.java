package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements i8 {
    public static final m8 m = null;
    private final int a;
    private final k0 b;
    private final yg c;
    private final yg d;
    private final xg e;
    private k8 f;
    private long g;
    private long h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;

    static {
        m = new wy();
    }

    public j0() {
        this(0);
    }

    public j0(int r3) {
        if ((r3 & 2) == 0) goto L5;
        r3 = r3 | 1;
    L5:
        this.a = r3;
        this.b = new k0(true);
        this.c = new yg(2048);
        this.i = -1;
        this.h = -1;
        yg r4 = new yg(10);
        this.d = r4;
        this.e = new xg(r4.c());
    }

    private static int a(int r4, long r5) {
        return (int) ((((long) (r4 * 8)) * 1000000) / r5);
    }

    private ej a(long r12, boolean r14) {
        int r8 = a(this.i, this.b.d());
        return new n4(r12, this.h, r8, this.i, r14);
    }

    private void b(long r9, boolean r11) {
        if (this.l == false) goto L5;
        return;
    L5:
        boolean r2 = false;
        if ((this.a & 1) != 0) goto L8;
    L10:
        boolean r0 = false;
    L12:
        if (r0 == true) goto L14;
    L17:
        if (r0 == true) goto L19;
    L24:
        this.f.a(new ej.b(-9223372036854775807L));
    L25:
        this.l = true;
        return;
    L19:
        if (this.b.d() == (-9223372036854775807L)) goto L24;
        k8 r12 = this.f;
        if ((this.a & 2) == 0) goto L23;
        r2 = true;
    L23:
        r12.a(a(r9, r2));
        goto L25
    L14:
        if (this.b.d() != (-9223372036854775807L)) goto L17;
        if (r11 == true) goto L17;
        return;
    L8:
        if (this.i <= 0) goto L10;
        r0 = true;
        goto L12
    }

    private void b(j8 r10) {
        if (this.j == false) goto L5;
        return;
    L5:
        this.i = -1;
        r10.b();
        long r3 = 0;
        if (r10.f() != 0) goto L8;
        c(r10);
    L8:
        int r1 = 0;
        int r2 = 0;
    L36:
        if (r10.b(this.d.c(), 0, 2, true) == false) goto L29;
        this.d.f(0);     // Catch: EOFException -> L26
        if (k0.a(this.d.C()) == false) goto L30;
        if (r10.b(this.d.c(), 0, 4, true) == false) goto L29;
        this.e.c(14);     // Catch: EOFException -> L26
        int r6 = this.e.a(13);     // Catch: EOFException -> L26
        if (r6 <= 6) goto L27;
        r3 = r3 + ((long) r6);     // Catch: EOFException -> L26
        r2 = r2 + 1;     // Catch: EOFException -> L26
        if (r2 == 1000) goto L29;
        if (r10.a(r6 - 6, true) == true) goto L36;
    L27:
        this.j = true;     // Catch: EOFException -> L26
        throw ah.a("Malformed ADTS stream", null);     // Catch: EOFException -> L26
    L30:
        r10.b();
        if (r1 <= 0) goto L33;
        this.i = (int) (r3 / ((long) r1));
    L34:
        this.j = true;
        return;
    L33:
        this.i = -1;
    L29:
        r1 = r2;
        goto L30
    }

    private static /* synthetic */ i8[] b() {
        return new i8[]{new j0()};
    }

    private int c(j8 r7) {
        int r1 = 0;
    L3:
        r7.c(this.d.c(), 0, 10);
        this.d.f(0);
        if (this.d.z() != 4801587) goto L5;
        this.d.g(3);
        int r2 = this.d.v();
        r1 = r1 + (r2 + 10);
        r7.c(r2);
        goto L3
    L5:
        r7.b();
        r7.c(r1);
        if (this.h != (-1)) goto L8;
        this.h = r1;
    L8:
        return r1;
    }

    public static /* synthetic */ i8[] c() {
        return b();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r7, qh r8) {
        a1.b(this.f);
        long r0 = r7.a();
        int r9 = this.a;
        if ((r9 & 2) == 0) goto L5;
    L8:
        b(r7);
    L9:
        int r10 = r7.a(this.c.c(), 0, 2048);
        if (r10 != (-1)) goto L12;
        boolean r2 = true;
    L13:
        b(r0, r2);
        if (r2 == false) goto L16;
        return -1;
    L16:
        this.c.f(0);
        this.c.e(r10);
        if (this.k == true) goto L19;
        this.b.a(this.g, 4);
        this.k = true;
    L19:
        this.b.a(this.c);
        return 0;
    L12:
        r2 = false;
        goto L13
    L5:
        if ((r9 & 1) == 0) goto L9;
        if (r0 == (-1)) goto L9;
        goto L8
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r1, long r3) {
        this.k = false;
        this.b.a();
        this.g = r3;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r5) {
        this.f = r5;
        this.b.a(r5, new ep.d(0, 1));
        r5.c();
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r9) {
        int r0 = c(r9);
        int r3 = r0;
        int r2 = 0;
        int r4 = 0;
    L3:
        r9.c(this.d.c(), 0, 2);
        this.d.f(0);
        if (k0.a(this.d.C()) == true) goto L6;
    L5:
        r3 = r3 + 1;
        r9.b();
        r9.c(r3);
        r2 = 0;
        r4 = 0;
    L16:
        if ((r3 - r0) < 8192) goto L3;
        return false;
    L6:
        r2 = r2 + 1;
        if (r2 >= 4) goto L9;
    L11:
        r9.c(this.d.c(), 0, 4);
        this.e.c(14);
        int r5 = this.e.a(13);
        if (r5 <= 6) goto L5;
        r9.c(r5 - 6);
        r4 = r4 + r5;
        goto L16
    L9:
        if (r4 <= 188) goto L11;
        return true;
    }
}
