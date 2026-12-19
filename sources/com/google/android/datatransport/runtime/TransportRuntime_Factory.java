package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class TransportRuntime_Factory implements Factory<TransportRuntime> {
    private final javax.inject.a<Clock> eventClockProvider;
    private final javax.inject.a<WorkInitializer> initializerProvider;
    private final javax.inject.a<Scheduler> schedulerProvider;
    private final javax.inject.a<Uploader> uploaderProvider;
    private final javax.inject.a<Clock> uptimeClockProvider;

    public TransportRuntime_Factory(javax.inject.a<Clock> r1, javax.inject.a<Clock> r2, javax.inject.a<Scheduler> r3, javax.inject.a<Uploader> r4, javax.inject.a<WorkInitializer> r5) {
        this.eventClockProvider = r1;
        this.uptimeClockProvider = r2;
        this.schedulerProvider = r3;
        this.uploaderProvider = r4;
        this.initializerProvider = r5;
    }

    public static TransportRuntime_Factory create(javax.inject.a<Clock> r7, javax.inject.a<Clock> r8, javax.inject.a<Scheduler> r9, javax.inject.a<Uploader> r10, javax.inject.a<WorkInitializer> r11) {
        return new TransportRuntime_Factory(r7, r8, r9, r10, r11);
    }

    public static TransportRuntime newInstance(Clock r7, Clock r8, Scheduler r9, Uploader r10, WorkInitializer r11) {
        return new TransportRuntime(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public TransportRuntime get() {
        return newInstance(this.eventClockProvider.get(), this.uptimeClockProvider.get(), this.schedulerProvider.get(), this.uploaderProvider.get(), this.initializerProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
