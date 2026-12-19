package com.snapchat.kit.sdk.creative.b;

import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements dagger.internal.c<c> {
    private final javax.inject.a<MetricQueue<OpMetric>> a;

    public d(javax.inject.a<MetricQueue<OpMetric>> r1) {
        this.a = r1;
    }

    public static dagger.internal.c<c> a(javax.inject.a<MetricQueue<OpMetric>> r1) {
        return new d(r1);
    }

    public c a() {
        return new c(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
