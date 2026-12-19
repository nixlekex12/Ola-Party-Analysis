package com.google.common.collect;

import android.Manifest;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements NavigableSet<E>, x0<E> {
    final transient Comparator<? super E> comparator;

    @CheckForNull
    @GwtIncompatible
    @LazyInit
    transient ImmutableSortedSet<E> descendingSet;

    private static class SerializedForm<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super E> comparator;
        final Object[] elements;

        public SerializedForm(Comparator<? super E> r1, Object[] r2) {
            this.comparator = r1;
            this.elements = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            return new a(this.comparator).o(this.elements).q();
        }
    }

    public static final class a<E> extends ImmutableSet.a<E> {
        private final Comparator<? super E> f;

        public a(Comparator<? super E> r1) {
            this.f = (Comparator) com.google.common.base.o.p(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSet.a, com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableCollection.b a(Object r1) {
            return n(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSet.a
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableSet.a i(Object r1) {
            return n(r1);
        }

        @Override // com.google.common.collect.ImmutableSet.a
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableSet.a k(Iterator r1) {
            return p(r1);
        }

        @Override // com.google.common.collect.ImmutableSet.a
        public /* bridge */ /* synthetic */ ImmutableSet m() {
            return q();
        }

        @CanIgnoreReturnValue
        public a<E> n(E r1) {
            super.i(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> o(E... r1) {
            super.j(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> p(Iterator<? extends E> r1) {
            super.k(r1);
            return this;
        }

        public ImmutableSortedSet<E> q() {
            Object[] r0 = this.a;
            ImmutableSortedSet<E> r1 = ImmutableSortedSet.construct(this.f, this.b, r0);
            this.b = r1.size();
            this.c = true;
            return r1;
        }
    }

    ImmutableSortedSet(Comparator<? super E> r1) {
        this.comparator = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> ImmutableSortedSet<E> construct(Comparator<? super E> r4, int r5, E... r6) {
        if (r5 == 0) goto L4;
        m0.c(r6, r5);
        Arrays.sort(r6, 0, r5, r4);
        int r0 = 1;
        int r1 = 1;
    L6:
        if (r0 >= r5) goto L11;
        Manifest.permission r2 = (Object) r6[r0];
        if (r4.compare(r2, (Object) r6[r1 - 1]) == 0) goto L10;
        r6[r1] = r2;
        r1 = r1 + 1;
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        Arrays.fill(r6, r1, r5, null);
        if (r1 >= (r6.length / 2)) goto L15;
        r6 = (E[]) Arrays.copyOf(r6, r1);
    L15:
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(r6, r1), r4);
    L4:
        return emptySet(r4);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterable<? extends E> r1) {
        return copyOf(Ordering.natural(), r1);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Collection<? extends E> r1) {
        return copyOf(Ordering.natural(), r1);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> r2, Iterable<? extends E> r3) {
        com.google.common.base.o.p(r2);
        if (y0.b(r2, r3) == true) goto L5;
    L9:
        Object[] r4 = g0.k(r3);
        return construct(r2, r4.length, r4);
    L5:
        if ((r3 instanceof ImmutableSortedSet) == false) goto L9;
        ImmutableSortedSet<E> r0 = (ImmutableSortedSet) r3;
        if (r0.isPartialView() == true) goto L9;
        return r0;
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> r0, Collection<? extends E> r1) {
        return copyOf(r0, r1);
    }

    public static <E> ImmutableSortedSet<E> copyOf(Comparator<? super E> r1, Iterator<? extends E> r2) {
        return new a(r1).p(r2).q();
    }

    public static <E> ImmutableSortedSet<E> copyOf(Iterator<? extends E> r1) {
        return copyOf(Ordering.natural(), r1);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet copyOf(Comparable[] r2) {
        return construct(Ordering.natural(), r2.length, (Comparable[]) r2.clone());
    }

    public static <E> ImmutableSortedSet<E> copyOfSorted(SortedSet<E> r2) {
        Comparator r0 = y0.a(r2);
        ImmutableList r3 = ImmutableList.copyOf(r2);
        if (r3.isEmpty() == false) goto L7;
        return emptySet(r0);
    L7:
        return new RegularImmutableSortedSet(r3, r0);
    }

    static <E> RegularImmutableSortedSet<E> emptySet(Comparator<? super E> r2) {
        if (Ordering.natural().equals(r2) == false) goto L7;
        return (RegularImmutableSortedSet<E>) RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    L7:
        return new RegularImmutableSortedSet(ImmutableList.of(), r2);
    }

    public static <E extends Comparable<?>> a<E> naturalOrder() {
        return new a(Ordering.natural());
    }

    public static <E> ImmutableSortedSet<E> of() {
        return RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r2) {
        return new RegularImmutableSortedSet(ImmutableList.of(r2), Ordering.natural());
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r4, Comparable r5) {
        return construct(Ordering.natural(), 2, new Comparable[]{r4, r5});
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r4, Comparable r5, Comparable r6) {
        return construct(Ordering.natural(), 3, new Comparable[]{r4, r5, r6});
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r4, Comparable r5, Comparable r6, Comparable r7) {
        return construct(Ordering.natural(), 4, new Comparable[]{r4, r5, r6, r7});
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r4, Comparable r5, Comparable r6, Comparable r7, Comparable r8) {
        return construct(Ordering.natural(), 5, new Comparable[]{r4, r5, r6, r7, r8});
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static ImmutableSortedSet of(Comparable r4, Comparable r5, Comparable r6, Comparable r7, Comparable r8, Comparable r9, Comparable... r10) {
        int r0 = r10.length + 6;
        Comparable[] r2 = new Comparable[r0];
        r2[0] = r4;
        r2[1] = r5;
        r2[2] = r6;
        r2[3] = r7;
        r2[4] = r8;
        r2[5] = r9;
        System.arraycopy(r10, 0, r2, 6, r10.length);
        return construct(Ordering.natural(), r0, r2);
    }

    public static <E> a<E> orderedBy(Comparator<E> r1) {
        return new a(r1);
    }

    private void readObject(ObjectInputStream r2) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> a<E> reverseOrder() {
        return new a(Collections.reverseOrder());
    }

    static int unsafeCompare(Comparator<?> r0, Object r1, @CheckForNull Object r2) {
        return r0.compare(r1, r2);
    }

    @CheckForNull
    public E ceiling(E r2) {
        return (E) g0.e(tailSet(r2, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.x0
    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    @GwtIncompatible
    abstract ImmutableSortedSet<E> createDescendingSet();

    @GwtIncompatible
    public abstract h1<E> descendingIterator();

    @GwtIncompatible
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @GwtIncompatible
    public ImmutableSortedSet<E> descendingSet() {
        ImmutableSortedSet<E> r0 = this.descendingSet;
        if (r0 != null) goto L6;
        ImmutableSortedSet<E> r1 = createDescendingSet();
        this.descendingSet = r1;
        r1.descendingSet = this;
        return r1;
    L6:
        return r0;
    }

    @GwtIncompatible
    public /* bridge */ /* synthetic */ NavigableSet descendingSet() {
        return descendingSet();
    }

    public E first() {
        return iterator().next();
    }

    @CheckForNull
    public E floor(E r2) {
        return (E) Iterators.m(headSet(r2, true).descendingIterator(), null);
    }

    public ImmutableSortedSet<E> headSet(E r2) {
        return headSet(r2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableSortedSet<E> headSet(E r1, boolean r2) {
        return headSetImpl(com.google.common.base.o.p(r1), r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ NavigableSet headSet(Object r1, boolean r2) {
        return headSet(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ SortedSet headSet(Object r1) {
        return headSet(r1);
    }

    abstract ImmutableSortedSet<E> headSetImpl(E r1, boolean r2);

    @CheckForNull
    @GwtIncompatible
    public E higher(E r2) {
        return (E) g0.e(tailSet(r2, false), null);
    }

    abstract int indexOf(@CheckForNull Object r1);

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract h1<E> iterator();

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public E last() {
        return descendingIterator().next();
    }

    @CheckForNull
    @GwtIncompatible
    public E lower(E r2) {
        return (E) Iterators.m(headSet(r2, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @GwtIncompatible
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @GwtIncompatible
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<E> subSet(E r3, E r4) {
        return subSet(r3, true, r4, false);
    }

    @GwtIncompatible
    public ImmutableSortedSet<E> subSet(E r2, boolean r3, E r4, boolean r5) {
        com.google.common.base.o.p(r2);
        com.google.common.base.o.p(r4);
        if (this.comparator.compare(r2, r4) > 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.d(r0);
        return subSetImpl(r2, r3, r4, r5);
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    public /* bridge */ /* synthetic */ NavigableSet subSet(Object r1, boolean r2, Object r3, boolean r4) {
        return subSet(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ SortedSet subSet(Object r1, Object r2) {
        return subSet(r1, r2);
    }

    abstract ImmutableSortedSet<E> subSetImpl(E r1, boolean r2, E r3, boolean r4);

    public ImmutableSortedSet<E> tailSet(E r2) {
        return tailSet(r2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableSortedSet<E> tailSet(E r1, boolean r2) {
        return tailSetImpl(com.google.common.base.o.p(r1), r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ NavigableSet tailSet(Object r1, boolean r2) {
        return tailSet(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ SortedSet tailSet(Object r1) {
        return tailSet(r1);
    }

    abstract ImmutableSortedSet<E> tailSetImpl(E r1, boolean r2);

    int unsafeCompare(Object r2, @CheckForNull Object r3) {
        return unsafeCompare(this.comparator, r2, r3);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this.comparator, toArray());
    }
}
