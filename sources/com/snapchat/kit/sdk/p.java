package com.snapchat.kit.sdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements dagger.internal.c<Handler> {
    private final g a;

    public p(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<Handler> a(g r1) {
        return new p(r1);
    }

    public Handler a() {
        return (Handler) dagger.internal.d.b(this.a.h(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
