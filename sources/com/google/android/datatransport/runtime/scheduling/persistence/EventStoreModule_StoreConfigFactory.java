package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class EventStoreModule_StoreConfigFactory implements Factory<EventStoreConfig> {

    private static final class InstanceHolder {
        private static final EventStoreModule_StoreConfigFactory INSTANCE = null;

        static {
            INSTANCE = new EventStoreModule_StoreConfigFactory();
        }

        private InstanceHolder() {
        }

        static /* synthetic */ EventStoreModule_StoreConfigFactory access$000() {
            return INSTANCE;
        }
    }

    public EventStoreModule_StoreConfigFactory() {
    }

    public static EventStoreModule_StoreConfigFactory create() {
        return InstanceHolder.access$000();
    }

    public static EventStoreConfig storeConfig() {
        return (EventStoreConfig) Preconditions.checkNotNull(EventStoreModule.storeConfig(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public EventStoreConfig get() {
        return storeConfig();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
