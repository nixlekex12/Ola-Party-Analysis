package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class SchedulingConfigModule_ConfigFactory implements Factory<SchedulerConfig> {
    private final javax.inject.a<Clock> clockProvider;

    public SchedulingConfigModule_ConfigFactory(javax.inject.a<Clock> r1) {
        this.clockProvider = r1;
    }

    public static SchedulerConfig config(Clock r1) {
        return (SchedulerConfig) Preconditions.checkNotNull(SchedulingConfigModule.config(r1), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static SchedulingConfigModule_ConfigFactory create(javax.inject.a<Clock> r1) {
        return new SchedulingConfigModule_ConfigFactory(r1);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public SchedulerConfig get() {
        return config(this.clockProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
