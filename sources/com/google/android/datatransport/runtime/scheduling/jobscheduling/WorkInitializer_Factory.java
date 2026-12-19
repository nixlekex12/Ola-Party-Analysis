package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkInitializer_Factory implements Factory<WorkInitializer> {
    private final javax.inject.a<Executor> executorProvider;
    private final javax.inject.a<SynchronizationGuard> guardProvider;
    private final javax.inject.a<WorkScheduler> schedulerProvider;
    private final javax.inject.a<EventStore> storeProvider;

    public WorkInitializer_Factory(javax.inject.a<Executor> r1, javax.inject.a<EventStore> r2, javax.inject.a<WorkScheduler> r3, javax.inject.a<SynchronizationGuard> r4) {
        this.executorProvider = r1;
        this.storeProvider = r2;
        this.schedulerProvider = r3;
        this.guardProvider = r4;
    }

    public static WorkInitializer_Factory create(javax.inject.a<Executor> r1, javax.inject.a<EventStore> r2, javax.inject.a<WorkScheduler> r3, javax.inject.a<SynchronizationGuard> r4) {
        return new WorkInitializer_Factory(r1, r2, r3, r4);
    }

    public static WorkInitializer newInstance(Executor r1, EventStore r2, WorkScheduler r3, SynchronizationGuard r4) {
        return new WorkInitializer(r1, r2, r3, r4);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public WorkInitializer get() {
        return newInstance(this.executorProvider.get(), this.storeProvider.get(), this.schedulerProvider.get(), this.guardProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
