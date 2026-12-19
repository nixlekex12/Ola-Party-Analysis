package com.tradplus.ads.base.db.api.cache;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface Store<K, T> {
    void clear();

    int count();

    void delete(K... r1);

    T get(K r1);

    List<T> getList(int r1);

    void save(T... r1);
}
