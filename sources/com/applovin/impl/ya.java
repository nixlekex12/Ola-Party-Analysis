package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class ya extends AbstractCollection implements Serializable {
    private static final Object[] a = null;

    static abstract class a extends b {
        Object[] a;
        int b;
        boolean c;

        a(int r2) {
            n3.a(r2, "initialCapacity");
            this.a = new Object[r2];
            this.b = 0;
        }

        private void a(int r4) {
            Object[] r0 = this.a;
            if (r0.length >= r4) goto L7;
            this.a = Arrays.copyOf(r0, b.a(r0.length, r4));
        L5:
            this.c = false;
            return;
        L7:
            if (this.c == false) goto L10;
            this.a = (Object[]) r0.clone();
            goto L5
        }

        public a a(Object r4) {
            Preconditions.checkNotNull(r4);
            a(this.b + 1);
            Object[] r0 = this.a;
            int r1 = this.b;
            this.b = r1 + 1;
            r0[r1] = r4;
            return this;
        }
    }

    public static abstract class b {
        b() {
        }

        static int a(int r1, int r2) {
            if (r2 < 0) goto L10;
            int r3 = (r1 + (r1 >> 1)) + 1;
            if (r3 >= r2) goto L6;
            r3 = Integer.highestOneBit(r2 - 1) << 1;
        L6:
            if (r3 >= 0) goto L11;
            return Integer.MAX_VALUE;
        L11:
            return r3;
        L10:
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }

    static {
        a = new Object[0];
    }

    ya() {
    }

    abstract int a(Object[] r1, int r2);

    public ab a() {
        if (isEmpty() == false) goto L6;
        return ab.h();
    L6:
        return ab.a(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r1) {
        throw new UnsupportedOperationException();
    }

    Object[] b() {
        return null;
    }

    int c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract boolean contains(Object r1);

    int d() {
        throw new UnsupportedOperationException();
    }

    abstract boolean e();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public abstract qp iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r4) {
        Preconditions.checkNotNull(r4);
        int r0 = size();
        if (r4.length >= r0) goto L10;
        Object[] r1 = b();
        if (r1 != null) goto L7;
        r4 = cg.b(r4, r0);
    L12:
        a(r4, 0);
        return r4;
    L7:
        return jh.a(r1, d(), c(), r4);
    L10:
        if (r4.length <= r0) goto L12;
        r4[r0] = null;
        goto L12
    }
}
