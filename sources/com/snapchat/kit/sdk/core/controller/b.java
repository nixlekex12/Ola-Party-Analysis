package com.snapchat.kit.sdk.core.controller;

import android.os.Handler;
import dagger.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<a> {
    private final javax.inject.a<Handler> a;

    public b(javax.inject.a<Handler> r1) {
        this.a = r1;
    }

    public static c<a> a(javax.inject.a<Handler> r1) {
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
