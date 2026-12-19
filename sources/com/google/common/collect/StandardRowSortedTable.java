package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements u0<R, C, V> {
    private static final long serialVersionUID = 0;

    static /* synthetic */ class a {
    }

    private class b extends StandardTable<R, C, V>.h implements SortedMap<R, Map<C, V>> {
        final /* synthetic */ StandardRowSortedTable f;

        private b(StandardRowSortedTable r1) {
            this.f = r1;
            super(r1);
        }

        /* synthetic */ b(StandardRowSortedTable r1, a r2) {
            this(r1);
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public Comparator<? super R> comparator() {
            return StandardRowSortedTable.access$100(this.f).comparator();
        }

        @Override // com.google.common.collect.Maps.u
        /* bridge */ /* synthetic */ Set d() {
            return i();
        }

        @Override // java.util.SortedMap
        public R firstKey() {
            return (R) StandardRowSortedTable.access$100(this.f).firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> headMap(R r3) {
            com.google.common.base.o.p(r3);
            return new StandardRowSortedTable(StandardRowSortedTable.access$100(this.f).headMap(r3), this.f.factory).rowMap();
        }

        SortedSet<R> i() {
            return new Maps.o(this);
        }

        public SortedSet<R> j() {
            return (SortedSet) super.keySet();
        }

        @Override // com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return j();
        }

        @Override // java.util.SortedMap
        public R lastKey() {
            return (R) StandardRowSortedTable.access$100(this.f).lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> subMap(R r3, R r4) {
            com.google.common.base.o.p(r3);
            com.google.common.base.o.p(r4);
            return new StandardRowSortedTable(StandardRowSortedTable.access$100(this.f).subMap(r3, r4), this.f.factory).rowMap();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> tailMap(R r3) {
            com.google.common.base.o.p(r3);
            return new StandardRowSortedTable(StandardRowSortedTable.access$100(this.f).tailMap(r3), this.f.factory).rowMap();
        }
    }

    StandardRowSortedTable(SortedMap<R, Map<C, V>> r1, com.google.common.base.s<? extends Map<C, V>> r2) {
        super(r1, r2);
    }

    static /* synthetic */ SortedMap access$100(StandardRowSortedTable r0) {
        return r0.sortedBackingMap();
    }

    private SortedMap<R, Map<C, V>> sortedBackingMap() {
        return (SortedMap) this.backingMap;
    }

    @Override // com.google.common.collect.StandardTable
    /* bridge */ /* synthetic */ Map createRowMap() {
        return createRowMap();
    }

    @Override // com.google.common.collect.StandardTable
    SortedMap<R, Map<C, V>> createRowMap() {
        return new b(this, null);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return rowKeySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.i, com.google.common.collect.c1
    public SortedSet<R> rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map rowMap() {
        return rowMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.c1
    public SortedMap<R, Map<C, V>> rowMap() {
        return (SortedMap) super.rowMap();
    }
}
