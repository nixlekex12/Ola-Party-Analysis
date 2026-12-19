package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.j2objc.annotations.Weak;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class a1 {

    static class a<E> extends Multisets.c<E> implements SortedSet<E> {

        @Weak
        private final z0<E> a;

        a(z0<E> r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Multisets.c
        /* bridge */ /* synthetic */ k0 a() {
            return b();
        }

        final z0<E> b() {
            return this.a;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public E first() {
            return (E) a1.a(b().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(@ParametricNullness E r3) {
            return b().headMultiset(r3, BoundType.OPEN).elementSet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Multisets.e(b().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        @ParametricNullness
        public E last() {
            return (E) a1.a(b().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(@ParametricNullness E r4, @ParametricNullness E r5) {
            return b().subMultiset(r4, BoundType.CLOSED, r5, BoundType.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(@ParametricNullness E r3) {
            return b().tailMultiset(r3, BoundType.CLOSED).elementSet();
        }
    }

    @GwtIncompatible
    static class b<E> extends a<E> implements NavigableSet<E> {
        b(z0<E> r1) {
            super(r1);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E ceiling(@ParametricNullness E r3) {
            return (E) a1.b(b().tailMultiset(r3, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new b(b().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E floor(@ParametricNullness E r3) {
            return (E) a1.b(b().headMultiset(r3, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@ParametricNullness E r3, boolean r4) {
            return new b(b().headMultiset(r3, BoundType.forBoolean(r4)));
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E higher(@ParametricNullness E r3) {
            return (E) a1.b(b().tailMultiset(r3, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E lower(@ParametricNullness E r3) {
            return (E) a1.b(b().headMultiset(r3, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollFirst() {
            return (E) a1.b(b().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollLast() {
            return (E) a1.b(b().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@ParametricNullness E r3, boolean r4, @ParametricNullness E r5, boolean r6) {
            return new b(b().subMultiset(r3, BoundType.forBoolean(r4), r5, BoundType.forBoolean(r6)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@ParametricNullness E r3, boolean r4) {
            return new b(b().tailMultiset(r3, BoundType.forBoolean(r4)));
        }
    }

    static /* synthetic */ Object a(k0.a r0) {
        return d(r0);
    }

    static /* synthetic */ Object b(k0.a r0) {
        return c(r0);
    }

    @CheckForNull
    private static <E> E c(@CheckForNull k0.a<E> r0) {
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getElement();
    }

    private static <E> E d(@CheckForNull k0.a<E> r0) {
        if (r0 == null) goto L6;
        return r0.getElement();
    L6:
        throw new NoSuchElementException();
    }
}
