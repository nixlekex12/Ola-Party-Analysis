package com.applovin.impl;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ki extends eb {
    static final ki i = null;
    final transient Object[] c;
    final transient Object[] d;
    private final transient int f;
    private final transient int g;
    private final transient int h;

    static {
        i = new ki(new Object[0], 0, null, 0, 0);
    }

    ki(Object[] r1, int r2, Object[] r3, int r4, int r5) {
        this.c = r1;
        this.d = r3;
        this.f = r4;
        this.g = r2;
        this.h = r5;
    }

    @Override // com.applovin.impl.ya
    int a(Object[] r4, int r5) {
        System.arraycopy(this.c, 0, r4, r5, this.h);
        return r5 + this.h;
    }

    @Override // com.applovin.impl.ya
    Object[] b() {
        return this.c;
    }

    @Override // com.applovin.impl.ya
    int c() {
        return this.h;
    }

    @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r5) {
        Object[] r0 = this.d;
        if (r5 == null) goto L15;
        if (r0 == null) goto L15;
        int r2 = ia.a(r5);
    L7:
        int r3 = r2 & this.f;
        Object r4 = r0[r3];
        if (r4 == null) goto L9;
        if (r4.equals(r5) == true) goto L12;
        r2 = r3 + 1;
        goto L7
    L12:
        return true;
    L9:
        return false;
    L15:
        return false;
    }

    @Override // com.applovin.impl.ya
    int d() {
        return 0;
    }

    @Override // com.applovin.impl.ya
    boolean e() {
        return false;
    }

    @Override // com.applovin.impl.eb
    ab f() {
        return ab.b(this.c, this.h);
    }

    @Override // com.applovin.impl.eb
    boolean g() {
        return true;
    }

    @Override // com.applovin.impl.eb, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.g;
    }

    @Override // com.applovin.impl.eb, com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public qp iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.h;
    }
}
