package com.snapchat.kit.sdk.core.metrics;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements dagger.internal.c<com.snapchat.kit.sdk.core.metrics.business.h> {
    private final javax.inject.a<SharedPreferences> a;

    public k(javax.inject.a<SharedPreferences> r1) {
        this.a = r1;
    }

    public static dagger.internal.c<com.snapchat.kit.sdk.core.metrics.business.h> a(javax.inject.a<SharedPreferences> r1) {
        return new k(r1);
    }

    public com.snapchat.kit.sdk.core.metrics.business.h a() {
        return (com.snapchat.kit.sdk.core.metrics.business.h) dagger.internal.d.b(d.a(this.a.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
