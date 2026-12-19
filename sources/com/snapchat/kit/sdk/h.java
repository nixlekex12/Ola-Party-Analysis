package com.snapchat.kit.sdk;

import okhttp3.Cache;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements dagger.internal.c<Cache> {
    private final g a;

    public h(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<Cache> a(g r1) {
        return new h(r1);
    }

    public Cache a() {
        return (Cache) dagger.internal.d.b(this.a.f(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
