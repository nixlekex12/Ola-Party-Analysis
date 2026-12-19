package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class nj {

    class a extends c {
        final /* synthetic */ Set a;
        final /* synthetic */ Set b;

        /* JADX INFO: renamed from: com.applovin.impl.nj$a$a, reason: collision with other inner class name */
        class C0132a extends d {
            final Iterator c;
            final /* synthetic */ a d;

            C0132a(a r1) {
                this.d = r1;
                this.c = r1.a.iterator();
            }

            @Override // com.applovin.impl.d
            protected Object a() {
            L3:
                if (this.c.hasNext() == false) goto L8;
                Object r0 = this.c.next();
                if (this.d.b.contains(r0) == false) goto L3;
                return r0;
            L8:
                return b();
            }
        }

        a(Set r1, Set r2) {
            this.a = r1;
            this.b = r2;
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            if (this.a.contains(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.contains(r2) == false) goto L7;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection r2) {
            if (this.a.containsAll(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.containsAll(r2) == false) goto L7;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.b, this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public qp iterator() {
            return new C0132a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator r0 = this.a.iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L8;
            Object r2 = r0.next();
            if (this.b.contains(r2) == false) goto L4;
            r1 = r1 + 1;
            goto L4
        L8:
            return r1;
        }
    }

    static abstract class b extends AbstractSet {
        b() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r1) {
            return nj.a(this, r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r1) {
            return super.retainAll((Collection) Preconditions.checkNotNull(r1));
        }
    }

    public static abstract class c extends AbstractSet {
        private c() {
        }

        /* synthetic */ c(mj r1) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection r1) {
            throw new UnsupportedOperationException();
        }
    }

    static int a(Set r3) {
        Iterator r4 = r3.iterator();
        int r1 = 0;
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r2 = r4.next();
        if (r2 == null) goto L8;
        int r5 = r2.hashCode();
    L9:
        r1 = ~(~(r1 + r5));
        goto L4
    L8:
        r5 = 0;
        goto L9
    L10:
        return r1;
    }

    public static c a(Set r1, Set r2) {
        Preconditions.checkNotNull(r1, "set1");
        Preconditions.checkNotNull(r2, "set2");
        return new a(r1, r2);
    }

    public static HashSet a() {
        return new HashSet();
    }

    public static HashSet a(int r1) {
        return new HashSet(qc.a(r1));
    }

    static boolean a(Set r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L15;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    L15:
        return false;
    }

    static boolean a(Set r2, Collection r3) {
        Preconditions.checkNotNull(r3);
        if ((r3 instanceof Set) == false) goto L9;
        if (r3.size() <= r2.size()) goto L9;
        return sb.a(r2.iterator(), r3);
    L9:
        return a(r2, r3.iterator());
    }

    static boolean a(Set r2, Iterator r3) {
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.remove(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static Set b() {
        return Collections.newSetFromMap(qc.b());
    }
}
