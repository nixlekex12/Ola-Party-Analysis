package com.snapchat.kit.sdk.core.networking;

import okhttp3.Cache;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements dagger.internal.c<ClientFactory> {
    private final javax.inject.a<Cache> a;
    private final javax.inject.a<com.google.gson.e> b;
    private final javax.inject.a<e> c;
    private final javax.inject.a<c> d;

    public a(javax.inject.a<Cache> r1, javax.inject.a<com.google.gson.e> r2, javax.inject.a<e> r3, javax.inject.a<c> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static dagger.internal.c<ClientFactory> a(javax.inject.a<Cache> r1, javax.inject.a<com.google.gson.e> r2, javax.inject.a<e> r3, javax.inject.a<c> r4) {
        return new a(r1, r2, r3, r4);
    }

    public ClientFactory a() {
        return new ClientFactory(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
