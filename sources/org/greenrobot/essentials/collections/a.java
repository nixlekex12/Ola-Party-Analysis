package org.greenrobot.essentials.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class a<K, V, C extends Collection<V>> implements Map<K, C> {
    protected Map<K, C> a;

    protected a(Map<K, C> r1) {
        this.a = r1;
    }

    protected abstract C a();

    @Override // java.util.Map
    public synchronized void clear() {
        monitor-enter(this);
        this.a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized boolean containsKey(Object r2) {
        monitor-enter(this);
        boolean r3 = this.a.containsKey(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized boolean containsValue(Object r2) {
        monitor-enter(this);
        boolean r3 = this.a.containsValue(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized C d(Object r2) {
        monitor-enter(this);
        C r3 = this.a.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized Set<Map.Entry<K, C>> entrySet() {
        monitor-enter(this);
        Set<Map.Entry<K, C>> r0 = this.a.entrySet();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized boolean equals(Object r2) {
        monitor-enter(this);
        boolean r3 = this.a.equals(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized C f(K r2, C r3) {
        monitor-enter(this);
        C r4 = this.a.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized int g(K r3, V r4) {
        monitor-enter(this);
        C r0 = this.a.get(r3);     // Catch: Throwable -> L9
        if (r0 != null) goto L6;
        r0 = a();     // Catch: Throwable -> L9
        this.a.put(r3, (C) r0);     // Catch: Throwable -> L9
    L6:
        r0.add(r4);     // Catch: Throwable -> L9
        int r5 = r0.size();     // Catch: Throwable -> L9
        monitor-exit(this);
        return r5;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object r1) {
        return d(r1);
    }

    public synchronized C h(Object r2) {
        monitor-enter(this);
        C r3 = this.a.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized int hashCode() {
        monitor-enter(this);
        int r0 = this.a.hashCode();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized boolean isEmpty() {
        monitor-enter(this);
        boolean r0 = this.a.isEmpty();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized Set<K> keySet() {
        monitor-enter(this);
        Set<K> r0 = this.a.keySet();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
        return f(r1, (Collection) r2);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends C> r2) {
        this.a.putAll(r2);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object r1) {
        return h(r1);
    }

    @Override // java.util.Map
    public synchronized int size() {
        monitor-enter(this);
        int r0 = this.a.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public synchronized Collection<C> values() {
        monitor-enter(this);
        Collection<C> r0 = this.a.values();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
