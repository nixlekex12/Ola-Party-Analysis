package com.snapchat.kit.sdk.creative.b;

import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements dagger.internal.c<a> {
    private final javax.inject.a<KitEventBaseFactory> a;

    public static a a(KitEventBaseFactory r1) {
        return new a(r1);
    }

    public a a() {
        return new a(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
