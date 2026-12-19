package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    private final class CellSet extends IndexedImmutableSet<c1.a<R, C, V>> {
        final /* synthetic */ RegularImmutableTable this$0;

        private CellSet(RegularImmutableTable r1) {
            this.this$0 = r1;
        }

        /* synthetic */ CellSet(RegularImmutableTable r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r5) {
            if ((r5 instanceof c1.a) == false) goto L10;
            c1.a r6 = (c1.a) r5;
            Object r0 = this.this$0.get(r6.getRowKey(), r6.getColumnKey());
            if (r0 != null) goto L7;
            return false;
        L7:
            if (r0.equals(r6.getValue()) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        c1.a<R, C, V> get(int r2) {
            return this.this$0.getCell(r2);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }
    }

    private final class Values extends ImmutableList<V> {
        final /* synthetic */ RegularImmutableTable this$0;

        private Values(RegularImmutableTable r1) {
            this.this$0 = r1;
        }

        /* synthetic */ Values(RegularImmutableTable r1, a r2) {
            this(r1);
        }

        @Override // java.util.List
        public V get(int r2) {
            return (V) this.this$0.getValue(r2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.size();
        }
    }

    static /* synthetic */ class a {
    }

    RegularImmutableTable() {
    }

    public static /* synthetic */ int a(Comparator r0, Comparator r1, c1.a r2, c1.a r3) {
        return lambda$forCells$0(r0, r1, r2, r3);
    }

    static <R, C, V> RegularImmutableTable<R, C, V> forCells(Iterable<c1.a<R, C, V>> r1) {
        return forCellsInternal(r1, null, null);
    }

    static <R, C, V> RegularImmutableTable<R, C, V> forCells(List<c1.a<R, C, V>> r1, @CheckForNull final Comparator<? super R> r2, @CheckForNull final Comparator<? super C> r3) {
        com.google.common.base.o.p(r1);
        if (r2 != null) goto L5;
        if (r3 != null) goto L5;
    L7:
        return forCellsInternal(r1, r2, r3);
    L5:
        Collections.sort(r1, new t0(r2, r3));
        goto L7
    }

    private static <R, C, V> RegularImmutableTable<R, C, V> forCellsInternal(Iterable<c1.a<R, C, V>> r5, @CheckForNull Comparator<? super R> r6, @CheckForNull Comparator<? super C> r7) {
        LinkedHashSet r0 = new LinkedHashSet();
        LinkedHashSet r1 = new LinkedHashSet();
        ImmutableList r2 = ImmutableList.copyOf(r5);
        Iterator<c1.a<R, C, V>> r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        c1.a<R, C, V> r3 = r8.next();
        r0.add(r3.getRowKey());
        r1.add(r3.getColumnKey());
        goto L4
    L6:
        if (r6 != null) goto L8;
        ImmutableSet r9 = ImmutableSet.copyOf(r0);
    L9:
        if (r7 != null) goto L11;
        ImmutableSet r10 = ImmutableSet.copyOf(r1);
    L13:
        return forOrderedComponents(r2, r9, r10);
    L11:
        r10 = ImmutableSet.copyOf(ImmutableList.sortedCopyOf(r7, r1));
        goto L13
    L8:
        r9 = ImmutableSet.copyOf(ImmutableList.sortedCopyOf(r6, r0));
        goto L9
    }

    static <R, C, V> RegularImmutableTable<R, C, V> forOrderedComponents(ImmutableList<c1.a<R, C, V>> r6, ImmutableSet<R> r7, ImmutableSet<C> r8) {
        if (r6.size() <= ((((long) r7.size()) * ((long) r8.size())) / 2)) goto L6;
        return new DenseImmutableTable(r6, r7, r8);
    L6:
        return new SparseImmutableTable(r6, r7, r8);
    }

    private static /* synthetic */ int lambda$forCells$0(Comparator r3, Comparator r4, c1.a r5, c1.a r6) {
        if (r3 != null) goto L5;
        int r7 = 0;
    L6:
        if (r7 == 0) goto L8;
        return r7;
    L8:
        if (r4 != null) goto L11;
        return 0;
    L11:
        return r4.compare(r5.getColumnKey(), r6.getColumnKey());
    L5:
        r7 = r3.compare(r5.getRowKey(), r6.getRowKey());
        goto L6
    }

    final void checkNoDuplicate(R r8, C r9, @CheckForNull V r10, V r11) {
        if (r10 != null) goto L4;
        boolean r1 = true;
    L5:
        com.google.common.base.o.m(r1, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", r8, r9, r11, r10);
        return;
    L4:
        r1 = false;
        goto L5
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.i
    final ImmutableSet<c1.a<R, C, V>> createCellSet() {
        if (isEmpty() == false) goto L6;
        return ImmutableSet.of();
    L6:
        return new CellSet(this, null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.i
    /* bridge */ /* synthetic */ Set createCellSet() {
        return createCellSet();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.i
    final ImmutableCollection<V> createValues() {
        if (isEmpty() == false) goto L6;
        return ImmutableList.of();
    L6:
        return new Values(this, null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.i
    /* bridge */ /* synthetic */ Collection createValues() {
        return createValues();
    }

    abstract c1.a<R, C, V> getCell(int r1);

    abstract V getValue(int r1);

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public abstract /* synthetic */ int size();
}
