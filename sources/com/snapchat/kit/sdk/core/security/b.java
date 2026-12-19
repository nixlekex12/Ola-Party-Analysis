package com.snapchat.kit.sdk.core.security;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements dagger.internal.c<Fingerprint> {
    private final javax.inject.a<Context> a;

    public b(javax.inject.a<Context> r1) {
        this.a = r1;
    }

    public static dagger.internal.c<Fingerprint> a(javax.inject.a<Context> r1) {
        return new b(r1);
    }

    public Fingerprint a() {
        return new Fingerprint(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
