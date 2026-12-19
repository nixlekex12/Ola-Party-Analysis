package com.snapchat.kit.sdk.core.metrics.business;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements dagger.internal.c<e> {
    private final javax.inject.a<KitEventBaseFactory> a;

    public f(javax.inject.a<KitEventBaseFactory> r1) {
        this.a = r1;
    }

    public static dagger.internal.c<e> a(javax.inject.a<KitEventBaseFactory> r1) {
        return new f(r1);
    }

    public e a() {
        return new e(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
