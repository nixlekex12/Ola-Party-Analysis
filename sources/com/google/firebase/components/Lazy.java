package com.google.firebase.components;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public class Lazy<T> implements Provider<T> {
    private static final Object UNINITIALIZED = null;
    private volatile Object instance;
    private volatile Provider<T> provider;

    static {
        UNINITIALIZED = new Object();
    }

    public Lazy(Provider<T> r2) {
        this.instance = UNINITIALIZED;
        this.provider = r2;
    }

    Lazy(T r2) {
        this.instance = UNINITIALIZED;
        this.instance = r2;
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        T r0 = (T) this.instance;
        Object r1 = UNINITIALIZED;
        if (r0 != r1) goto L13;
        monitor-enter(this);
        r0 = (T) this.instance;
        if (r0 != r1) goto L8;
        r0 = this.provider.get();     // Catch: Throwable -> L10
        this.instance = r0;     // Catch: Throwable -> L10
        this.provider = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L13:
        return r0;
    }

    @VisibleForTesting
    boolean isInitialized() {
        if (this.instance == UNINITIALIZED) goto L5;
        return true;
    L5:
        return false;
    }
}
