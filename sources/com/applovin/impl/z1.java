package com.applovin.impl;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 implements g5 {
    private final boolean a;
    private final ArrayList b;
    private int c;
    private j5 d;

    protected z1(boolean r2) {
        this.a = r2;
        this.b = new ArrayList(1);
    }

    @Override // com.applovin.impl.g5
    public final void a(yo r2) {
        a1.a(r2);
        if (this.b.contains(r2) == true) goto L6;
        this.b.add(r2);
        this.c++;
        return;
    }

    protected final void b(j5 r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.c) goto L6;
        ((yo) this.b.get(r0)).b(this, r4, this.a);
        r0 = r0 + 1;
        goto L4
    }

    protected final void c(j5 r4) {
        this.d = r4;
        int r0 = 0;
    L4:
        if (r0 >= this.c) goto L6;
        ((yo) this.b.get(r0)).a(this, r4, this.a);
        r0 = r0 + 1;
        goto L4
    }

    protected final void d(int r5) {
        j5 r0 = (j5) yp.a(this.d);
        int r1 = 0;
    L4:
        if (r1 >= this.c) goto L6;
        ((yo) this.b.get(r1)).a(this, r0, this.a, r5);
        r1 = r1 + 1;
        goto L4
    }

    @Override // com.applovin.impl.g5
    public /* synthetic */ Map e() {
        return kx.a(this);
    }

    protected final void g() {
        j5 r0 = (j5) yp.a(this.d);
        int r1 = 0;
    L4:
        if (r1 >= this.c) goto L6;
        ((yo) this.b.get(r1)).c(this, r0, this.a);
        r1 = r1 + 1;
        goto L4
    L6:
        this.d = null;
    }
}
