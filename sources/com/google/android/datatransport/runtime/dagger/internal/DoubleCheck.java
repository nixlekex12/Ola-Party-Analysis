package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class DoubleCheck<T> implements a<T>, Lazy<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = null;
    private volatile Object instance;
    private volatile a<T> provider;

    static {
        UNINITIALIZED = new Object();
    }

    private DoubleCheck(a<T> r2) {
        this.instance = UNINITIALIZED;
        this.provider = r2;
    }

    public static <P extends a<T>, T> Lazy<T> lazy(P r1) {
        if ((r1 instanceof Lazy) == false) goto L7;
        return (Lazy) r1;
    L7:
        return new DoubleCheck((a) Preconditions.checkNotNull(r1));
    }

    public static <P extends a<T>, T> a<T> provider(P r1) {
        Preconditions.checkNotNull(r1);
        if ((r1 instanceof DoubleCheck) == false) goto L6;
        return r1;
    L6:
        return new DoubleCheck(r1);
    }

    public static Object reentrantCheck(Object r3, Object r4) {
        if (r3 != UNINITIALIZED) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L13;
        if (r3 == r4) goto L13;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r3 + " & " + r4 + ". This is likely due to a circular dependency.");
    L13:
        return r4;
    L5:
        if ((r3 instanceof MemoizedSentinel) == true) goto L7;
        r0 = true;
        goto L8
    }

    @Override // javax.inject.a
    public T get() {
        T r0 = (T) this.instance;
        Object r1 = UNINITIALIZED;
        if (r0 != r1) goto L13;
        monitor-enter(this);
        r0 = (T) this.instance;
        if (r0 != r1) goto L8;
        r0 = this.provider.get();     // Catch: Throwable -> L10
        this.instance = reentrantCheck(this.instance, r0);     // Catch: Throwable -> L10
        this.provider = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L13:
        return r0;
    }
}
