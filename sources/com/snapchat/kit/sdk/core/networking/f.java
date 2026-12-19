package com.snapchat.kit.sdk.core.networking;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements dagger.internal.c<e> {
    private final javax.inject.a<com.snapchat.kit.sdk.d> a;
    private final javax.inject.a<com.snapchat.kit.sdk.core.controller.a> b;
    private final javax.inject.a<String> c;

    public f(javax.inject.a<com.snapchat.kit.sdk.d> r1, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r2, javax.inject.a<String> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static dagger.internal.c<e> a(javax.inject.a<com.snapchat.kit.sdk.d> r1, javax.inject.a<com.snapchat.kit.sdk.core.controller.a> r2, javax.inject.a<String> r3) {
        return new f(r1, r2, r3);
    }

    public e a() {
        return new e(this.a.get(), this.b.get(), this.c.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
