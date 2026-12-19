package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    private final Map<K, a<V>> contributingMap;

    public static abstract class Builder<K, V, V2> {
        final LinkedHashMap<K, a<V>> map;

        Builder(int r1) {
            this.map = DaggerCollections.newLinkedHashMapWithExpectedSize(r1);
        }

        Builder<K, V, V2> put(K r3, a<V> r4) {
            LinkedHashMap<K, a<V>> r0 = this.map;
            Object r5 = Preconditions.checkNotNull(r3, "key");
            r0.put((K) r5, (a<V>) Preconditions.checkNotNull(r4, "provider"));
            return this;
        }

        Builder<K, V, V2> putAll(a<Map<K, V2>> r2) {
            if ((r2 instanceof DelegateFactory) == true) goto L5;
            this.map.putAll(AbstractMapFactory.access$000((AbstractMapFactory) r2));
            return this;
        L5:
            return putAll(((DelegateFactory) r2).getDelegate());
        }
    }

    AbstractMapFactory(Map<K, a<V>> r1) {
        this.contributingMap = Collections.unmodifiableMap(r1);
    }

    static /* synthetic */ Map access$000(AbstractMapFactory r0) {
        return r0.contributingMap;
    }

    final Map<K, a<V>> contributingMap() {
        return this.contributingMap;
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public abstract /* synthetic */ Object get();
}
