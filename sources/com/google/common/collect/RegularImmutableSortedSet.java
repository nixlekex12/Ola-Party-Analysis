package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    static final RegularImmutableSortedSet<Comparable> NATURAL_EMPTY_SET = null;

    @VisibleForTesting
    final transient ImmutableList<E> elements;

    static {
        NATURAL_EMPTY_SET = new RegularImmutableSortedSet(ImmutableList.of(), Ordering.natural());
    }

    RegularImmutableSortedSet(ImmutableList<E> r1, Comparator<? super E> r2) {
        super(r2);
        this.elements = r1;
    }

    private int unsafeBinarySearch(Object r3) throws ClassCastException {
        return Collections.binarySearch(this.elements, r3, unsafeComparator());
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        return this.elements;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @CheckForNull
    public E ceiling(E r2) {
        int r3 = tailIndex(r2, true);
        if (r3 != size()) goto L6;
        return null;
    L6:
        return this.elements.get(r3);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object r2) {
        if (r2 == null) goto L11;
        if (unsafeBinarySearch(r2) < 0) goto L12;
        return true;
    L12:
        return false;
    L13:
        return false;
    L11:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> r7) {
        if ((r7 instanceof k0) == false) goto L6;
        r7 = ((k0) r7).elementSet();
    L6:
        if (y0.b(comparator(), r7) == false) goto L29;
        if (r7.size() <= 1) goto L29;
        h1<E> r0 = iterator();
        Iterator<?> r8 = r7.iterator();
        if (r0.hasNext() == true) goto L13;
        return false;
    L13:
        Object r2 = r8.next();
        E r4 = r0.next();
    L31:
        int r5 = unsafeCompare(r4, r2);     // Catch: Throwable -> L30
        if (r5 < 0) goto L17;
        if (r5 == 0) goto L22;
        if (r5 <= 0) goto L31;
    L22:
        if (r8.hasNext() == false) goto L23;
        r2 = r8.next();     // Catch: Throwable -> L30
        goto L31
    L23:
        return true;
    L17:
        if (r0.hasNext() == false) goto L18;
        r4 = r0.next();     // Catch: Throwable -> L30
        goto L31
    L18:
        return false;
    L27:
        return false;
    L29:
        return super.containsAll(r7);
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(Object[] r2, int r3) {
        return this.elements.copyIntoArray(r2, r3);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet<E> createDescendingSet() {
        Comparator r0 = Collections.reverseOrder(this.comparator);
        if (isEmpty() == false) goto L6;
        return ImmutableSortedSet.emptySet(r0);
    L6:
        return new RegularImmutableSortedSet(this.elements.reverse(), r0);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public h1<E> descendingIterator() {
        return this.elements.reverse().iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof Set) == true) goto L8;
        return false;
    L8:
        Set r7 = (Set) r6;
        if (size() == r7.size()) goto L12;
        return false;
    L12:
        if (isEmpty() == false) goto L15;
        return true;
    L15:
        if (y0.b(this.comparator, r7) == false) goto L28;
        Iterator<E> r8 = r7.iterator();
        h1<E> r1 = iterator();     // Catch: Throwable -> L26
    L19:
        if (r1.hasNext() == false) goto L25;
        E r3 = r1.next();     // Catch: Throwable -> L26
        E r4 = r8.next();     // Catch: Throwable -> L26
        if (r4 == null) goto L24;
        if (unsafeCompare(r3, r4) == 0) goto L19;
    L24:
        return false;
    L25:
        return true;
    L26:
        return false;
    L28:
        return containsAll(r7);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E first() {
        if (isEmpty() == true) goto L7;
        return this.elements.get(0);
    L7:
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @CheckForNull
    public E floor(E r2) {
        int r3 = headIndex(r2, true) - 1;
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.elements.get(r3);
    }

    RegularImmutableSortedSet<E> getSubSet(int r3, int r4) {
        if (r3 == 0) goto L4;
    L6:
        if (r3 >= r4) goto L10;
        return new RegularImmutableSortedSet(this.elements.subList(r3, r4), this.comparator);
    L10:
        return ImmutableSortedSet.emptySet(this.comparator);
    L4:
        if (r4 != size()) goto L6;
        return this;
    }

    int headIndex(E r3, boolean r4) {
        int r5 = Collections.binarySearch(this.elements, com.google.common.base.o.p(r3), comparator());
        if (r5 < 0) goto L8;
        if (r4 == true) goto L6;
        return r5;
    L6:
        return r5 + 1;
    L8:
        return ~r5;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet<E> headSetImpl(E r1, boolean r2) {
        return getSubSet(0, headIndex(r1, r2));
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @CheckForNull
    public E higher(E r2) {
        int r3 = tailIndex(r2, false);
        if (r3 != size()) goto L6;
        return null;
    L6:
        return this.elements.get(r3);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    int indexOf(@CheckForNull Object r4) {
        if (r4 != null) goto L10;
        return -1;
    L10:
        int r5 = Collections.binarySearch(this.elements, r4, unsafeComparator());     // Catch: ClassCastException -> L9
        if (r5 >= 0) goto L8;
        return -1;
    L8:
        return r5;
    L13:
        return -1;
    }

    @Override // com.google.common.collect.ImmutableCollection
    @CheckForNull
    Object[] internalArray() {
        return this.elements.internalArray();
    }

    @Override // com.google.common.collect.ImmutableCollection
    int internalArrayEnd() {
        return this.elements.internalArrayEnd();
    }

    @Override // com.google.common.collect.ImmutableCollection
    int internalArrayStart() {
        return this.elements.internalArrayStart();
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.elements.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public h1<E> iterator() {
        return this.elements.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E last() {
        if (isEmpty() == true) goto L7;
        return this.elements.get(size() - 1);
    L7:
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @CheckForNull
    public E lower(E r2) {
        int r3 = headIndex(r2, false) - 1;
        if (r3 != (-1)) goto L6;
        return null;
    L6:
        return this.elements.get(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.elements.size();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet<E> subSetImpl(E r1, boolean r2, E r3, boolean r4) {
        return tailSetImpl(r1, r2).headSetImpl(r3, r4);
    }

    int tailIndex(E r3, boolean r4) {
        int r5 = Collections.binarySearch(this.elements, com.google.common.base.o.p(r3), comparator());
        if (r5 < 0) goto L9;
        if (r4 == false) goto L7;
        return r5;
    L7:
        return r5 + 1;
    L9:
        return ~r5;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet<E> tailSetImpl(E r1, boolean r2) {
        return getSubSet(tailIndex(r1, r2), size());
    }

    Comparator<Object> unsafeComparator() {
        return this.comparator;
    }
}
