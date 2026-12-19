package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {
    private static final Provider<Object> EMPTY_PROVIDER = null;
    private static final Deferred.DeferredHandler<Object> NOOP_HANDLER = null;
    private volatile Provider<T> delegate;

    @GuardedBy
    private Deferred.DeferredHandler<T> handler;

    static {
        NOOP_HANDLER = new p();
        EMPTY_PROVIDER = new q();
    }

    private OptionalProvider(Deferred.DeferredHandler<T> r1, Provider<T> r2) {
        this.handler = r1;
        this.delegate = r2;
    }

    public static /* synthetic */ Object a() {
        return lambda$static$1();
    }

    public static /* synthetic */ void b(Provider r0) {
        lambda$static$0(r0);
    }

    public static /* synthetic */ void c(Deferred.DeferredHandler r0, Deferred.DeferredHandler r1, Provider r2) {
        lambda$whenAvailable$2(r0, r1, r2);
    }

    static <T> OptionalProvider<T> empty() {
        return new OptionalProvider(NOOP_HANDLER, EMPTY_PROVIDER);
    }

    private static /* synthetic */ void lambda$static$0(Provider r0) {
    }

    private static /* synthetic */ Object lambda$static$1() {
        return null;
    }

    private static /* synthetic */ void lambda$whenAvailable$2(Deferred.DeferredHandler r0, Deferred.DeferredHandler r1, Provider r2) {
        r0.handle(r2);
        r1.handle(r2);
    }

    static <T> OptionalProvider<T> of(Provider<T> r2) {
        return new OptionalProvider(null, r2);
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        return this.delegate.get();
    }

    void set(Provider<T> r3) {
        if (this.delegate != EMPTY_PROVIDER) goto L13;
        monitor-enter(this);
        Deferred.DeferredHandler<T> r0 = this.handler;     // Catch: Throwable -> L9
        this.handler = null;     // Catch: Throwable -> L9
        this.delegate = r3;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        r0.handle(r3);
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalStateException("provide() can be called only once.");
    }

    @Override // com.google.firebase.inject.Deferred
    public void whenAvailable(@NonNull final Deferred.DeferredHandler<T> r5) {
        Provider<T> r0 = this.delegate;
        Provider<Object> r1 = EMPTY_PROVIDER;
        if (r0 == r1) goto L6;
        r5.handle(r0);
        return;
    L6:
        Provider<T> r2 = null;
        monitor-enter(this);
        Provider<T> r3 = this.delegate;     // Catch: Throwable -> L16
        if (r3 == r1) goto L11;
        r2 = r3;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L16
        if (r2 == null) goto L21;
        r5.handle(r3);
        return;
    L21:
        return;
    L11:
        final Deferred.DeferredHandler<T> r4 = this.handler;     // Catch: Throwable -> L16
        this.handler = new r(r4, r5);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
