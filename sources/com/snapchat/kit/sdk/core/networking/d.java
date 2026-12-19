package com.snapchat.kit.sdk.core.networking;

import com.snapchat.kit.sdk.core.security.Fingerprint;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements dagger.internal.c<c> {
    private final javax.inject.a<com.snapchat.kit.sdk.d> a;
    private final javax.inject.a<com.snapchat.kit.sdk.core.controller.a> b;
    private final javax.inject.a<String> c;
    private final javax.inject.a<Fingerprint> d;

    public d(javax.inject.a<com.snapchat.kit.sdk.d> r1, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r2, javax.inject.a<String> r3, javax.inject.a<Fingerprint> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static dagger.internal.c<c> a(javax.inject.a<com.snapchat.kit.sdk.d> r1, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r2, javax.inject.a<String> r3, javax.inject.a<Fingerprint> r4) {
        return new d(r1, r2, r3, r4);
    }

    public c a() {
        return new c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
