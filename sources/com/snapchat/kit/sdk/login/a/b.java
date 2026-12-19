package com.snapchat.kit.sdk.login.a;

import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<MetricQueue<OpMetric>> a;

    public b(javax.inject.a<MetricQueue<OpMetric>> r1) {
        this.a = r1;
    }

    public static c<a> a(javax.inject.a<MetricQueue<OpMetric>> r1) {
        return new b(r1);
    }

    public a a() {
        return new a(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
