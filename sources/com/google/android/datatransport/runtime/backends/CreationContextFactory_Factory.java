package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.a;

/* JADX INFO: loaded from: classes2.dex */
public final class CreationContextFactory_Factory implements Factory<CreationContextFactory> {
    private final a<Context> applicationContextProvider;
    private final a<Clock> monotonicClockProvider;
    private final a<Clock> wallClockProvider;

    public CreationContextFactory_Factory(a<Context> r1, a<Clock> r2, a<Clock> r3) {
        this.applicationContextProvider = r1;
        this.wallClockProvider = r2;
        this.monotonicClockProvider = r3;
    }

    public static CreationContextFactory_Factory create(a<Context> r1, a<Clock> r2, a<Clock> r3) {
        return new CreationContextFactory_Factory(r1, r2, r3);
    }

    public static CreationContextFactory newInstance(Context r1, Clock r2, Clock r3) {
        return new CreationContextFactory(r1, r2, r3);
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public CreationContextFactory get() {
        return newInstance(this.applicationContextProvider.get(), this.wallClockProvider.get(), this.monotonicClockProvider.get());
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
