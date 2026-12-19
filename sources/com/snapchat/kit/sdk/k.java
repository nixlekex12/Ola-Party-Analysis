package com.snapchat.kit.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements dagger.internal.c<com.google.gson.e> {
    private final g a;

    public k(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<com.google.gson.e> a(g r1) {
        return new k(r1);
    }

    public com.google.gson.e a() {
        return (com.google.gson.e) dagger.internal.d.b(this.a.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
