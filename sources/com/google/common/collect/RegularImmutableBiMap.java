package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    static final RegularImmutableBiMap<Object, Object> EMPTY = null;

    @VisibleForTesting
    final transient Object[] alternatingKeysAndValues;
    private final transient RegularImmutableBiMap<V, K> inverse;

    @CheckForNull
    private final transient Object keyHashTable;
    private final transient int keyOffset;
    private final transient int size;

    static {
        EMPTY = new RegularImmutableBiMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RegularImmutableBiMap() {
        this.alternatingKeysAndValues = new Object[0];
        this.inverse = this;
    }

    private RegularImmutableBiMap(@CheckForNull Object r1, Object[] r2, int r3, RegularImmutableBiMap<V, K> r4) {
        this.keyHashTable = r1;
        this.alternatingKeysAndValues = r2;
        this.keyOffset = 1;
        this.size = r3;
        this.inverse = r4;
    }

    RegularImmutableBiMap(Object[] r3, int r4) {
        this.alternatingKeysAndValues = r3;
        this.size = r4;
        if (r4 < 2) goto L5;
        int r1 = ImmutableSet.chooseTableSize(r4);
    L6:
        this.keyHashTable = RegularImmutableMap.createHashTableOrThrow(r3, r4, r1, 0);
        this.inverse = new RegularImmutableBiMap(RegularImmutableMap.createHashTableOrThrow(r3, r4, r1, 1), r3, r4, this);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, this.keyOffset, this.size);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<K> createKeySet() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, this.keyOffset, this.size));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r5) {
        V r6 = (V) RegularImmutableMap.get(this.keyHashTable, this.alternatingKeysAndValues, this.size, this.keyOffset, r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        return r6;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.k
    public ImmutableBiMap<V, K> inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.k
    public /* bridge */ /* synthetic */ k inverse() {
        return inverse();
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }
}
