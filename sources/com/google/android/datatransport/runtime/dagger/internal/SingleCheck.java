package com.google.android.datatransport.runtime.dagger.internal;

import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleCheck<T> implements a<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = null;
    private volatile Object instance;
    private volatile a<T> provider;

    static {
        UNINITIALIZED = new Object();
    }

    private SingleCheck(a<T> r2) {
        this.instance = UNINITIALIZED;
        this.provider = r2;
    }

    public static <P extends a<T>, T> a<T> provider(P r1) {
        if ((r1 instanceof SingleCheck) == false) goto L5;
    L9:
        return r1;
    L5:
        if ((r1 instanceof DoubleCheck) == true) goto L9;
        return new SingleCheck((a) Preconditions.checkNotNull(r1));
    }

    @Override // javax.inject.a
    public T get() {
        T r0 = (T) this.instance;
        if (r0 != UNINITIALIZED) goto L9;
        a<T> r1 = this.provider;
        if (r1 == null) goto L10;
        T r2 = r1.get();
        this.instance = r2;
        this.provider = null;
        return r2;
    L10:
        return (T) this.instance;
    L9:
        return r0;
    }
}
