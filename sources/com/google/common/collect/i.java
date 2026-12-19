package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class i<R, C, V> implements c1<R, C, V> {

    @CheckForNull
    @LazyInit
    private transient Set<c1.a<R, C, V>> cellSet;

    @CheckForNull
    @LazyInit
    private transient Collection<V> values;

    class a extends e1<c1.a<R, C, V>, V> {
        a(i r1, Iterator r2) {
            super(r2);
        }

        @Override // com.google.common.collect.e1
        @ParametricNullness
        /* bridge */ /* synthetic */ Object a(Object r1) {
            return b((c1.a) r1);
        }

        @ParametricNullness
        V b(c1.a<R, C, V> r1) {
            return r1.getValue();
        }
    }

    class b extends AbstractSet<c1.a<R, C, V>> {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof c1.a) == false) goto L10;
            c1.a r5 = (c1.a) r4;
            Map r0 = (Map) Maps.x(this.a.rowMap(), r5.getRowKey());
            if (r0 != null) goto L7;
            return false;
        L7:
            if (n.c(r0.entrySet(), Maps.j(r5.getColumnKey(), r5.getValue())) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<c1.a<R, C, V>> iterator() {
            return this.a.cellIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r4) {
            if ((r4 instanceof c1.a) == false) goto L10;
            c1.a r5 = (c1.a) r4;
            Map r0 = (Map) Maps.x(this.a.rowMap(), r5.getRowKey());
            if (r0 != null) goto L7;
            return false;
        L7:
            if (n.d(r0.entrySet(), Maps.j(r5.getColumnKey(), r5.getValue())) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    class c extends AbstractCollection<V> {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object r2) {
            return this.a.containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return this.a.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }
    }

    i() {
    }

    abstract Iterator<c1.a<R, C, V>> cellIterator();

    @Override // com.google.common.collect.c1
    public Set<c1.a<R, C, V>> cellSet() {
        Set<c1.a<R, C, V>> r0 = this.cellSet;
        if (r0 != null) goto L6;
        Set<c1.a<R, C, V>> r1 = createCellSet();
        this.cellSet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.c1
    public void clear() {
        Iterators.d(cellSet().iterator());
    }

    @Override // com.google.common.collect.c1
    public Set<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.c1
    public boolean contains(@CheckForNull Object r2, @CheckForNull Object r3) {
        Map r4 = (Map) Maps.x(rowMap(), r2);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (Maps.w(r4, r3) == false) goto L7;
        return true;
    }

    @Override // com.google.common.collect.c1
    public boolean containsColumn(@CheckForNull Object r2) {
        return Maps.w(columnMap(), r2);
    }

    @Override // com.google.common.collect.c1
    public boolean containsRow(@CheckForNull Object r2) {
        return Maps.w(rowMap(), r2);
    }

    @Override // com.google.common.collect.c1
    public boolean containsValue(@CheckForNull Object r3) {
        Iterator<Map<C, V>> r0 = rowMap().values().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().containsValue(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    Set<c1.a<R, C, V>> createCellSet() {
        return new b(this);
    }

    Collection<V> createValues() {
        return new c(this);
    }

    @Override // com.google.common.collect.c1
    public boolean equals(@CheckForNull Object r1) {
        return Tables.b(this, r1);
    }

    @Override // com.google.common.collect.c1
    @CheckForNull
    public V get(@CheckForNull Object r2, @CheckForNull Object r3) {
        Map r4 = (Map) Maps.x(rowMap(), r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        return (V) Maps.x(r4, r3);
    }

    @Override // com.google.common.collect.c1
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // com.google.common.collect.c1
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness R r1, @ParametricNullness C r2, @ParametricNullness V r3) {
        return row(r1).put(r2, r3);
    }

    @Override // com.google.common.collect.c1
    public void putAll(c1<? extends R, ? extends C, ? extends V> r4) {
        Iterator<c1.a<? extends R, ? extends C, ? extends V>> r5 = r4.cellSet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        c1.a<? extends R, ? extends C, ? extends V> r0 = r5.next();
        put(r0.getRowKey(), r0.getColumnKey(), r0.getValue());
        goto L4
    }

    @Override // com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r2, @CheckForNull Object r3) {
        Map r4 = (Map) Maps.x(rowMap(), r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        return (V) Maps.y(r4, r3);
    }

    @Override // com.google.common.collect.c1
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    public String toString() {
        return rowMap().toString();
    }

    @Override // com.google.common.collect.c1
    public Collection<V> values() {
        Collection<V> r0 = this.values;
        if (r0 != null) goto L6;
        Collection<V> r1 = createValues();
        this.values = r1;
        return r1;
    L6:
        return r0;
    }

    Iterator<V> valuesIterator() {
        return new a(this, cellSet().iterator());
    }
}
