package com.snapchat.kit.sdk.login;

import com.snapchat.kit.sdk.core.networking.ClientFactory;
import com.snapchat.kit.sdk.login.networking.LoginClient;
import dagger.internal.d;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements dagger.internal.c<LoginClient> {
    private final b a;
    private final javax.inject.a<ClientFactory> b;

    public c(b r1, javax.inject.a<ClientFactory> r2) {
        this.a = r1;
        this.b = r2;
    }

    public static dagger.internal.c<LoginClient> a(b r1, javax.inject.a<ClientFactory> r2) {
        return new c(r1, r2);
    }

    public LoginClient a() {
        return (LoginClient) d.b(this.a.a(this.b.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
