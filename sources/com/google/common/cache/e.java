package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.z;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class e<K, V> extends z implements c<K, V> {
    protected e() {
    }

    @Override // com.google.common.cache.c
    public ConcurrentMap<K, V> asMap() {
        return delegate().asMap();
    }

    @Override // com.google.common.cache.c
    public void cleanUp() {
        delegate().cleanUp();
    }

    @Override // com.google.common.collect.z
    protected abstract c<K, V> delegate();

    @Override // com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.cache.c
    public V get(K r2, Callable<? extends V> r3) throws ExecutionException {
        return delegate().get(r2, r3);
    }

    @Override // com.google.common.cache.c
    public ImmutableMap<K, V> getAllPresent(Iterable<? extends Object> r2) {
        return delegate().getAllPresent(r2);
    }

    @Override // com.google.common.cache.c
    @CheckForNull
    public V getIfPresent(Object r2) {
        return delegate().getIfPresent(r2);
    }

    @Override // com.google.common.cache.c
    public void invalidate(Object r2) {
        delegate().invalidate(r2);
    }

    @Override // com.google.common.cache.c
    public void invalidateAll() {
        delegate().invalidateAll();
    }

    @Override // com.google.common.cache.c
    public void invalidateAll(Iterable<? extends Object> r2) {
        delegate().invalidateAll(r2);
    }

    @Override // com.google.common.cache.c
    public void put(K r2, V r3) {
        delegate().put(r2, r3);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<? extends K, ? extends V> r2) {
        delegate().putAll(r2);
    }

    @Override // com.google.common.cache.c
    public long size() {
        return delegate().size();
    }

    @Override // com.google.common.cache.c
    public d stats() {
        return delegate().stats();
    }
}
