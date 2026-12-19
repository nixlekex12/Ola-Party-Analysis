package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class TimeModule_EventClockFactory implements Factory<Clock> {

    private static final class InstanceHolder {
        private static final TimeModule_EventClockFactory INSTANCE = null;

        static {
            INSTANCE = new TimeModule_EventClockFactory();
        }

        private InstanceHolder() {
        }

        static /* synthetic */ TimeModule_EventClockFactory access$000() {
            return INSTANCE;
        }
    }

    public TimeModule_EventClockFactory() {
    }

    public static TimeModule_EventClockFactory create() {
        return InstanceHolder.access$000();
    }

    public static Clock eventClock() {
        return (Clock) Preconditions.checkNotNull(TimeModule.eventClock(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public Clock get() {
        return eventClock();
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
