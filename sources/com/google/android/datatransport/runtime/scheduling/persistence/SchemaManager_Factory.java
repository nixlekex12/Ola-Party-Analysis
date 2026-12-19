package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;

/* JADX INFO: loaded from: classes2.dex */
public final class SchemaManager_Factory implements Factory<SchemaManager> {
    private final javax.inject.a<Context> contextProvider;
    private final javax.inject.a<String> dbNameProvider;
    private final javax.inject.a<Integer> schemaVersionProvider;

    public SchemaManager_Factory(javax.inject.a<Context> r1, javax.inject.a<String> r2, javax.inject.a<Integer> r3) {
        this.contextProvider = r1;
        this.dbNameProvider = r2;
        this.schemaVersionProvider = r3;
    }

    public static SchemaManager_Factory create(javax.inject.a<Context> r1, javax.inject.a<String> r2, javax.inject.a<Integer> r3) {
        return new SchemaManager_Factory(r1, r2, r3);
    }

    public static SchemaManager newInstance(Context r1, String r2, int r3) {
        return new SchemaManager(r1, r2, r3);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public SchemaManager get() {
        return newInstance(this.contextProvider.get(), this.dbNameProvider.get(), this.schemaVersionProvider.get().intValue());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
