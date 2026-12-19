package com.snapchat.kit.sdk.core.metrics;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements dagger.internal.c<l> {
    private final javax.inject.a<SharedPreferences> a;
    private final javax.inject.a<MetricsClient> b;
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> c;
    private final javax.inject.a<String> d;

    public m(javax.inject.a<SharedPreferences> r1, javax.inject.a<MetricsClient> r2, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r3, javax.inject.a<String> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static dagger.internal.c<l> a(javax.inject.a<SharedPreferences> r1, javax.inject.a<MetricsClient> r2, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r3, javax.inject.a<String> r4) {
        return new m(r1, r2, r3, r4);
    }

    public l a() {
        return new l(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
