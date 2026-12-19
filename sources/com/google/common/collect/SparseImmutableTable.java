package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.Immutable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
    static final ImmutableTable<Object, Object, Object> EMPTY = null;
    private final int[] cellColumnInRowIndices;
    private final int[] cellRowIndices;
    private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
    private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;

    static {
        EMPTY = new SparseImmutableTable(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());
    }

    /* JADX WARN: Multi-variable type inference failed */
    SparseImmutableTable(ImmutableList<c1.a<R, C, V>> r10, ImmutableSet<R> r11, ImmutableSet<C> r12) {
        ImmutableMap r0 = Maps.k(r11);
        LinkedHashMap r1 = Maps.s();
        h1<R> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        r1.put(r13.next(), new LinkedHashMap());
        goto L4
    L6:
        LinkedHashMap r14 = Maps.s();
        h1<C> r15 = r12.iterator();
    L8:
        if (r15.hasNext() == false) goto L10;
        r14.put(r15.next(), new LinkedHashMap());
        goto L8
    L10:
        int[] r16 = new int[r10.size()];
        int[] r2 = new int[r10.size()];
        int r3 = 0;
    L12:
        if (r3 >= r10.size()) goto L14;
        c1.a<R, C, V> r4 = r10.get(r3);
        R r5 = r4.getRowKey();
        C r6 = r4.getColumnKey();
        V r7 = r4.getValue();
        Integer r8 = (Integer) r0.get(r5);
        Objects.requireNonNull(r8);
        r16[r3] = r8.intValue();
        Map r9 = (Map) r1.get(r5);
        Objects.requireNonNull(r9);
        Map r17 = r9;
        r2[r3] = r17.size();
        checkNoDuplicate(r5, r6, r17.put(r6, r7), r7);
        Map r18 = (Map) r14.get(r6);
        Objects.requireNonNull(r18);
        r18.put(r5, r7);
        r3 = r3 + 1;
        goto L12
    L14:
        this.cellRowIndices = r16;
        this.cellColumnInRowIndices = r2;
        ImmutableMap.b r19 = new ImmutableMap.b(r1.size());
        Iterator r110 = r1.entrySet().iterator();
    L16:
        if (r110.hasNext() == false) goto L18;
        Map.Entry r20 = (Map.Entry) r110.next();
        r19.g(r20.getKey(), ImmutableMap.copyOf((Map) r20.getValue()));
        goto L16
    L18:
        this.rowMap = r19.d();
        ImmutableMap.b r111 = new ImmutableMap.b(r14.size());
        Iterator r112 = r14.entrySet().iterator();
    L20:
        if (r112.hasNext() == false) goto L22;
        Map.Entry r113 = (Map.Entry) r112.next();
        r111.g(r113.getKey(), ImmutableMap.copyOf((Map) r113.getValue()));
        goto L20
    L22:
        this.columnMap = r111.d();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public ImmutableMap<C, Map<R, V>> columnMap() {
        return ImmutableMap.copyOf(this.columnMap);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map columnMap() {
        return columnMap();
    }

    @Override // com.google.common.collect.ImmutableTable
    ImmutableTable.SerializedForm createSerializedForm() {
        ImmutableMap r0 = Maps.k(columnKeySet());
        int[] r1 = new int[cellSet().size()];
        h1<c1.a<R, C, V>> r2 = cellSet().iterator();
        int r3 = 0;
    L4:
        if (r2.hasNext() == false) goto L7;
        Integer r4 = (Integer) r0.get(r2.next().getColumnKey());
        Objects.requireNonNull(r4);
        r1[r3] = r4.intValue();
        r3 = r3 + 1;
        goto L4
    L7:
        return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, r1);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    c1.a<R, C, V> getCell(int r4) {
        int r0 = this.cellRowIndices[r4];
        Map.Entry<R, ImmutableMap<C, V>> r1 = this.rowMap.entrySet().asList().get(r0);
        ImmutableMap<C, V> r2 = r1.getValue();
        int r5 = this.cellColumnInRowIndices[r4];
        Map.Entry<C, V> r6 = r2.entrySet().asList().get(r5);
        return ImmutableTable.cellOf(r1.getKey(), r6.getKey(), r6.getValue());
    }

    @Override // com.google.common.collect.RegularImmutableTable
    V getValue(int r3) {
        int r0 = this.cellRowIndices[r3];
        ImmutableMap<C, V> r1 = this.rowMap.values().asList().get(r0);
        int r4 = this.cellColumnInRowIndices[r3];
        return r1.values().asList().get(r4);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public ImmutableMap<R, Map<C, V>> rowMap() {
        return ImmutableMap.copyOf(this.rowMap);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public /* bridge */ /* synthetic */ Map rowMap() {
        return rowMap();
    }

    @Override // com.google.common.collect.RegularImmutableTable, com.google.common.collect.ImmutableTable, com.google.common.collect.c1
    public int size() {
        return this.cellRowIndices.length;
    }
}
