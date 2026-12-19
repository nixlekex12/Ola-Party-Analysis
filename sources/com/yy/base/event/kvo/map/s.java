package com.yy.base.event.kvo.map;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public class s<K, V> implements Map<K, V> {
    private final HashMap<K, V> a;
    public final com.yy.base.event.kvo.e b;
    public final String c;

    public s(com.yy.base.event.kvo.e r1, String r2) {
        this.b = r1;
        this.c = r2;
        this.a = new HashMap();
    }

    void a() {
        com.yy.base.event.kvo.b r0 = com.yy.base.event.kvo.b.l(this.b, this.c);
        r0.s(this);
        r0.r(this);
        this.b.notifyEvent(r0);
    }

    @Override // java.util.Map
    public void clear() {
        this.a.clear();
        a();
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V compute(K r2, @NonNull BiFunction<? super K, ? super V, ? extends V> r3) {
        V r4 = (V) p.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V computeIfAbsent(K r2, @NonNull Function<? super K, ? extends V> r3) {
        V r4 = (V) l.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V computeIfPresent(K r2, @NonNull BiFunction<? super K, ? super V, ? extends V> r3) {
        V r4 = (V) h.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    public boolean containsKey(@Nullable Object r2) {
        return this.a.containsKey(r2);
    }

    @Override // java.util.Map
    public boolean containsValue(@Nullable Object r2) {
        return this.a.containsValue(r2);
    }

    @Override // java.util.Map
    @NonNull
    public Set<Map.Entry<K, V>> entrySet() {
        return new e(this.a.entrySet(), this);
    }

    @Override // java.util.Map
    @RequiresApi
    public void forEach(@NonNull BiConsumer<? super K, ? super V> r2) {
        n.a(this.a, r2);
    }

    @Override // java.util.Map
    @Nullable
    public V get(@Nullable Object r2) {
        return this.a.get(r2);
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V getOrDefault(@Nullable Object r2, @Nullable V r3) {
        return (V) i.a(this.a, r2, r3);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    @NonNull
    public Set<K> keySet() {
        return new g(this.a.keySet(), this);
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V merge(K r2, @NonNull V r3, @NonNull BiFunction<? super V, ? super V, ? extends V> r4) {
        V r5 = (V) j.a(this.a, r2, r3, r4);
        a();
        return r5;
    }

    @Override // java.util.Map
    @Nullable
    public V put(K r2, V r3) {
        V r4 = this.a.put(r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    public void putAll(@NonNull Map<? extends K, ? extends V> r2) {
        this.a.putAll(r2);
        a();
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V putIfAbsent(K r2, V r3) {
        V r4 = (V) q.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    @Nullable
    public V remove(@Nullable Object r2) {
        V r3 = this.a.remove(r2);
        a();
        return r3;
    }

    @Override // java.util.Map
    @RequiresApi
    public boolean remove(@Nullable Object r2, @Nullable Object r3) {
        boolean r4 = m.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    @Nullable
    @RequiresApi
    public V replace(K r2, V r3) {
        V r4 = (V) r.a(this.a, r2, r3);
        a();
        return r4;
    }

    @Override // java.util.Map
    @RequiresApi
    public boolean replace(K r2, @Nullable V r3, V r4) {
        boolean r5 = k.a(this.a, r2, r3, r4);
        a();
        return r5;
    }

    @Override // java.util.Map
    @RequiresApi
    public void replaceAll(@NonNull BiFunction<? super K, ? super V, ? extends V> r2) {
        o.a(this.a, r2);
        a();
    }

    @Override // java.util.Map
    public int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    @NonNull
    public Collection<V> values() {
        return this.a.values();
    }
}
