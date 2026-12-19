package com.snapchat.kit.sdk.core.metrics.a;

import android.content.SharedPreferences;
import com.snapchat.kit.sdk.core.metrics.MetricsClient;
import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<SharedPreferences> a;
    private final javax.inject.a<MetricsClient> b;
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> c;

    public b(javax.inject.a<SharedPreferences> r1, javax.inject.a<MetricsClient> r2, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static c<a> a(javax.inject.a<SharedPreferences> r1, javax.inject.a<MetricsClient> r2, javax.inject.a<com.snapchat.kit.sdk.core.metrics.b.a> r3) {
        return new b(r1, r2, r3);
    }

    public a a() {
        return new a(this.a.get(), this.b.get(), this.c.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
