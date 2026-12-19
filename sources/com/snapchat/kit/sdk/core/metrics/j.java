package com.snapchat.kit.sdk.core.metrics;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements dagger.internal.c<ScheduledExecutorService> {
    private static final j a = null;

    static {
        a = new j();
    }

    public j() {
    }

    public static dagger.internal.c<ScheduledExecutorService> b() {
        return a;
    }

    public ScheduledExecutorService a() {
        return (ScheduledExecutorService) dagger.internal.d.b(d.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
