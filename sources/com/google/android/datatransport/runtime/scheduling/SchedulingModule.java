package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Binds;
import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoScheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class SchedulingModule {
    public SchedulingModule() {
    }

    @Provides
    static WorkScheduler workScheduler(Context r0, EventStore r1, SchedulerConfig r2, @Monotonic Clock r3) {
        return new JobInfoScheduler(r0, r1, r2);
    }

    @Binds
    abstract Scheduler scheduler(DefaultScheduler r1);
}
