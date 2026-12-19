package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class Uploader_Factory implements Factory<Uploader> {
    private final javax.inject.a<BackendRegistry> backendRegistryProvider;
    private final javax.inject.a<ClientHealthMetricsStore> clientHealthMetricsStoreProvider;
    private final javax.inject.a<Clock> clockProvider;
    private final javax.inject.a<Context> contextProvider;
    private final javax.inject.a<EventStore> eventStoreProvider;
    private final javax.inject.a<Executor> executorProvider;
    private final javax.inject.a<SynchronizationGuard> guardProvider;
    private final javax.inject.a<Clock> uptimeClockProvider;
    private final javax.inject.a<WorkScheduler> workSchedulerProvider;

    public Uploader_Factory(javax.inject.a<Context> r1, javax.inject.a<BackendRegistry> r2, javax.inject.a<EventStore> r3, javax.inject.a<WorkScheduler> r4, javax.inject.a<Executor> r5, javax.inject.a<SynchronizationGuard> r6, javax.inject.a<Clock> r7, javax.inject.a<Clock> r8, javax.inject.a<ClientHealthMetricsStore> r9) {
        this.contextProvider = r1;
        this.backendRegistryProvider = r2;
        this.eventStoreProvider = r3;
        this.workSchedulerProvider = r4;
        this.executorProvider = r5;
        this.guardProvider = r6;
        this.clockProvider = r7;
        this.uptimeClockProvider = r8;
        this.clientHealthMetricsStoreProvider = r9;
    }

    public static Uploader_Factory create(javax.inject.a<Context> r11, javax.inject.a<BackendRegistry> r12, javax.inject.a<EventStore> r13, javax.inject.a<WorkScheduler> r14, javax.inject.a<Executor> r15, javax.inject.a<SynchronizationGuard> r16, javax.inject.a<Clock> r17, javax.inject.a<Clock> r18, javax.inject.a<ClientHealthMetricsStore> r19) {
        return new Uploader_Factory(r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static Uploader newInstance(Context r11, BackendRegistry r12, EventStore r13, WorkScheduler r14, Executor r15, SynchronizationGuard r16, Clock r17, Clock r18, ClientHealthMetricsStore r19) {
        return new Uploader(r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Uploader get() {
        return newInstance(this.contextProvider.get(), this.backendRegistryProvider.get(), this.eventStoreProvider.get(), this.workSchedulerProvider.get(), this.executorProvider.get(), this.guardProvider.get(), this.clockProvider.get(), this.uptimeClockProvider.get(), this.clientHealthMetricsStoreProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
