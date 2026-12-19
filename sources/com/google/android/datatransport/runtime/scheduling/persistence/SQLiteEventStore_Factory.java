package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class SQLiteEventStore_Factory implements Factory<SQLiteEventStore> {
    private final javax.inject.a<Clock> clockProvider;
    private final javax.inject.a<EventStoreConfig> configProvider;
    private final javax.inject.a<String> packageNameProvider;
    private final javax.inject.a<SchemaManager> schemaManagerProvider;
    private final javax.inject.a<Clock> wallClockProvider;

    public SQLiteEventStore_Factory(javax.inject.a<Clock> r1, javax.inject.a<Clock> r2, javax.inject.a<EventStoreConfig> r3, javax.inject.a<SchemaManager> r4, javax.inject.a<String> r5) {
        this.wallClockProvider = r1;
        this.clockProvider = r2;
        this.configProvider = r3;
        this.schemaManagerProvider = r4;
        this.packageNameProvider = r5;
    }

    public static SQLiteEventStore_Factory create(javax.inject.a<Clock> r7, javax.inject.a<Clock> r8, javax.inject.a<EventStoreConfig> r9, javax.inject.a<SchemaManager> r10, javax.inject.a<String> r11) {
        return new SQLiteEventStore_Factory(r7, r8, r9, r10, r11);
    }

    public static SQLiteEventStore newInstance(Clock r7, Clock r8, Object r9, Object r10, javax.inject.a<String> r11) {
        return new SQLiteEventStore(r7, r8, (EventStoreConfig) r9, (SchemaManager) r10, r11);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public SQLiteEventStore get() {
        return newInstance(this.wallClockProvider.get(), this.clockProvider.get(), this.configProvider.get(), this.schemaManagerProvider.get(), this.packageNameProvider);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
