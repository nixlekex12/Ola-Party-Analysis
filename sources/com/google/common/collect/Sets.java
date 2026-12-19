package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Sets {

    static final class UnmodifiableNavigableSet<E> extends d0<E> implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;
        private final NavigableSet<E> delegate;

        @CheckForNull
        private transient UnmodifiableNavigableSet<E> descendingSet;
        private final SortedSet<E> unmodifiableDelegate;

        UnmodifiableNavigableSet(NavigableSet<E> r2) {
            this.delegate = (NavigableSet) com.google.common.base.o.p(r2);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E ceiling(@ParametricNullness E r2) {
            return this.delegate.ceiling(r2);
        }

        @Override // com.google.common.collect.d0, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.d0, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.d0, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Set delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.d0, com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected SortedSet<E> delegate() {
            return this.unmodifiableDelegate;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.x(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet<E> r0 = this.descendingSet;
            if (r0 != null) goto L6;
            UnmodifiableNavigableSet<E> r1 = new UnmodifiableNavigableSet(this.delegate.descendingSet());
            this.descendingSet = r1;
            r1.descendingSet = this;
            return r1;
        L6:
            return r0;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E floor(@ParametricNullness E r2) {
            return this.delegate.floor(r2);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@ParametricNullness E r2, boolean r3) {
            return Sets.i(this.delegate.headSet(r2, r3));
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E higher(@ParametricNullness E r2) {
            return this.delegate.higher(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E lower(@ParametricNullness E r2) {
            return this.delegate.lower(r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@ParametricNullness E r2, boolean r3, @ParametricNullness E r4, boolean r5) {
            return Sets.i(this.delegate.subSet(r2, r3, r4, r5));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@ParametricNullness E r2, boolean r3) {
            return Sets.i(this.delegate.tailSet(r2, r3));
        }
    }

    static abstract class a<E> extends AbstractSet<E> {
        a() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r1) {
            return Sets.g(this, r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r1) {
            return super.retainAll((Collection) com.google.common.base.o.p(r1));
        }
    }

    static boolean a(Set<?> r4, @CheckForNull Object r5) {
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

    static int b(Set<?> r3) {
        Iterator<?> r4 = r3.iterator();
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

    public static <E> HashSet<E> c() {
        return new HashSet();
    }

    public static <E> HashSet<E> d(int r1) {
        return new HashSet(Maps.e(r1));
    }

    public static <E> Set<E> e() {
        return Collections.newSetFromMap(Maps.r());
    }

    public static <E> LinkedHashSet<E> f() {
        return new LinkedHashSet();
    }

    static boolean g(Set<?> r2, Collection<?> r3) {
        com.google.common.base.o.p(r3);
        if ((r3 instanceof k0) == false) goto L6;
        r3 = ((k0) r3).elementSet();
    L6:
        if ((r3 instanceof Set) == false) goto L12;
        if (r3.size() <= r2.size()) goto L12;
        return Iterators.r(r2.iterator(), r3);
    L12:
        return h(r2, r3.iterator());
    }

    static boolean h(Set<?> r2, Iterator<?> r3) {
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.remove(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static <E> NavigableSet<E> i(NavigableSet<E> r1) {
        if ((r1 instanceof ImmutableCollection) == false) goto L5;
    L9:
        return r1;
    L5:
        if ((r1 instanceof UnmodifiableNavigableSet) == true) goto L9;
        return new UnmodifiableNavigableSet(r1);
    }
}
