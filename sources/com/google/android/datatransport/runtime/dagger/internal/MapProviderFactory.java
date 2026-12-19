package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import java.util.Map;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory<K, V, a<V>> implements Lazy<Map<K, a<V>>> {

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.dagger.internal.MapProviderFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, a<V>> {
        private Builder(int r1) {
            super(r1);
        }

        /* synthetic */ Builder(int r1, AnonymousClass1 r2) {
            this(r1);
        }

        public MapProviderFactory<K, V> build() {
            return new MapProviderFactory(this.map, null);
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
        public Builder<K, V> putAll(a<Map<K, a<V>>> r1) {
            super.putAll(r1);
            return this;
        }
    }

    private MapProviderFactory(Map<K, a<V>> r1) {
        super(r1);
    }

    /* synthetic */ MapProviderFactory(Map r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static <K, V> Builder<K, V> builder(int r2) {
        return new Builder(r2, null);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory, com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory, com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Map<K, a<V>> get() {
        return contributingMap();
    }
}
