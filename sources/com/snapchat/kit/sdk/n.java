package com.snapchat.kit.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements dagger.internal.c<com.snapchat.kit.sdk.core.security.g> {
    private final g a;
    private final javax.inject.a<com.google.gson.e> b;
    private final javax.inject.a<SharedPreferences> c;

    public n(g r1, javax.inject.a<com.google.gson.e> r2, javax.inject.a<SharedPreferences> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static dagger.internal.c<com.snapchat.kit.sdk.core.security.g> a(g r1, javax.inject.a<com.google.gson.e> r2, javax.inject.a<SharedPreferences> r3) {
        return new n(r1, r2, r3);
    }

    public com.snapchat.kit.sdk.core.security.g a() {
        return (com.snapchat.kit.sdk.core.security.g) dagger.internal.d.b(this.a.a(this.b.get(), this.c.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
