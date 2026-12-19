package com.snapchat.kit.sdk.core.metrics;

import com.snapchat.kit.sdk.core.networking.ClientFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements dagger.internal.c<MetricsClient> {
    private final javax.inject.a<ClientFactory> a;

    public g(javax.inject.a<ClientFactory> r1) {
        this.a = r1;
    }

    public static dagger.internal.c<MetricsClient> a(javax.inject.a<ClientFactory> r1) {
        return new g(r1);
    }

    public MetricsClient a() {
        return (MetricsClient) dagger.internal.d.b(d.a(this.a.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
