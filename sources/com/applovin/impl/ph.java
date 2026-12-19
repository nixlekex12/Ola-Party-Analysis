package com.applovin.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ph extends b {
    private final int g;
    private final int h;
    private final int[] i;
    private final int[] j;
    private final go[] k;
    private final Object[] l;
    private final HashMap m;

    public ph(Collection r6, tj r7) {
        int r0 = 0;
        super(false, r7);
        int r8 = r6.size();
        this.i = new int[r8];
        this.j = new int[r8];
        this.k = new go[r8];
        this.l = new Object[r8];
        this.m = new HashMap();
        Iterator r9 = r6.iterator();
        int r10 = 0;
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L6;
        zd r2 = (zd) r9.next();
        this.k[r1] = r2.b();
        this.j[r1] = r0;
        this.i[r1] = r10;
        r0 = r0 + this.k[r1].b();
        r10 = r10 + this.k[r1].a();
        this.l[r1] = r2.a();
        int r4 = r1 + 1;
        this.m.put(this.l[r1], Integer.valueOf(r1));
        r1 = r4;
        goto L4
    L6:
        this.g = r0;
        this.h = r10;
    }

    @Override // com.applovin.impl.go
    public int a() {
        return this.h;
    }

    @Override // com.applovin.impl.go
    public int b() {
        return this.g;
    }

    @Override // com.applovin.impl.b
    protected int b(Object r2) {
        Integer r3 = (Integer) this.m.get(r2);
        if (r3 != null) goto L6;
        return -1;
    L6:
        return r3.intValue();
    }

    @Override // com.applovin.impl.b
    protected int d(int r3) {
        return yp.a(this.i, r3 + 1, false, false);
    }

    List d() {
        return Arrays.asList(this.k);
    }

    @Override // com.applovin.impl.b
    protected int e(int r3) {
        return yp.a(this.j, r3 + 1, false, false);
    }

    @Override // com.applovin.impl.b
    protected Object f(int r2) {
        return this.l[r2];
    }

    @Override // com.applovin.impl.b
    protected int g(int r2) {
        return this.i[r2];
    }

    @Override // com.applovin.impl.b
    protected int h(int r2) {
        return this.j[r2];
    }

    @Override // com.applovin.impl.b
    protected go i(int r2) {
        return this.k[r2];
    }
}
