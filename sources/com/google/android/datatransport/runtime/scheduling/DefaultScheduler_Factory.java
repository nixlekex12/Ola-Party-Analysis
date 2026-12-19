package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultScheduler_Factory implements Factory<DefaultScheduler> {
    private final javax.inject.a<BackendRegistry> backendRegistryProvider;
    private final javax.inject.a<EventStore> eventStoreProvider;
    private final javax.inject.a<Executor> executorProvider;
    private final javax.inject.a<SynchronizationGuard> guardProvider;
    private final javax.inject.a<WorkScheduler> workSchedulerProvider;

    public DefaultScheduler_Factory(javax.inject.a<Executor> r1, javax.inject.a<BackendRegistry> r2, javax.inject.a<WorkScheduler> r3, javax.inject.a<EventStore> r4, javax.inject.a<SynchronizationGuard> r5) {
        this.executorProvider = r1;
        this.backendRegistryProvider = r2;
        this.workSchedulerProvider = r3;
        this.eventStoreProvider = r4;
        this.guardProvider = r5;
    }

    public static DefaultScheduler_Factory create(javax.inject.a<Executor> r7, javax.inject.a<BackendRegistry> r8, javax.inject.a<WorkScheduler> r9, javax.inject.a<EventStore> r10, javax.inject.a<SynchronizationGuard> r11) {
        return new DefaultScheduler_Factory(r7, r8, r9, r10, r11);
    }

    public static DefaultScheduler newInstance(Executor r7, BackendRegistry r8, WorkScheduler r9, EventStore r10, SynchronizationGuard r11) {
        return new DefaultScheduler(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public DefaultScheduler get() {
        return newInstance(this.executorProvider.get(), this.backendRegistryProvider.get(), this.workSchedulerProvider.get(), this.eventStoreProvider.get(), this.guardProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
