package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class h<E> extends d<E> implements z0<E> {

    @GwtTransient
    final Comparator<? super E> comparator;

    @CheckForNull
    private transient z0<E> descendingMultiset;

    class a extends q<E> {
        final /* synthetic */ h d;

        a(h r1) {
            this.d = r1;
        }

        @Override // com.google.common.collect.q
        Iterator<k0.a<E>> d() {
            return this.d.descendingEntryIterator();
        }

        @Override // com.google.common.collect.q
        z0<E> f() {
            return this.d;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.d.descendingIterator();
        }
    }

    h() {
        this(Ordering.natural());
    }

    h(Comparator<? super E> r1) {
        this.comparator = (Comparator) com.google.common.base.o.p(r1);
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    z0<E> createDescendingMultiset() {
        return new a(this);
    }

    @Override // com.google.common.collect.d
    NavigableSet<E> createElementSet() {
        return new a1.b(this);
    }

    @Override // com.google.common.collect.d
    /* bridge */ /* synthetic */ Set createElementSet() {
        return createElementSet();
    }

    abstract Iterator<k0.a<E>> descendingEntryIterator();

    Iterator<E> descendingIterator() {
        return Multisets.i(descendingMultiset());
    }

    public z0<E> descendingMultiset() {
        z0<E> r0 = this.descendingMultiset;
        if (r0 != null) goto L6;
        z0<E> r1 = createDescendingMultiset();
        this.descendingMultiset = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ SortedSet elementSet() {
        return elementSet();
    }

    @CheckForNull
    public k0.a<E> firstEntry() {
        Iterator<k0.a<E>> r0 = entryIterator();
        if (r0.hasNext() == true) goto L7;
        return null;
    L7:
        return r0.next();
    }

    @CheckForNull
    public k0.a<E> lastEntry() {
        Iterator<k0.a<E>> r0 = descendingEntryIterator();
        if (r0.hasNext() == true) goto L7;
        return null;
    L7:
        return r0.next();
    }

    @CheckForNull
    public k0.a<E> pollFirstEntry() {
        Iterator<k0.a<E>> r0 = entryIterator();
        if (r0.hasNext() == false) goto L6;
        k0.a<E> r1 = r0.next();
        k0.a<E> r2 = Multisets.g(r1.getElement(), r1.getCount());
        r0.remove();
        return r2;
    L6:
        return null;
    }

    @CheckForNull
    public k0.a<E> pollLastEntry() {
        Iterator<k0.a<E>> r0 = descendingEntryIterator();
        if (r0.hasNext() == false) goto L6;
        k0.a<E> r1 = r0.next();
        k0.a<E> r2 = Multisets.g(r1.getElement(), r1.getCount());
        r0.remove();
        return r2;
    L6:
        return null;
    }

    public z0<E> subMultiset(@ParametricNullness E r1, BoundType r2, @ParametricNullness E r3, BoundType r4) {
        com.google.common.base.o.p(r2);
        com.google.common.base.o.p(r4);
        return tailMultiset(r1, r2).headMultiset(r3, r4);
    }
}
