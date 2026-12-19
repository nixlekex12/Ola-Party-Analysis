package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Binds;
import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class EventStoreModule {
    public EventStoreModule() {
    }

    @Provides
    @Named
    static String dbName() {
        return "com.google.android.datatransport.events";
    }

    @Provides
    @Singleton
    @Named
    static String packageName(Context r0) {
        return r0.getPackageName();
    }

    @Provides
    @Named
    static int schemaVersion() {
        return SchemaManager.SCHEMA_VERSION;
    }

    @Provides
    static EventStoreConfig storeConfig() {
        return EventStoreConfig.DEFAULT;
    }

    @Binds
    abstract ClientHealthMetricsStore clientHealthMetricsStore(SQLiteEventStore r1);

    @Binds
    abstract EventStore eventStore(SQLiteEventStore r1);

    @Binds
    abstract SynchronizationGuard synchronizationGuard(SQLiteEventStore r1);
}
