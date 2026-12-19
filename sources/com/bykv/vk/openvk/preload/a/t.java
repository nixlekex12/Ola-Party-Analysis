package com.bykv.vk.openvk.preload.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class t<T> {
    public t() {
    }

    public final k a(T r4) {
        com.bykv.vk.openvk.preload.a.b.a.f r0 = new com.bykv.vk.openvk.preload.a.b.a.f();     // Catch: IOException -> L8
        a(r0, r4);     // Catch: IOException -> L8
        if (r0.a.isEmpty() == false) goto L7;
        return r0.b;
    L7:
        throw new IllegalStateException("Expected one JSON element but was " + r0.a);     // Catch: IOException -> L8
    L8:
        e = move-exception;
        throw new l(e);
    }

    public final t<T> a() {
        return new AnonymousClass1(this);
    }

    public abstract T a(com.bykv.vk.openvk.preload.a.d.a r1) throws IOException;

    public abstract void a(com.bykv.vk.openvk.preload.a.d.c r1, T r2) throws IOException;
}
