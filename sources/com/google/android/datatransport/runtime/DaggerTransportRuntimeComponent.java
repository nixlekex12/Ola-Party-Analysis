package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.DoubleCheck;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.InstanceFactory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_DbNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_PackageNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_SchemaVersionFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_StoreConfigFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {
    private javax.inject.a<SchedulerConfig> configProvider;
    private javax.inject.a creationContextFactoryProvider;
    private javax.inject.a<DefaultScheduler> defaultSchedulerProvider;
    private javax.inject.a<Executor> executorProvider;
    private javax.inject.a metadataBackendRegistryProvider;
    private javax.inject.a<String> packageNameProvider;
    private javax.inject.a<SQLiteEventStore> sQLiteEventStoreProvider;
    private javax.inject.a schemaManagerProvider;
    private javax.inject.a<Context> setApplicationContextProvider;
    private javax.inject.a<TransportRuntime> transportRuntimeProvider;
    private javax.inject.a<Uploader> uploaderProvider;
    private javax.inject.a<WorkInitializer> workInitializerProvider;
    private javax.inject.a<WorkScheduler> workSchedulerProvider;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.DaggerTransportRuntimeComponent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Builder implements TransportRuntimeComponent.Builder {
        private Context setApplicationContext;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public TransportRuntimeComponent build() {
            Preconditions.checkBuilderRequirement(this.setApplicationContext, Context.class);
            return new DaggerTransportRuntimeComponent(this.setApplicationContext, null);
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public Builder setApplicationContext(Context r1) {
            this.setApplicationContext = (Context) Preconditions.checkNotNull(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public /* bridge */ /* synthetic */ TransportRuntimeComponent.Builder setApplicationContext(Context r1) {
            return setApplicationContext(r1);
        }
    }

    private DaggerTransportRuntimeComponent(Context r1) {
        initialize(r1);
    }

    /* synthetic */ DaggerTransportRuntimeComponent(Context r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static TransportRuntimeComponent.Builder builder() {
        return new Builder(null);
    }

    private void initialize(Context r10) {
        this.executorProvider = DoubleCheck.provider(ExecutionModule_ExecutorFactory.create());
        Factory r11 = InstanceFactory.create(r10);
        this.setApplicationContextProvider = r11;
        CreationContextFactory_Factory r12 = CreationContextFactory_Factory.create(r11, TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create());
        this.creationContextFactoryProvider = r12;
        this.metadataBackendRegistryProvider = DoubleCheck.provider(MetadataBackendRegistry_Factory.create(this.setApplicationContextProvider, r12));
        this.schemaManagerProvider = SchemaManager_Factory.create(this.setApplicationContextProvider, EventStoreModule_DbNameFactory.create(), EventStoreModule_SchemaVersionFactory.create());
        this.packageNameProvider = DoubleCheck.provider(EventStoreModule_PackageNameFactory.create(this.setApplicationContextProvider));
        this.sQLiteEventStoreProvider = DoubleCheck.provider(SQLiteEventStore_Factory.create(TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), EventStoreModule_StoreConfigFactory.create(), this.schemaManagerProvider, this.packageNameProvider));
        SchedulingConfigModule_ConfigFactory r13 = SchedulingConfigModule_ConfigFactory.create(TimeModule_EventClockFactory.create());
        this.configProvider = r13;
        SchedulingModule_WorkSchedulerFactory r14 = SchedulingModule_WorkSchedulerFactory.create(this.setApplicationContextProvider, this.sQLiteEventStoreProvider, r13, TimeModule_UptimeClockFactory.create());
        this.workSchedulerProvider = r14;
        javax.inject.a<Executor> r0 = this.executorProvider;
        javax.inject.a r1 = this.metadataBackendRegistryProvider;
        javax.inject.a<SQLiteEventStore> r2 = this.sQLiteEventStoreProvider;
        this.defaultSchedulerProvider = DefaultScheduler_Factory.create(r0, r1, r14, r2, r2);
        javax.inject.a<Context> r3 = this.setApplicationContextProvider;
        javax.inject.a r4 = this.metadataBackendRegistryProvider;
        javax.inject.a<SQLiteEventStore> r5 = this.sQLiteEventStoreProvider;
        this.uploaderProvider = Uploader_Factory.create(r3, r4, r5, this.workSchedulerProvider, this.executorProvider, r5, TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), this.sQLiteEventStoreProvider);
        javax.inject.a<Executor> r15 = this.executorProvider;
        javax.inject.a<SQLiteEventStore> r6 = this.sQLiteEventStoreProvider;
        this.workInitializerProvider = WorkInitializer_Factory.create(r15, r6, this.workSchedulerProvider, r6);
        this.transportRuntimeProvider = DoubleCheck.provider(TransportRuntime_Factory.create(TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), this.defaultSchedulerProvider, this.uploaderProvider, this.workInitializerProvider));
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    EventStore getEventStore() {
        return this.sQLiteEventStoreProvider.get();
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    TransportRuntime getTransportRuntime() {
        return this.transportRuntimeProvider.get();
    }
}
