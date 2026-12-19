package com.google.android.datatransport.runtime.dagger.internal;

import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private a<T> delegate;

    public DelegateFactory() {
    }

    public static <T> void setDelegate(a<T> r1, a<T> r2) {
        Preconditions.checkNotNull(r2);
        DelegateFactory r3 = (DelegateFactory) r1;
        if (r3.delegate != null) goto L7;
        r3.delegate = r2;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public T get() {
        a<T> r0 = this.delegate;
        if (r0 == null) goto L7;
        return r0.get();
    L7:
        throw new IllegalStateException();
    }

    a<T> getDelegate() {
        return (a) Preconditions.checkNotNull(this.delegate);
    }

    @Deprecated
    public void setDelegatedProvider(a<T> r1) {
        setDelegate(this, r1);
    }
}
