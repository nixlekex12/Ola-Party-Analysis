package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class ImmutableRangeMap<K extends Comparable<?>, V> implements r0<K, V>, Serializable {
    private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = null;
    private static final long serialVersionUID = 0;
    private final transient ImmutableList<Range<K>> ranges;
    private final transient ImmutableList<V> values;

    private static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        SerializedForm(ImmutableMap<Range<K>, V> r1) {
            this.mapOfRanges = r1;
        }

        Object createRangeMap() {
            a r0 = new a();
            h1<Map.Entry<Range<K>, V>> r1 = this.mapOfRanges.entrySet().iterator();
        L4:
            if (r1.hasNext() == false) goto L7;
            Map.Entry<Range<K>, V> r2 = r1.next();
            r0.b(r2.getKey(), r2.getValue());
            goto L4
        L7:
            return r0.a();
        }

        Object readResolve() {
            if (this.mapOfRanges.isEmpty() == false) goto L7;
            return ImmutableRangeMap.of();
        L7:
            return createRangeMap();
        }
    }

    @DoNotMock
    public static final class a<K extends Comparable<?>, V> {
        private final List<Map.Entry<Range<K>, V>> a;

        public a() {
            this.a = Lists.i();
        }

        public ImmutableRangeMap<K, V> a() {
            Collections.sort(this.a, Range.rangeLexOrdering().onKeys());
            ImmutableList.a r0 = new ImmutableList.a(this.a.size());
            ImmutableList.a r1 = new ImmutableList.a(this.a.size());
            int r2 = 0;
        L4:
            if (r2 >= this.a.size()) goto L16;
            Range<K> r3 = this.a.get(r2).getKey();
            if (r2 <= 0) goto L14;
            Range<K> r4 = this.a.get(r2 - 1).getKey();
            if (r3.isConnected(r4) == false) goto L14;
            if (r3.intersection(r4).isEmpty() == true) goto L14;
            String r5 = String.valueOf(r4);
            String r6 = String.valueOf(r3);
            StringBuilder r7 = new StringBuilder((r5.length() + 47) + r6.length());
            r7.append("Overlapping ranges: range ");
            r7.append(r5);
            r7.append(" overlaps with entry ");
            r7.append(r6);
            throw new IllegalArgumentException(r7.toString());
        L14:
            r0.i(r3);
            r1.i(this.a.get(r2).getValue());
            r2 = r2 + 1;
            goto L4
        L16:
            return new ImmutableRangeMap(r0.k(), r1.k());
        }

        @CanIgnoreReturnValue
        public a<K, V> b(Range<K> r3, V r4) {
            com.google.common.base.o.p(r3);
            com.google.common.base.o.p(r4);
            com.google.common.base.o.k(!r3.isEmpty(), "Range must not be empty, but was %s", r3);
            this.a.add(Maps.j(r3, r4));
            return this;
        }
    }

    static {
        EMPTY = new ImmutableRangeMap(ImmutableList.of(), ImmutableList.of());
    }

    ImmutableRangeMap(ImmutableList<Range<K>> r1, ImmutableList<V> r2) {
        this.ranges = r1;
        this.values = r2;
    }

    static /* synthetic */ ImmutableList access$000(ImmutableRangeMap r0) {
        return r0.ranges;
    }

    public static <K extends Comparable<?>, V> a<K, V> builder() {
        return new a();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(r0<K, ? extends V> r4) {
        if ((r4 instanceof ImmutableRangeMap) == true) goto L5;
        Map<Range<K>, ? extends V> r5 = r4.asMapOfRanges();
        ImmutableList.a r0 = new ImmutableList.a(r5.size());
        ImmutableList.a r1 = new ImmutableList.a(r5.size());
        Iterator r6 = r5.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L11;
        Map.Entry r2 = (Map.Entry) r6.next();
        r0.i((Range) r2.getKey());
        r1.i(r2.getValue());
        goto L8
    L11:
        return new ImmutableRangeMap(r0.k(), r1.k());
    L5:
        return (ImmutableRangeMap) r4;
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return (ImmutableRangeMap<K, V>) EMPTY;
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> r1, V r2) {
        return new ImmutableRangeMap(ImmutableList.of(r1), ImmutableList.of(r2));
    }

    public ImmutableMap<Range<K>, V> asDescendingMapOfRanges() {
        if (this.ranges.isEmpty() == false) goto L7;
        return ImmutableMap.of();
    L7:
        return new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse());
    }

    /* JADX INFO: renamed from: asDescendingMapOfRanges, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Map mo19asDescendingMapOfRanges() {
        return asDescendingMapOfRanges();
    }

    @Override // com.google.common.collect.r0
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        if (this.ranges.isEmpty() == false) goto L7;
        return ImmutableMap.of();
    L7:
        return new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    @Override // com.google.common.collect.r0
    public /* bridge */ /* synthetic */ Map asMapOfRanges() {
        return asMapOfRanges();
    }

    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof r0) == true) goto L5;
        return false;
    L5:
        return asMapOfRanges().equals(((r0) r2).asMapOfRanges());
    }

    @CheckForNull
    public V get(K r6) {
        int r0 = SortedLists.a(this.ranges, Range.lowerBoundFn(), Cut.belowValue(r6), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        if (this.ranges.get(r0).contains(r6) == true) goto L8;
        return null;
    L8:
        return this.values.get(r0);
    }

    @CheckForNull
    public Map.Entry<Range<K>, V> getEntry(K r6) {
        int r0 = SortedLists.a(this.ranges, Range.lowerBoundFn(), Cut.belowValue(r6), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (r0 != (-1)) goto L5;
        return null;
    L5:
        Range<K> r2 = this.ranges.get(r0);
        if (r2.contains(r6) == true) goto L8;
        return null;
    L8:
        return Maps.j(r2, this.values.get(r0));
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @DoNotCall
    @Deprecated
    public final void put(Range<K> r1, V r2) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void putAll(r0<K, V> r1) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void putCoalescing(Range<K> r1, V r2) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall
    @Deprecated
    public final void remove(Range<K> r1) {
        throw new UnsupportedOperationException();
    }

    public Range<K> span() {
        if (this.ranges.isEmpty() == true) goto L7;
        Range<K> r0 = this.ranges.get(0);
        ImmutableList<Range<K>> r1 = this.ranges;
        return Range.create(r0.lowerBound, r1.get(r1.size() - 1).upperBound);
    L7:
        throw new NoSuchElementException();
    }

    public ImmutableRangeMap<K, V> subRangeMap(final Range<K> r10) {
        if (((Range) com.google.common.base.o.p(r10)).isEmpty() == false) goto L7;
        return of();
    L7:
        if (this.ranges.isEmpty() == false) goto L9;
    L17:
        return this;
    L9:
        if (r10.encloses(span()) == true) goto L17;
        ImmutableList<Range<K>> r0 = this.ranges;
        com.google.common.base.g r1 = Range.upperBoundFn();
        Comparable r2 = r10.lowerBound;
        SortedLists.KeyPresentBehavior r3 = SortedLists.KeyPresentBehavior.FIRST_AFTER;
        SortedLists.KeyAbsentBehavior r4 = SortedLists.KeyAbsentBehavior.NEXT_HIGHER;
        final int r5 = SortedLists.a(r0, r1, r2, r3, r4);
        int r6 = SortedLists.a(this.ranges, Range.lowerBoundFn(), r10.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, r4);
        if (r5 >= r6) goto L14;
        final int r7 = r6 - r5;
        final ImmutableList<Range<K>> r8 = new AnonymousClass1(this, r7, r5, r10);
        final ImmutableList<V> r9 = this.values.subList(r5, r6);
        return (ImmutableRangeMap<K, V>) new AnonymousClass2(this, r8, r9, r10, this);
    L14:
        return of();
    }

    /* JADX INFO: renamed from: subRangeMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ r0 mo20subRangeMap(Range r1) {
        return subRangeMap(r1);
    }

    public String toString() {
        return asMapOfRanges().toString();
    }

    Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }
}
