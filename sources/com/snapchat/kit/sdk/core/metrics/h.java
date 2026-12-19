package com.snapchat.kit.sdk.core.metrics;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements dagger.internal.c<b> {
    private final javax.inject.a<Context> a;
    private final javax.inject.a<ScheduledExecutorService> b;

    public h(javax.inject.a<Context> r1, javax.inject.a<ScheduledExecutorService> r2) {
        this.a = r1;
        this.b = r2;
    }

    public static dagger.internal.c<b> a(javax.inject.a<Context> r1, javax.inject.a<ScheduledExecutorService> r2) {
        return new h(r1, r2);
    }

    public b a() {
        return (b) dagger.internal.d.b(d.a(this.a.get(), this.b.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
