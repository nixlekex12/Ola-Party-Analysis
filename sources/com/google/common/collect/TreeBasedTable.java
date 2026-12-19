package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {
    private static final long serialVersionUID = 0;
    private final Comparator<? super C> columnComparator;

    private static class Factory<C, V> implements com.google.common.base.s<TreeMap<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super C> comparator;

        Factory(Comparator<? super C> r1) {
            this.comparator = r1;
        }

        @Override // com.google.common.base.s
        public /* bridge */ /* synthetic */ Object get() {
            return get();
        }

        @Override // com.google.common.base.s
        public TreeMap<C, V> get() {
            return new TreeMap(this.comparator);
        }
    }

    class a extends AbstractIterator<C> {

        @CheckForNull
        C c;
        final /* synthetic */ Iterator d;
        final /* synthetic */ Comparator f;

        a(TreeBasedTable r1, Iterator r2, Comparator r3) {
            this.d = r2;
            this.f = r3;
        }

        @Override // com.google.common.collect.AbstractIterator
        @CheckForNull
        protected C a() {
        L3:
            if (this.d.hasNext() == false) goto L13;
            C r0 = (C) this.d.next();
            C r1 = this.c;
            if (r1 != null) goto L7;
        L9:
            boolean r2 = false;
        L10:
            if (r2 == true) goto L3;
            this.c = r0;
            return r0;
        L7:
            if (this.f.compare(r0, r1) != 0) goto L9;
            r2 = true;
            goto L10
        L13:
            this.c = null;
            return b();
        }
    }

    private class b extends StandardTable<R, C, V>.g implements SortedMap<C, V> {

        @CheckForNull
        final C d;

        @CheckForNull
        final C f;

        @CheckForNull
        transient SortedMap<C, V> g;
        final /* synthetic */ TreeBasedTable h;

        b(TreeBasedTable r2, R r3) {
            this(r2, r3, null, null);
        }

        b(TreeBasedTable r1, @CheckForNull R r2, @CheckForNull C r3, C r4) {
            this.h = r1;
            super(r1, r2);
            this.d = r3;
            this.f = r4;
            if (r3 == null) goto L9;
            if (r4 == null) goto L9;
            if (i(r3, r4) <= 0) goto L9;
            boolean r5 = false;
        L10:
            com.google.common.base.o.d(r5);
            return;
        L9:
            r5 = true;
            goto L10
        }

        @Override // java.util.SortedMap
        public Comparator<? super C> comparator() {
            return this.h.columnComparator();
        }

        @Override // com.google.common.collect.StandardTable.g, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            if (l(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (super.containsKey(r2) == false) goto L7;
            return true;
        }

        @Override // com.google.common.collect.StandardTable.g
        @CheckForNull
        /* bridge */ /* synthetic */ Map d() {
            return j();
        }

        @Override // com.google.common.collect.StandardTable.g
        void f() {
            m();
            SortedMap<C, V> r0 = this.g;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == false) goto L9;
            this.h.backingMap.remove(this.a);
            this.g = null;
            this.b = null;
            return;
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L7;
            return (C) ((SortedMap) r0).firstKey();
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> headMap(C r5) {
            com.google.common.base.o.d(l(com.google.common.base.o.p(r5)));
            return new b(this.h, this.a, this.d, r5);
        }

        int i(Object r2, Object r3) {
            return comparator().compare(r2, r3);
        }

        @CheckForNull
        SortedMap<C, V> j() {
            m();
            SortedMap<C, V> r0 = this.g;
            if (r0 == null) goto L11;
            C r1 = this.d;
            if (r1 == null) goto L7;
            r0 = r0.tailMap(r1);
        L7:
            C r2 = this.f;
            if (r2 != null) goto L10;
            return r0;
        L10:
            return r0.headMap(r2);
        L11:
            return null;
        }

        public SortedSet<C> k() {
            return new Maps.o(this);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Set keySet() {
            return k();
        }

        boolean l(@CheckForNull Object r2) {
            if (r2 == null) goto L12;
            C r0 = this.d;
            if (r0 != null) goto L6;
        L7:
            C r1 = this.f;
            if (r1 != null) goto L10;
        L11:
            return true;
        L10:
            if (i(r1, r2) <= 0) goto L12;
        L6:
            if (i(r0, r2) <= 0) goto L7;
        L12:
            return false;
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            g();
            Map<C, V> r0 = this.b;
            if (r0 == null) goto L7;
            return (C) ((SortedMap) r0).lastKey();
        L7:
            throw new NoSuchElementException();
        }

        void m() {
            SortedMap<C, V> r0 = this.g;
            if (r0 != null) goto L5;
        L8:
            this.g = (SortedMap) this.h.backingMap.get(this.a);
            return;
        L5:
            if (r0.isEmpty() == true) goto L7;
            return;
        L7:
            if (this.h.backingMap.containsKey(this.a) == true) goto L8;
        }

        @Override // com.google.common.collect.StandardTable.g, java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V put(C r2, V r3) {
            com.google.common.base.o.d(l(com.google.common.base.o.p(r2)));
            return (V) super.put(r2, r3);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> subMap(C r4, C r5) {
            if (l(com.google.common.base.o.p(r4)) == true) goto L5;
        L7:
            boolean r0 = false;
        L8:
            com.google.common.base.o.d(r0);
            return new b(this.h, this.a, r4, r5);
        L5:
            if (l(com.google.common.base.o.p(r5)) == false) goto L7;
            r0 = true;
            goto L8
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> tailMap(C r5) {
            com.google.common.base.o.d(l(com.google.common.base.o.p(r5)));
            return new b(this.h, this.a, r5, this.f);
        }
    }

    TreeBasedTable(Comparator<? super R> r2, Comparator<? super C> r3) {
        super(new TreeMap(r2), new Factory(r3));
        this.columnComparator = r3;
    }

    public static /* synthetic */ Iterator a(Map r0) {
        return lambda$createColumnKeyIterator$0(r0);
    }

    public static <R extends Comparable, C extends Comparable, V> TreeBasedTable<R, C, V> create() {
        return new TreeBasedTable(Ordering.natural(), Ordering.natural());
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(TreeBasedTable<R, C, ? extends V> r3) {
        TreeBasedTable<R, C, V> r0 = new TreeBasedTable(r3.rowComparator(), r3.columnComparator());
        r0.putAll(r3);
        return r0;
    }

    public static <R, C, V> TreeBasedTable<R, C, V> create(Comparator<? super R> r1, Comparator<? super C> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        return new TreeBasedTable(r1, r2);
    }

    private static /* synthetic */ Iterator lambda$createColumnKeyIterator$0(Map r0) {
        return r0.keySet().iterator();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map column(Object r1) {
        return super.column(r1);
    }

    @Deprecated
    public Comparator<? super C> columnComparator() {
        return this.columnComparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map columnMap() {
        return super.columnMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.contains(r1, r2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean containsColumn(@CheckForNull Object r1) {
        return super.containsColumn(r1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean containsRow(@CheckForNull Object r1) {
        return super.containsRow(r1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean containsValue(@CheckForNull Object r1) {
        return super.containsValue(r1);
    }

    @Override // com.google.common.collect.StandardTable
    Iterator<C> createColumnKeyIterator() {
        Comparator<? super C> r0 = columnComparator();
        return new a(this, Iterators.o(g0.n(this.backingMap.values(), new g1()), r0), r0);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.get(r1, r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(Object r1, Object r2, Object r3) {
        return super.put(r1, r2, r3);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ void putAll(c1 r1) {
        super.putAll(r1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.remove(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map row(Object r1) {
        return row(r1);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public SortedMap<C, V> row(R r2) {
        return new b(this, r2);
    }

    @Deprecated
    public Comparator<? super R> rowComparator() {
        Comparator<? super R> r0 = rowKeySet().comparator();
        Objects.requireNonNull(r0);
        return r0;
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return rowKeySet();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map rowMap() {
        return rowMap();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.c1
    public SortedMap<R, Map<C, V>> rowMap() {
        return super.rowMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }
}
