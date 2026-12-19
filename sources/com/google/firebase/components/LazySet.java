package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class LazySet<T> implements Provider<Set<T>> {
    private volatile Set<T> actualSet;
    private volatile Set<Provider<T>> providers;

    LazySet(Collection<Provider<T>> r2) {
        this.providers = Collections.newSetFromMap(new ConcurrentHashMap());
        this.providers.addAll(r2);
    }

    static LazySet<?> fromCollection(Collection<Provider<?>> r1) {
        return new LazySet((Set) r1);
    }

    private synchronized void updateSet() {
        monitor-enter(this);
        Iterator<Provider<T>> r0 = this.providers.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        Provider<T> r1 = r0.next();     // Catch: Throwable -> L10
        this.actualSet.add(r1.get());     // Catch: Throwable -> L10
        goto L5
    L7:
        this.providers = null;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    synchronized void add(Provider<T> r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.actualSet != null) goto L7;
        Set r0 = this.providers;     // Catch: Throwable -> L11
    L6:
        r0.add(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L7:
        r0 = this.actualSet;     // Catch: Throwable -> L11
        r2 = (Provider<T>) r2.get();
        goto L6
    }

    @Override // com.google.firebase.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.firebase.inject.Provider
    public Set<T> get() {
        if (this.actualSet != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.actualSet != null) goto L8;
        this.actualSet = Collections.newSetFromMap(new ConcurrentHashMap());     // Catch: Throwable -> L10
        updateSet();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return Collections.unmodifiableSet(this.actualSet);
    }
}
