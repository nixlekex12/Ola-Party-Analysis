package com.snapchat.kit.sdk;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements dagger.internal.c<OkHttpClient> {
    private final g a;

    public m(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<OkHttpClient> a(g r1) {
        return new m(r1);
    }

    public OkHttpClient a() {
        return (OkHttpClient) dagger.internal.d.b(this.a.g(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
