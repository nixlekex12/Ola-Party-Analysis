package com.snapchat.kit.sdk.core.metrics;

import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements dagger.internal.c<a<ServerEvent>> {
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.a> a;
    private final javax.inject.a<ScheduledExecutorService> b;
    private final javax.inject.a<b> c;

    public e(javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.a> r1, javax.inject.a<ScheduledExecutorService> r2, javax.inject.a<b> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static dagger.internal.c<a<ServerEvent>> a(javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.a> r1, javax.inject.a<ScheduledExecutorService> r2, javax.inject.a<b> r3) {
        return new e(r1, r2, r3);
    }

    public a<ServerEvent> a() {
        return (a) dagger.internal.d.b(d.a(this.a.get(), this.b.get(), this.c.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
