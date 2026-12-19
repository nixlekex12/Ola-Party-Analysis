package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class wp {
    private final List a;
    private final ro[] b;

    public wp(List r1) {
        this.a = r1;
        this.b = new ro[r1.size()];
    }

    public void a(long r5, yg r7) {
        if (r7.a() >= 9) goto L5;
        return;
    L5:
        int r0 = r7.j();
        int r1 = r7.j();
        int r2 = r7.w();
        if (r0 == 434) goto L8;
        return;
    L8:
        if (r1 == 1195456820) goto L10;
        return;
    L10:
        if (r2 != 3) goto L15;
        a3.b(r5, r7, this.b);
        return;
    }

    public void a(k8 r9, ep.d r10) {
        int r1 = 0;
    L4:
        if (r1 >= this.b.length) goto L13;
        r10.a();
        ro r2 = r9.a(r10.c(), 3);
        d9 r3 = (d9) this.a.get(r1);
        String r4 = r3.m;
        if ("application/cea-608".equals(r4) == false) goto L8;
    L11:
        boolean r5 = true;
    L12:
        a1.a(r5, "Invalid closed caption mime type provided: " + r4);
        r2.a(new d9.b().c(r10.b()).f(r4).o(r3.d).e(r3.c).a(r3.E).a(r3.o).a());
        this.b[r1] = r2;
        r1 = r1 + 1;
        goto L4
    L8:
        if ("application/cea-708".equals(r4) == true) goto L11;
        r5 = false;
        goto L12
    }
}
