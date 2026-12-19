package com.snapchat.kit.sdk.core.metrics.b;

import com.google.gson.e;
import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<e> a;

    public b(javax.inject.a<e> r1) {
        this.a = r1;
    }

    public static c<a> a(javax.inject.a<e> r1) {
        return new b(r1);
    }

    public a a() {
        return new a(this.a.get());
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
