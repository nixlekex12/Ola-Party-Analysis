package com.snapchat.kit.sdk.core.metrics.business;

import android.content.SharedPreferences;
import com.snapchat.kit.sdk.core.metrics.MetricsClient;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements dagger.internal.c<a> {
    private final javax.inject.a<SharedPreferences> a;
    private final javax.inject.a<h> b;
    private final javax.inject.a<MetricsClient> c;
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> d;

    public b(javax.inject.a<SharedPreferences> r1, javax.inject.a<h> r2, javax.inject.a<MetricsClient> r3, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static dagger.internal.c<a> a(javax.inject.a<SharedPreferences> r1, javax.inject.a<h> r2, javax.inject.a<MetricsClient> r3, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r4) {
        return new b(r1, r2, r3, r4);
    }

    public a a() {
        return new a(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
