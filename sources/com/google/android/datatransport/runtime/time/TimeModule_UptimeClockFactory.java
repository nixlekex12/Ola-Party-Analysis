package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class TimeModule_UptimeClockFactory implements Factory<Clock> {

    private static final class InstanceHolder {
        private static final TimeModule_UptimeClockFactory INSTANCE = null;

        static {
            INSTANCE = new TimeModule_UptimeClockFactory();
        }

        private InstanceHolder() {
        }

        static /* synthetic */ TimeModule_UptimeClockFactory access$000() {
            return INSTANCE;
        }
    }

    public TimeModule_UptimeClockFactory() {
    }

    public static TimeModule_UptimeClockFactory create() {
        return InstanceHolder.access$000();
    }

    public static Clock uptimeClock() {
        return (Clock) Preconditions.checkNotNull(TimeModule.uptimeClock(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Clock get() {
        return uptimeClock();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
