package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class SchedulingModule_WorkSchedulerFactory implements Factory<WorkScheduler> {
    private final javax.inject.a<Clock> clockProvider;
    private final javax.inject.a<SchedulerConfig> configProvider;
    private final javax.inject.a<Context> contextProvider;
    private final javax.inject.a<EventStore> eventStoreProvider;

    public SchedulingModule_WorkSchedulerFactory(javax.inject.a<Context> r1, javax.inject.a<EventStore> r2, javax.inject.a<SchedulerConfig> r3, javax.inject.a<Clock> r4) {
        this.contextProvider = r1;
        this.eventStoreProvider = r2;
        this.configProvider = r3;
        this.clockProvider = r4;
    }

    public static SchedulingModule_WorkSchedulerFactory create(javax.inject.a<Context> r1, javax.inject.a<EventStore> r2, javax.inject.a<SchedulerConfig> r3, javax.inject.a<Clock> r4) {
        return new SchedulingModule_WorkSchedulerFactory(r1, r2, r3, r4);
    }

    public static WorkScheduler workScheduler(Context r0, EventStore r1, SchedulerConfig r2, Clock r3) {
        return (WorkScheduler) Preconditions.checkNotNull(SchedulingModule.workScheduler(r0, r1, r2, r3), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public WorkScheduler get() {
        return workScheduler(this.contextProvider.get(), this.eventStoreProvider.get(), this.configProvider.get(), this.clockProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
