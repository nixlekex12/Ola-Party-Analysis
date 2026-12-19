package com.snapchat.kit.sdk.core.metrics.business;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements dagger.internal.c<KitEventBaseFactory> {
    private final javax.inject.a<String> a;

    public g(javax.inject.a<String> r1) {
        this.a = r1;
    }

    public static KitEventBaseFactory a(String r1) {
        return new KitEventBaseFactory(r1);
    }

    public static dagger.internal.c<KitEventBaseFactory> a(javax.inject.a<String> r1) {
        return new g(r1);
    }

    public KitEventBaseFactory a() {
        return new KitEventBaseFactory(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
