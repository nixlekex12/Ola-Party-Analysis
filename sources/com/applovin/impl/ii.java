package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
class ii extends ab {
    static final ab f = null;
    final transient Object[] c;
    private final transient int d;

    static {
        f = new ii(new Object[0], 0);
    }

    ii(Object[] r1, int r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // com.applovin.impl.ab, com.applovin.impl.ya
    int a(Object[] r4, int r5) {
        System.arraycopy(this.c, 0, r4, r5, this.d);
        return r5 + this.d;
    }

    @Override // com.applovin.impl.ya
    Object[] b() {
        return this.c;
    }

    @Override // com.applovin.impl.ya
    int c() {
        return this.d;
    }

    @Override // com.applovin.impl.ya
    int d() {
        return 0;
    }

    @Override // com.applovin.impl.ya
    boolean e() {
        return false;
    }

    @Override // java.util.List
    public Object get(int r2) {
        Preconditions.checkElementIndex(r2, this.d);
        return this.c[r2];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }
}
