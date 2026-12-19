package com.snapchat.kit.sdk.core.metrics;

import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements dagger.internal.c<MetricQueue<OpMetric>> {
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.a.a> a;
    private final javax.inject.a<ScheduledExecutorService> b;
    private final javax.inject.a<b> c;

    public i(javax.inject.a<com.snapchat.kit.sdk.core.metrics.a.a> r1, javax.inject.a<ScheduledExecutorService> r2, javax.inject.a<b> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static dagger.internal.c<MetricQueue<OpMetric>> a(javax.inject.a<com.snapchat.kit.sdk.core.metrics.a.a> r1, javax.inject.a<ScheduledExecutorService> r2, javax.inject.a<b> r3) {
        return new i(r1, r2, r3);
    }

    public MetricQueue<OpMetric> a() {
        return (MetricQueue) dagger.internal.d.b(d.a(this.a.get(), this.b.get(), this.c.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
