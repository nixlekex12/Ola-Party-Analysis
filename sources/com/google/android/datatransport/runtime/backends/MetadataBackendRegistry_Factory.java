package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class MetadataBackendRegistry_Factory implements Factory<MetadataBackendRegistry> {
    private final a<Context> applicationContextProvider;
    private final a<CreationContextFactory> creationContextFactoryProvider;

    public MetadataBackendRegistry_Factory(a<Context> r1, a<CreationContextFactory> r2) {
        this.applicationContextProvider = r1;
        this.creationContextFactoryProvider = r2;
    }

    public static MetadataBackendRegistry_Factory create(a<Context> r1, a<CreationContextFactory> r2) {
        return new MetadataBackendRegistry_Factory(r1, r2);
    }

    public static MetadataBackendRegistry newInstance(Context r1, Object r2) {
        return new MetadataBackendRegistry(r1, (CreationContextFactory) r2);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public MetadataBackendRegistry get() {
        return newInstance(this.applicationContextProvider.get(), this.creationContextFactoryProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
