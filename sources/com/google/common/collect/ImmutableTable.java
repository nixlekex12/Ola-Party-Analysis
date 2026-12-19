package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableTable<R, C, V> extends i<R, C, V> implements Serializable {

    static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] r1, Object[] r2, Object[] r3, int[] r4, int[] r5) {
            this.rowKeys = r1;
            this.columnKeys = r2;
            this.cellValues = r3;
            this.cellRowIndices = r4;
            this.cellColumnIndices = r5;
        }

        static SerializedForm create(ImmutableTable<?, ?, ?> r7, int[] r8, int[] r9) {
            return new SerializedForm(r7.rowKeySet().toArray(), r7.columnKeySet().toArray(), r7.values().toArray(), r8, r9);
        }

        Object readResolve() {
            Object[] r0 = this.cellValues;
            if (r0.length == 0) goto L5;
            int r3 = 0;
            if (r0.length == 1) goto L9;
            ImmutableList.a r1 = new ImmutableList.a(r0.length);
        L11:
            Object[] r2 = this.cellValues;
            if (r3 >= r2.length) goto L15;
            r1.i(ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[r3]], this.columnKeys[this.cellColumnIndices[r3]], r2[r3]));
            r3 = r3 + 1;
            goto L11
        L15:
            return RegularImmutableTable.forOrderedComponents(r1.k(), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
        L9:
            return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], r0[0]);
        L5:
            return ImmutableTable.of();
        }
    }

    @DoNotMock
    public static final class a<R, C, V> {
        private final List<c1.a<R, C, V>> a;

        @CheckForNull
        private Comparator<? super R> b;

        @CheckForNull
        private Comparator<? super C> c;

        public a() {
            this.a = Lists.i();
        }

        public ImmutableTable<R, C, V> a() {
            return b();
        }

        public ImmutableTable<R, C, V> b() {
            int r0 = this.a.size();
            if (r0 == 0) goto L11;
            if (r0 == 1) goto L9;
            return RegularImmutableTable.forCells(this.a, this.b, this.c);
        L9:
            return new SingletonImmutableTable((c1.a) g0.h(this.a));
        L11:
            return ImmutableTable.of();
        }

        @CanIgnoreReturnValue
        public a<R, C, V> c(c1.a<? extends R, ? extends C, ? extends V> r3) {
            if ((r3 instanceof Tables.ImmutableCell) == false) goto L5;
            com.google.common.base.o.q(r3.getRowKey(), "row");
            com.google.common.base.o.q(r3.getColumnKey(), "column");
            com.google.common.base.o.q(r3.getValue(), "value");
            this.a.add(r3);
        L6:
            return this;
        L5:
            d(r3.getRowKey(), r3.getColumnKey(), r3.getValue());
            goto L6
        }

        @CanIgnoreReturnValue
        public a<R, C, V> d(R r2, C r3, V r4) {
            this.a.add(ImmutableTable.cellOf(r2, r3, r4));
            return this;
        }
    }

    ImmutableTable() {
    }

    public static <R, C, V> a<R, C, V> builder() {
        return new a();
    }

    static <R, C, V> c1.a<R, C, V> cellOf(R r1, C r2, V r3) {
        return Tables.c(com.google.common.base.o.q(r1, "rowKey"), com.google.common.base.o.q(r2, "columnKey"), com.google.common.base.o.q(r3, "value"));
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(c1<? extends R, ? extends C, ? extends V> r1) {
        if ((r1 instanceof ImmutableTable) == false) goto L7;
        return (ImmutableTable) r1;
    L7:
        return copyOf(r1.cellSet());
    }

    static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends c1.a<? extends R, ? extends C, ? extends V>> r2) {
        a r0 = builder();
        Iterator<? extends c1.a<? extends R, ? extends C, ? extends V>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        r0.c(r3.next());
        goto L4
    L7:
        return r0.a();
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    public static <R, C, V> ImmutableTable<R, C, V> of(R r1, C r2, V r3) {
        return new SingletonImmutableTable(r1, r2, r3);
    }

    @Override // com.google.common.collect.i
    final h1<c1.a<R, C, V>> cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.i
    /* bridge */ /* synthetic */ Iterator cellIterator() {
        return cellIterator();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableSet<c1.a<R, C, V>> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set cellSet() {
        return cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c1
    public ImmutableMap<R, V> column(C r2) {
        com.google.common.base.o.q(r2, "columnKey");
        return (ImmutableMap) com.google.common.base.j.a((ImmutableMap) columnMap().get(r2), ImmutableMap.of());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map column(Object r1) {
        return column(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return columnKeySet();
    }

    @Override // com.google.common.collect.c1
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map columnMap() {
        return columnMap();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean contains(@CheckForNull Object r1, @CheckForNull Object r2) {
        if (get(r1, r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean containsColumn(@CheckForNull Object r1) {
        return super.containsColumn(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean containsRow(@CheckForNull Object r1) {
        return super.containsRow(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsValue(@CheckForNull Object r2) {
        return values().contains(r2);
    }

    @Override // com.google.common.collect.i
    abstract ImmutableSet<c1.a<R, C, V>> createCellSet();

    @Override // com.google.common.collect.i
    /* bridge */ /* synthetic */ Set createCellSet() {
        return createCellSet();
    }

    abstract SerializedForm createSerializedForm();

    @Override // com.google.common.collect.i
    abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.i
    /* bridge */ /* synthetic */ Collection createValues() {
        return createValues();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1, @CheckForNull Object r2) {
        return super.get(r1, r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V put(R r1, C r2, V r3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @DoNotCall
    @Deprecated
    public final void putAll(c1<? extends R, ? extends C, ? extends V> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c1
    public ImmutableMap<C, V> row(R r2) {
        com.google.common.base.o.q(r2, "rowKey");
        return (ImmutableMap) com.google.common.base.j.a((ImmutableMap) rowMap().get(r2), ImmutableMap.of());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map row(Object r1) {
        return row(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return rowKeySet();
    }

    @Override // com.google.common.collect.c1
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map rowMap() {
        return rowMap();
    }

    @Override // com.google.common.collect.c1
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.i
    final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    final Object writeReplace() {
        return createSerializedForm();
    }
}
