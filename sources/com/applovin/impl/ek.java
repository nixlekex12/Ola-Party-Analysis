package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ek extends eb {
    final transient Object c;
    private transient int d;

    ek(Object r1) {
        this.c = Preconditions.checkNotNull(r1);
    }

    ek(Object r1, int r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // com.applovin.impl.ya
    int a(Object[] r2, int r3) {
        r2[r3] = this.c;
        return r3 + 1;
    }

    @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r2) {
        return this.c.equals(r2);
    }

    @Override // com.applovin.impl.ya
    boolean e() {
        return false;
    }

    @Override // com.applovin.impl.eb
    ab f() {
        return ab.a(this.c);
    }

    @Override // com.applovin.impl.eb
    boolean g() {
        if (this.d == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.eb, java.util.Collection, java.util.Set
    public final int hashCode() {
        int r0 = this.d;
        if (r0 != 0) goto L6;
        int r1 = this.c.hashCode();
        this.d = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.applovin.impl.eb, com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public qp iterator() {
        return sb.a(this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.c.toString() + ']';
    }
}
