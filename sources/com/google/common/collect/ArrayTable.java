package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ArrayTable<R, C, V> extends i<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;

    @CheckForNull
    private transient ArrayTable<R, C, V>.f columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;

    @CheckForNull
    private transient ArrayTable<R, C, V>.h rowMap;

    class a extends com.google.common.collect.a<c1.a<R, C, V>> {
        final /* synthetic */ ArrayTable c;

        a(ArrayTable r1, int r2) {
            this.c = r1;
            super(r2);
        }

        @Override // com.google.common.collect.a
        protected /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        protected c1.a<R, C, V> b(int r2) {
            return ArrayTable.access$000(this.c, r2);
        }
    }

    class b extends Tables.b<R, C, V> {
        final int a;
        final int b;
        final /* synthetic */ int c;
        final /* synthetic */ ArrayTable d;

        b(ArrayTable r2, int r3) {
            this.d = r2;
            this.c = r3;
            this.a = r3 / ArrayTable.access$100(r2).size();
            this.b = r3 % ArrayTable.access$100(r2).size();
        }

        @Override // com.google.common.collect.c1.a
        public C getColumnKey() {
            return (C) ArrayTable.access$100(this.d).get(this.b);
        }

        @Override // com.google.common.collect.c1.a
        public R getRowKey() {
            return (R) ArrayTable.access$200(this.d).get(this.a);
        }

        @Override // com.google.common.collect.c1.a
        @CheckForNull
        public V getValue() {
            return (V) this.d.at(this.a, this.b);
        }
    }

    class c extends com.google.common.collect.a<V> {
        final /* synthetic */ ArrayTable c;

        c(ArrayTable r1, int r2) {
            this.c = r1;
            super(r2);
        }

        @Override // com.google.common.collect.a
        @CheckForNull
        protected V a(int r2) {
            return (V) ArrayTable.access$800(this.c, r2);
        }
    }

    private static abstract class d<K, V> extends Maps.l<K, V> {
        private final ImmutableMap<K, Integer> a;

        class a extends com.google.common.collect.b<K, V> {
            final /* synthetic */ int a;
            final /* synthetic */ d b;

            a(d r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public K getKey() {
                return (K) this.b.f(this.a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            @ParametricNullness
            public V getValue() {
                return (V) this.b.h(this.a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            @ParametricNullness
            public V setValue(@ParametricNullness V r3) {
                return (V) this.b.i(this.a, r3);
            }
        }

        class b extends com.google.common.collect.a<Map.Entry<K, V>> {
            final /* synthetic */ d c;

            b(d r1, int r2) {
                this.c = r1;
                super(r2);
            }

            @Override // com.google.common.collect.a
            protected /* bridge */ /* synthetic */ Object a(int r1) {
                return b(r1);
            }

            protected Map.Entry<K, V> b(int r2) {
                return this.c.d(r2);
            }
        }

        private d(ImmutableMap<K, Integer> r1) {
            this.a = r1;
        }

        /* synthetic */ d(ImmutableMap r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<K, V>> a() {
            return new b(this, size());
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r2) {
            return this.a.containsKey(r2);
        }

        Map.Entry<K, V> d(int r2) {
            com.google.common.base.o.n(r2, size());
            return new a(this, r2);
        }

        K f(int r2) {
            return this.a.keySet().asList().get(r2);
        }

        abstract String g();

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V get(@CheckForNull Object r2) {
            Integer r3 = this.a.get(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return h(r3.intValue());
        }

        @ParametricNullness
        abstract V h(int r1);

        @ParametricNullness
        abstract V i(int r1, @ParametricNullness V r2);

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V put(K r5, @ParametricNullness V r6) {
            Integer r0 = this.a.get(r5);
            if (r0 != null) goto L5;
            String r1 = g();
            String r7 = String.valueOf(r5);
            String r2 = String.valueOf(this.a.keySet());
            StringBuilder r3 = new StringBuilder(((String.valueOf(r1).length() + 9) + r7.length()) + r2.length());
            r3.append(r1);
            r3.append(" ");
            r3.append(r7);
            r3.append(" not in ");
            r3.append(r2);
            throw new IllegalArgumentException(r3.toString());
        L5:
            return i(r0.intValue(), r6);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public V remove(@CheckForNull Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }
    }

    private class e extends d<R, V> {
        final int b;
        final /* synthetic */ ArrayTable c;

        e(ArrayTable r2, int r3) {
            this.c = r2;
            super(ArrayTable.access$300(r2), null);
            this.b = r3;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String g() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.d
        @CheckForNull
        V h(int r3) {
            return (V) this.c.at(r3, this.b);
        }

        @Override // com.google.common.collect.ArrayTable.d
        @CheckForNull
        V i(int r3, @CheckForNull V r4) {
            return (V) this.c.set(r3, this.b, r4);
        }
    }

    private class f extends d<C, Map<R, V>> {
        final /* synthetic */ ArrayTable b;

        private f(ArrayTable r2) {
            this.b = r2;
            super(ArrayTable.access$600(r2), null);
        }

        /* synthetic */ f(ArrayTable r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ArrayTable.d
        String g() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.d
        /* bridge */ /* synthetic */ Object h(int r1) {
            return j(r1);
        }

        @Override // com.google.common.collect.ArrayTable.d
        /* bridge */ /* synthetic */ Object i(int r1, Object r2) {
            return l(r1, (Map) r2);
        }

        Map<R, V> j(int r3) {
            return new e(this.b, r3);
        }

        @CheckForNull
        public Map<R, V> k(C r1, Map<R, V> r2) {
            throw new UnsupportedOperationException();
        }

        Map<R, V> l(int r1, Map<R, V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
            return k(r1, (Map) r2);
        }
    }

    private class g extends d<C, V> {
        final int b;
        final /* synthetic */ ArrayTable c;

        g(ArrayTable r2, int r3) {
            this.c = r2;
            super(ArrayTable.access$600(r2), null);
            this.b = r3;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String g() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.d
        @CheckForNull
        V h(int r3) {
            return (V) this.c.at(this.b, r3);
        }

        @Override // com.google.common.collect.ArrayTable.d
        @CheckForNull
        V i(int r3, @CheckForNull V r4) {
            return (V) this.c.set(this.b, r3, r4);
        }
    }

    private class h extends d<R, Map<C, V>> {
        final /* synthetic */ ArrayTable b;

        private h(ArrayTable r2) {
            this.b = r2;
            super(ArrayTable.access$300(r2), null);
        }

        /* synthetic */ h(ArrayTable r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ArrayTable.d
        String g() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.d
        /* bridge */ /* synthetic */ Object h(int r1) {
            return j(r1);
        }

        @Override // com.google.common.collect.ArrayTable.d
        /* bridge */ /* synthetic */ Object i(int r1, Object r2) {
            return l(r1, (Map) r2);
        }

        Map<C, V> j(int r3) {
            return new g(this.b, r3);
        }

        @CheckForNull
        public Map<C, V> k(R r1, Map<C, V> r2) {
            throw new UnsupportedOperationException();
        }

        Map<C, V> l(int r1, Map<C, V> r2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
            return k(r1, (Map) r2);
        }
    }

    private ArrayTable(ArrayTable<R, C, V> r7) {
        ImmutableList<R> r0 = r7.rowList;
        this.rowList = r0;
        ImmutableList<C> r1 = r7.columnList;
        this.columnList = r1;
        this.rowKeyToIndex = r7.rowKeyToIndex;
        this.columnKeyToIndex = r7.columnKeyToIndex;
        V[][] r2 = (V[][]) ((Object[][]) Array.newInstance(Object.class, new int[]{r0.size(), r1.size()}));
        this.array = r2;
        int r3 = 0;
    L4:
        if (r3 >= this.rowList.size()) goto L6;
        V[] r4 = r7.array[r3];
        System.arraycopy(r4, 0, r2[r3], 0, r4.length);
        r3 = r3 + 1;
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayTable(c1<R, C, ? extends V> r3) {
        this(r3.rowKeySet(), r3.columnKeySet());
        putAll(r3);
    }

    private ArrayTable(Iterable<? extends R> r5, Iterable<? extends C> r6) {
        ImmutableList<R> r7 = ImmutableList.copyOf(r5);
        this.rowList = r7;
        ImmutableList<C> r8 = ImmutableList.copyOf(r6);
        this.columnList = r8;
        if (r7.isEmpty() != r8.isEmpty()) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.d(r0);
        this.rowKeyToIndex = Maps.k(r7);
        this.columnKeyToIndex = Maps.k(r8);
        this.array = (V[][]) ((Object[][]) Array.newInstance(Object.class, new int[]{r7.size(), r8.size()}));
        eraseAll();
        return;
    L5:
        r0 = false;
        goto L6
    }

    static /* synthetic */ c1.a access$000(ArrayTable r0, int r1) {
        return r0.getCell(r1);
    }

    static /* synthetic */ ImmutableList access$100(ArrayTable r0) {
        return r0.columnList;
    }

    static /* synthetic */ ImmutableList access$200(ArrayTable r0) {
        return r0.rowList;
    }

    static /* synthetic */ ImmutableMap access$300(ArrayTable r0) {
        return r0.rowKeyToIndex;
    }

    static /* synthetic */ ImmutableMap access$600(ArrayTable r0) {
        return r0.columnKeyToIndex;
    }

    static /* synthetic */ Object access$800(ArrayTable r0, int r1) {
        return r0.getValue(r1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(c1<R, C, ? extends V> r1) {
        if ((r1 instanceof ArrayTable) == false) goto L6;
        return new ArrayTable((ArrayTable) r1);
    L6:
        return new ArrayTable(r1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> r1, Iterable<? extends C> r2) {
        return new ArrayTable(r1, r2);
    }

    private c1.a<R, C, V> getCell(int r2) {
        return new b(this, r2);
    }

    @CheckForNull
    private V getValue(int r3) {
        return at(r3 / this.columnList.size(), r3 % this.columnList.size());
    }

    @CheckForNull
    public V at(int r2, int r3) {
        com.google.common.base.o.n(r2, this.rowList.size());
        com.google.common.base.o.n(r3, this.columnList.size());
        return this.array[r2][r3];
    }

    @Override // com.google.common.collect.i
    Iterator<c1.a<R, C, V>> cellIterator() {
        return new a(this, size());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Set<c1.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @DoNotCall
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c1
    public Map<R, V> column(C r2) {
        com.google.common.base.o.p(r2);
        Integer r3 = this.columnKeyToIndex.get(r2);
        if (r3 != null) goto L7;
        return Collections.emptyMap();
    L7:
        return new e(this, r3.intValue());
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return columnKeySet();
    }

    @Override // com.google.common.collect.c1
    public Map<C, Map<R, V>> columnMap() {
        ArrayTable<R, C, V>.f r0 = this.columnMap;
        if (r0 != null) goto L6;
        ArrayTable<R, C, V>.f r1 = new f(this, null);
        this.columnMap = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean contains(@CheckForNull Object r1, @CheckForNull Object r2) {
        if (containsRow(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (containsColumn(r2) == false) goto L7;
        return true;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsColumn(@CheckForNull Object r2) {
        return this.columnKeyToIndex.containsKey(r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsRow(@CheckForNull Object r2) {
        return this.rowKeyToIndex.containsKey(r2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean containsValue(@CheckForNull Object r9) {
        V[][] r0 = this.array;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L12;
        V[] r4 = r0[r3];
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L11;
        if (com.google.common.base.l.a(r9, r4[r6]) == true) goto L8;
        r6 = r6 + 1;
        goto L5
    L8:
        return true;
    L11:
        r3 = r3 + 1;
        goto L3
    L12:
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V erase(@CheckForNull Object r2, @CheckForNull Object r3) {
        Integer r4 = this.rowKeyToIndex.get(r2);
        Integer r5 = this.columnKeyToIndex.get(r3);
        if (r4 == null) goto L8;
        if (r5 == null) goto L8;
        return set(r4.intValue(), r5.intValue(), null);
    L8:
        return null;
    }

    public void eraseAll() {
        V[][] r0 = this.array;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        Arrays.fill(r0[r2], null);
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    public V get(@CheckForNull Object r2, @CheckForNull Object r3) {
        Integer r4 = this.rowKeyToIndex.get(r2);
        Integer r5 = this.columnKeyToIndex.get(r3);
        if (r4 == null) goto L7;
        if (r5 == null) goto L7;
        return at(r4.intValue(), r5.intValue());
    L7:
        return null;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public boolean isEmpty() {
        if (this.rowList.isEmpty() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.columnList.isEmpty() == true) goto L8;
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(R r7, C r8, @CheckForNull V r9) {
        com.google.common.base.o.p(r7);
        com.google.common.base.o.p(r8);
        Integer r0 = this.rowKeyToIndex.get(r7);
        boolean r1 = true;
        if (r0 == null) goto L5;
        boolean r3 = true;
    L6:
        com.google.common.base.o.l(r3, "Row %s not in %s", r7, this.rowList);
        Integer r10 = this.columnKeyToIndex.get(r8);
        if (r10 != null) goto L10;
        r1 = false;
    L10:
        com.google.common.base.o.l(r1, "Column %s not in %s", r8, this.columnList);
        return set(r0.intValue(), r10.intValue(), r9);
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public void putAll(c1<? extends R, ? extends C, ? extends V> r1) {
        super.putAll(r1);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public V remove(@CheckForNull Object r1, @CheckForNull Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c1
    public Map<C, V> row(R r2) {
        com.google.common.base.o.p(r2);
        Integer r3 = this.rowKeyToIndex.get(r2);
        if (r3 != null) goto L7;
        return Collections.emptyMap();
    L7:
        return new g(this, r3.intValue());
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return rowKeySet();
    }

    @Override // com.google.common.collect.c1
    public Map<R, Map<C, V>> rowMap() {
        ArrayTable<R, C, V>.h r0 = this.rowMap;
        if (r0 != null) goto L6;
        ArrayTable<R, C, V>.h r1 = new h(this, null);
        this.rowMap = r1;
        return r1;
    L6:
        return r0;
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V set(int r2, int r3, @CheckForNull V r4) {
        com.google.common.base.o.n(r2, this.rowList.size());
        com.google.common.base.o.n(r3, this.columnList.size());
        V[] r5 = this.array[r2];
        V r0 = r5[r3];
        r5[r3] = r4;
        return r0;
    }

    @Override // com.google.common.collect.c1
    public int size() {
        return this.rowList.size() * this.columnList.size();
    }

    @GwtIncompatible
    public V[][] toArray(Class<V> r6) {
        V[][] r7 = (V[][]) ((Object[][]) Array.newInstance(r6, new int[]{this.rowList.size(), this.columnList.size()}));
        int r0 = 0;
    L4:
        if (r0 >= this.rowList.size()) goto L6;
        V[] r1 = this.array[r0];
        System.arraycopy(r1, 0, r7[r0], 0, r1.length);
        r0 = r0 + 1;
        goto L4
    L6:
        return r7;
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.c1
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.i
    Iterator<V> valuesIterator() {
        return new c(this, size());
    }
}
