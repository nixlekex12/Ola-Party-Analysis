package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface f<K, V> extends c<K, V>, com.google.common.base.g<K, V> {
    @Override // com.google.common.base.g
    @Deprecated
    V apply(K r1);

    V get(K r1) throws ExecutionException;

    ImmutableMap<K, V> getAll(Iterable<? extends K> r1) throws ExecutionException;

    V getUnchecked(K r1);

    void refresh(K r1);
}
