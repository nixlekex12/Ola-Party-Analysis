package com.snapchat.kit.sdk.login.networking;

import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<LoginClient> a;
    private final javax.inject.a<com.snapchat.kit.sdk.login.a.a> b;

    public b(javax.inject.a<LoginClient> r1, javax.inject.a<com.snapchat.kit.sdk.login.a.a> r2) {
        this.a = r1;
        this.b = r2;
    }

    public static c<a> a(javax.inject.a<LoginClient> r1, javax.inject.a<com.snapchat.kit.sdk.login.a.a> r2) {
        return new b(r1, r2);
    }

    public a a() {
        return new a(this.a.get(), this.b.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
