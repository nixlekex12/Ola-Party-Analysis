package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class EventStoreModule_DbNameFactory implements Factory<String> {

    private static final class InstanceHolder {
        private static final EventStoreModule_DbNameFactory INSTANCE = null;

        static {
            INSTANCE = new EventStoreModule_DbNameFactory();
        }

        private InstanceHolder() {
        }

        static /* synthetic */ EventStoreModule_DbNameFactory access$000() {
            return INSTANCE;
        }
    }

    public EventStoreModule_DbNameFactory() {
    }

    public static EventStoreModule_DbNameFactory create() {
        return InstanceHolder.access$000();
    }

    public static String dbName() {
        return (String) Preconditions.checkNotNull(EventStoreModule.dbName(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public String get() {
        return dbName();
    }
}
