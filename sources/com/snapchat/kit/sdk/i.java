package com.snapchat.kit.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements dagger.internal.c<String> {
    private final g a;

    public i(g r1) {
        this.a = r1;
    }

    public static dagger.internal.c<String> a(g r1) {
        return new i(r1);
    }

    public String a() {
        return (String) dagger.internal.d.b(this.a.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
