package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Tables {
    private static final com.google.common.base.g<? extends Map<?, ?>, ? extends Map<?, ?>> a = null;

    static final class ImmutableCell<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        private final C columnKey;

        @ParametricNullness
        private final R rowKey;

        @ParametricNullness
        private final V value;

        ImmutableCell(@ParametricNullness R r1, @ParametricNullness C r2, @ParametricNullness V r3) {
            this.rowKey = r1;
            this.columnKey = r2;
            this.value = r3;
        }

        @Override // com.google.common.collect.c1.a
        @ParametricNullness
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.c1.a
        @ParametricNullness
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.c1.a
        @ParametricNullness
        public V getValue() {
            return this.value;
        }
    }

    static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements u0<R, C, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableRowSortedMap(u0<R, ? extends C, ? extends V> r1) {
            super(r1);
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ c1 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.z
        protected u0<R, C, V> delegate() {
            return (u0) super.delegate();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.c1
        public /* bridge */ /* synthetic */ Set rowKeySet() {
            return rowKeySet();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.c1
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(delegate().rowKeySet());
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.c1
        public /* bridge */ /* synthetic */ Map rowMap() {
            return rowMap();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.e0, com.google.common.collect.c1
        public SortedMap<R, Map<C, V>> rowMap() {
            com.google.common.base.g r0 = Tables.a();
            return Collections.unmodifiableSortedMap(Maps.E(delegate().rowMap(), r0));
        }
    }

    private static class UnmodifiableTable<R, C, V> extends e0<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final c1<? extends R, ? extends C, ? extends V> delegate;

        UnmodifiableTable(c1<? extends R, ? extends C, ? extends V> r1) {
            this.delegate = (c1) com.google.common.base.o.p(r1);
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Set<c1.a<R, C, V>> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Map<R, V> column(@ParametricNullness C r1) {
            return Collections.unmodifiableMap(super.column(r1));
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Map<C, Map<R, V>> columnMap() {
            com.google.common.base.g r0 = Tables.a();
            return Collections.unmodifiableMap(Maps.D(super.columnMap(), r0));
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.z
        protected c1<R, C, V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        @CheckForNull
        public V put(@ParametricNullness R r1, @ParametricNullness C r2, @ParametricNullness V r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public void putAll(c1<? extends R, ? extends C, ? extends V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        @CheckForNull
        public V remove(@CheckForNull Object r1, @CheckForNull Object r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Map<C, V> row(@ParametricNullness R r1) {
            return Collections.unmodifiableMap(super.row(r1));
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Map<R, Map<C, V>> rowMap() {
            com.google.common.base.g r0 = Tables.a();
            return Collections.unmodifiableMap(Maps.D(super.rowMap(), r0));
        }

        @Override // com.google.common.collect.e0, com.google.common.collect.c1
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }
    }

    class a implements com.google.common.base.g<Map<Object, Object>, Map<Object, Object>> {
        a() {
        }

        public Map<Object, Object> a(Map<Object, Object> r1) {
            return Collections.unmodifiableMap(r1);
        }

        @Override // com.google.common.base.g
        public /* bridge */ /* synthetic */ Map<Object, Object> apply(Map<Object, Object> r1) {
            return a(r1);
        }
    }

    static abstract class b<R, C, V> implements c1.a<R, C, V> {
        b() {
        }

        public boolean equals(@CheckForNull Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof c1.a) == false) goto L16;
            c1.a r6 = (c1.a) r5;
            if (com.google.common.base.l.a(getRowKey(), r6.getRowKey()) == true) goto L10;
        L14:
            return false;
        L10:
            if (com.google.common.base.l.a(getColumnKey(), r6.getColumnKey()) == false) goto L14;
            if (com.google.common.base.l.a(getValue(), r6.getValue()) == false) goto L14;
            return true;
        L16:
            return false;
        }

        public int hashCode() {
            return com.google.common.base.l.b(new Object[]{getRowKey(), getColumnKey(), getValue()});
        }

        public String toString() {
            String r0 = String.valueOf(getRowKey());
            String r1 = String.valueOf(getColumnKey());
            String r2 = String.valueOf(getValue());
            StringBuilder r4 = new StringBuilder(((r0.length() + 4) + r1.length()) + r2.length());
            r4.append("(");
            r4.append(r0);
            r4.append(",");
            r4.append(r1);
            r4.append(")=");
            r4.append(r2);
            return r4.toString();
        }
    }

    static {
        a = new a();
    }

    static /* synthetic */ com.google.common.base.g a() {
        return d();
    }

    static boolean b(c1<?, ?, ?> r1, @CheckForNull Object r2) {
        if (r2 != r1) goto L6;
        return true;
    L6:
        if ((r2 instanceof c1) == true) goto L8;
        return false;
    L8:
        return r1.cellSet().equals(((c1) r2).cellSet());
    }

    public static <R, C, V> c1.a<R, C, V> c(@ParametricNullness R r1, @ParametricNullness C r2, @ParametricNullness V r3) {
        return new ImmutableCell(r1, r2, r3);
    }

    private static <K, V> com.google.common.base.g<Map<K, V>, Map<K, V>> d() {
        return (com.google.common.base.g<Map<K, V>, Map<K, V>>) a;
    }
}
