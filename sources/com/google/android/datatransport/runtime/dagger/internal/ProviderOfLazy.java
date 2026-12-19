package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class ProviderOfLazy<T> implements a<Lazy<T>> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final a<T> provider;

    static {
    }

    private ProviderOfLazy(a<T> r1) {
        this.provider = r1;
    }

    public static <T> a<Lazy<T>> create(a<T> r1) {
        return new ProviderOfLazy((a) Preconditions.checkNotNull(r1));
    }

    @Override // javax.inject.a
    public Lazy<T> get() {
        return DoubleCheck.lazy(this.provider);
    }

    @Override // javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
