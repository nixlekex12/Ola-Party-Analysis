package com.tradplus.ads.base.db.api.cache;

/* JADX INFO: loaded from: classes4.dex */
public interface StoreProvider<K> {
    <V> Store<K, V> getStore(Class<V> r1);
}
