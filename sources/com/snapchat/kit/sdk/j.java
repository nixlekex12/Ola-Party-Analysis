package com.snapchat.kit.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements dagger.internal.c<Context> {
    private final g a;

    public j(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<Context> a(g r1) {
        return new j(r1);
    }

    public Context a() {
        return (Context) dagger.internal.d.b(this.a.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
