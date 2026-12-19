package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class EventStoreModule_PackageNameFactory implements Factory<String> {
    private final javax.inject.a<Context> contextProvider;

    public EventStoreModule_PackageNameFactory(javax.inject.a<Context> r1) {
        this.contextProvider = r1;
    }

    public static EventStoreModule_PackageNameFactory create(javax.inject.a<Context> r1) {
        return new EventStoreModule_PackageNameFactory(r1);
    }

    public static String packageName(Context r1) {
        return (String) Preconditions.checkNotNull(EventStoreModule.packageName(r1), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public String get() {
        return packageName(this.contextProvider.get());
    }
}
