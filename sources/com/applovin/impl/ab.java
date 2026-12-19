package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class ab extends ya implements List, RandomAccess {
    private static final rp b = null;

    public static final class a extends ya.a {
        public a() {
            this(4);
        }

        a(int r1) {
            super(r1);
        }

        public ab a() {
            this.c = true;
            return ab.b(this.a, this.b);
        }

        public a b(Object r1) {
            super.a(r1);
            return this;
        }
    }

    static class b extends com.applovin.impl.c {
        private final ab c;

        b(ab r2, int r3) {
            super(r2.size(), r3);
            this.c = r2;
        }

        @Override // com.applovin.impl.c
        protected Object a(int r2) {
            return this.c.get(r2);
        }
    }

    class c extends ab {
        final transient int c;
        final transient int d;
        final /* synthetic */ ab f;

        c(ab r1, int r2, int r3) {
            this.f = r1;
            this.c = r2;
            this.d = r3;
        }

        @Override // com.applovin.impl.ab
        public ab a(int r3, int r4) {
            Preconditions.checkPositionIndexes(r3, r4, this.d);
            ab r0 = this.f;
            int r1 = this.c;
            return r0.a(r3 + r1, r4 + r1);
        }

        @Override // com.applovin.impl.ya
        Object[] b() {
            return this.f.b();
        }

        @Override // com.applovin.impl.ya
        int c() {
            return (this.f.d() + this.c) + this.d;
        }

        @Override // com.applovin.impl.ya
        int d() {
            return this.f.d() + this.c;
        }

        @Override // com.applovin.impl.ya
        boolean e() {
            return true;
        }

        @Override // java.util.List
        public Object get(int r3) {
            Preconditions.checkElementIndex(r3, this.d);
            return this.f.get(r3 + this.c);
        }

        @Override // com.applovin.impl.ab, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.applovin.impl.ab, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.g();
        }

        @Override // com.applovin.impl.ab, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
            return super.a(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // com.applovin.impl.ab, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
            return a(r1, r2);
        }
    }

    static {
        b = new b(ii.f, 0);
    }

    ab() {
    }

    public static ab a(Object r2) {
        return b(new Object[]{r2});
    }

    public static ab a(Object r2, Object r3) {
        return b(new Object[]{r2, r3});
    }

    public static ab a(Object r2, Object r3, Object r4, Object r5, Object r6) {
        return b(new Object[]{r2, r3, r4, r5, r6});
    }

    public static ab a(Object r2, Object r3, Object r4, Object r5, Object r6, Object r7) {
        return b(new Object[]{r2, r3, r4, r5, r6, r7});
    }

    public static ab a(Collection r1) {
        if ((r1 instanceof ya) == false) goto L9;
        ab r2 = ((ya) r1).a();
        if (r2.e() == true) goto L7;
        return r2;
    L7:
        return a(r2.toArray());
    L9:
        return b(r1.toArray());
    }

    public static ab a(Comparator r0, Iterable r1) {
        Preconditions.checkNotNull(r0);
        Object[] r2 = rb.c(r1);
        cg.a(r2);
        Arrays.sort(r2, r0);
        return a(r2);
    }

    static ab a(Object[] r1) {
        return b(r1, r1.length);
    }

    private static ab b(Object... r0) {
        return a(cg.a(r0));
    }

    static ab b(Object[] r1, int r2) {
        if (r2 != 0) goto L6;
        return h();
    L6:
        return new ii(r1, r2);
    }

    public static ab c(Object[] r1) {
        if (r1.length != 0) goto L6;
        return h();
    L6:
        return b((Object[]) r1.clone());
    }

    public static a f() {
        return new a();
    }

    public static ab h() {
        return ii.f;
    }

    @Override // com.applovin.impl.ya
    int a(Object[] r5, int r6) {
        int r0 = size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        r5[r6 + r1] = get(r1);
        r1 = r1 + 1;
        goto L3
    L6:
        return r6 + r0;
    }

    @Override // com.applovin.impl.ya
    public final ab a() {
        return this;
    }

    public ab a(int r3, int r4) {
        Preconditions.checkPositionIndexes(r3, r4, size());
        int r0 = r4 - r3;
        if (r0 != size()) goto L5;
        return this;
    L5:
        if (r0 != 0) goto L9;
        return h();
    L9:
        return b(r3, r4);
    }

    public rp a(int r2) {
        Preconditions.checkPositionIndex(r2, size());
        if (isEmpty() == false) goto L7;
        return b;
    L7:
        return new b(this, r2);
    }

    @Override // java.util.List
    public final void add(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int r1, Collection r2) {
        throw new UnsupportedOperationException();
    }

    ab b(int r2, int r3) {
        return new c(this, r2, r3 - r2);
    }

    @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r1) {
        if (indexOf(r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object r1) {
        return dc.a(this, r1);
    }

    public rp g() {
        return a(0);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int r0 = size();
        int r1 = 1;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = ~(~((r1 * 31) + get(r2).hashCode()));
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // java.util.List
    public int indexOf(Object r1) {
        if (r1 != null) goto L5;
        return -1;
    L5:
        return dc.b(this, r1);
    }

    @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public qp iterator() {
        return g();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r1) {
        if (r1 != null) goto L5;
        return -1;
    L5:
        return dc.d(this, r1);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return g();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
        return a(r1);
    }

    @Override // java.util.List
    public final Object remove(int r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return a(r1, r2);
    }
}
