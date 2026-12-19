package com.snapchat.kit.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements dagger.internal.c<SharedPreferences> {
    private final g a;

    public o(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<SharedPreferences> a(g r1) {
        return new o(r1);
    }

    public SharedPreferences a() {
        return (SharedPreferences) dagger.internal.d.b(this.a.e(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
