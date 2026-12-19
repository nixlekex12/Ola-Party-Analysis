package com.snapchat.kit.sdk.core.metrics.business;

import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements dagger.internal.c<c> {
    private final javax.inject.a<h> a;
    private final javax.inject.a<com.snapchat.kit.sdk.core.metrics.a<ServerEvent>> b;

    public d(javax.inject.a<h> r1, javax.inject.a<com.snapchat.kit.sdk.core.metrics.a<ServerEvent>> r2) {
        this.a = r1;
        this.b = r2;
    }

    public static dagger.internal.c<c> a(javax.inject.a<h> r1, javax.inject.a<com.snapchat.kit.sdk.core.metrics.a<ServerEvent>> r2) {
        return new d(r1, r2);
    }

    public c a() {
        return new c(this.a.get(), this.b.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
