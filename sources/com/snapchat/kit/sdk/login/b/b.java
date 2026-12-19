package com.snapchat.kit.sdk.login.b;

import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<AuthTokenManager> a;
    private final javax.inject.a<LoginStateController> b;
    private final javax.inject.a<com.snapchat.kit.sdk.login.a.a> c;

    public b(javax.inject.a<AuthTokenManager> r1, javax.inject.a<LoginStateController> r2, javax.inject.a<com.snapchat.kit.sdk.login.a.a> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static c<a> a(javax.inject.a<AuthTokenManager> r1, javax.inject.a<LoginStateController> r2, javax.inject.a<com.snapchat.kit.sdk.login.a.a> r3) {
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
