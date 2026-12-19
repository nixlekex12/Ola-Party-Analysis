package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k7 implements o7 {
    private final List a;
    private final ro[] b;
    private boolean c;
    private int d;
    private int e;
    private long f;

    public k7(List r3) {
        this.a = r3;
        this.b = new ro[r3.size()];
        this.f = -9223372036854775807L;
    }

    private boolean a(yg r3, int r4) {
        if (r3.a() != 0) goto L6;
        return false;
    L6:
        if (r3.w() == r4) goto L8;
        this.c = false;
    L8:
        this.d--;
        return this.c;
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.c = false;
        this.f = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if ((r5 & 4) != 0) goto L5;
        return;
    L5:
        this.c = true;
        if (r3 == (-9223372036854775807L)) goto L8;
        this.f = r3;
    L8:
        this.e = 0;
        this.d = 2;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r6, ep.d r7) {
        int r0 = 0;
    L4:
        if (r0 >= this.b.length) goto L6;
        ep.a r1 = (ep.a) this.a.get(r0);
        r7.a();
        ro r2 = r6.a(r7.c(), 3);
        r2.a(new d9.b().c(r7.b()).f("application/dvbsubs").a(Collections.singletonList(r1.c)).e(r1.a).a());
        this.b[r0] = r2;
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.applovin.impl.o7
    public void a(yg r7) {
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.d == 2) goto L7;
    L9:
        int r1 = 0;
        if (this.d == 1) goto L12;
    L14:
        int r0 = r7.d();
        int r2 = r7.a();
        ro[] r3 = this.b;
        int r4 = r3.length;
    L15:
        if (r1 >= r4) goto L17;
        ro r5 = r3[r1];
        r7.f(r0);
        r5.a(r7, r2);
        r1 = r1 + 1;
        goto L15
    L17:
        this.e += r2;
        return;
    L12:
        if (a(r7, 0) == true) goto L14;
        return;
    L7:
        if (a(r7, 32) == true) goto L9;
    }

    @Override // com.applovin.impl.o7
    public void b() {
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.f == (-9223372036854775807L)) goto L9;
        ro[] r0 = this.b;
        int r1 = r0.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L9;
        r0[r2].a(this.f, 1, this.e, 0, null);
        r2 = r2 + 1;
    L9:
        this.c = false;
    }
}
