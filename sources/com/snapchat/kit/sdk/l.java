package com.snapchat.kit.sdk;

import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements dagger.internal.c<d> {
    private final g a;
    private final javax.inject.a<com.snapchat.kit.sdk.core.security.g> b;
    private final javax.inject.a<com.snapchat.kit.sdk.core.controller.a> c;
    private final javax.inject.a<OkHttpClient> d;
    private final javax.inject.a<com.google.gson.e> e;
    private final javax.inject.a<MetricQueue<ServerEvent>> f;
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.e> g;
    private final javax.inject.a<MetricQueue<OpMetric>> h;

    public l(g r1, javax.inject.a<com.snapchat.kit.sdk.core.security.g> r2, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r3, javax.inject.a<OkHttpClient> r4, javax.inject.a<com.google.gson.e> r5, javax.inject.a<MetricQueue<ServerEvent>> r6, javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.e> r7, javax.inject.a<MetricQueue<OpMetric>> r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
    }

    public static dagger.internal.c<d> a(g r10, javax.inject.a<com.snapchat.kit.sdk.core.security.g> r11, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r12, javax.inject.a<OkHttpClient> r13, javax.inject.a<com.google.gson.e> r14, javax.inject.a<MetricQueue<ServerEvent>> r15, javax.inject.a<com.snapchat.kit.sdk.core.metrics.business.e> r16, javax.inject.a<MetricQueue<OpMetric>> r17) {
        return new l(r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public d a() {
        return (d) dagger.internal.d.b(this.a.a(this.b.get(), this.c.get(), this.d.get(), this.e.get(), dagger.internal.b.a(this.f), this.g.get(), dagger.internal.b.a(this.h)), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
