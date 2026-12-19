package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {
    private static final a<Map<Object, Object>> EMPTY = null;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.dagger.internal.MapFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
        private Builder(int r1) {
            super(r1);
        }

        /* synthetic */ Builder(int r1, AnonymousClass1 r2) {
            this(r1);
        }

        public MapFactory<K, V> build() {
            return new MapFactory(this.map, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory.Builder
        public /* bridge */ /* synthetic */ AbstractMapFactory.Builder put(Object r1, a r2) {
            return put(r1, r2);
        }

        @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory.Builder
        public Builder<K, V> put(K r1, a<V> r2) {
            super.put(r1, r2);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory.Builder
        public /* bridge */ /* synthetic */ AbstractMapFactory.Builder putAll(a r1) {
            return putAll(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory.Builder
        public Builder<K, V> putAll(a<Map<K, V>> r1) {
            super.putAll(r1);
            return this;
        }
    }

    static {
        EMPTY = InstanceFactory.create(Collections.emptyMap());
    }

    private MapFactory(Map<K, a<V>> r1) {
        super(r1);
    }

    /* synthetic */ MapFactory(Map r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static <K, V> Builder<K, V> builder(int r2) {
        return new Builder(r2, null);
    }

    public static <K, V> a<Map<K, V>> emptyMapProvider() {
        return (a<Map<K, V>>) EMPTY;
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory, com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory, com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Map<K, V> get() {
        LinkedHashMap r0 = DaggerCollections.newLinkedHashMapWithExpectedSize(contributingMap().size());
        Iterator<Map.Entry<K, a<V>>> r1 = contributingMap().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        Map.Entry<K, a<V>> r2 = r1.next();
        r0.put(r2.getKey(), r2.getValue().get());
        goto L4
    L7:
        return Collections.unmodifiableMap(r0);
    }
}
