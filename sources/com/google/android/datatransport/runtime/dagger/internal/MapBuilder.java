package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MapBuilder<K, V> {
    private final Map<K, V> contributions;

    private MapBuilder(int r1) {
        this.contributions = DaggerCollections.newLinkedHashMapWithExpectedSize(r1);
    }

    public static <K, V> MapBuilder<K, V> newMapBuilder(int r1) {
        return new MapBuilder(r1);
    }

    public Map<K, V> build() {
        if (this.contributions.size() == 0) goto L7;
        return Collections.unmodifiableMap(this.contributions);
    L7:
        return Collections.emptyMap();
    }

    public MapBuilder<K, V> put(K r2, V r3) {
        this.contributions.put(r2, r3);
        return this;
    }

    public MapBuilder<K, V> putAll(Map<K, V> r2) {
        this.contributions.putAll(r2);
        return this;
    }
}
