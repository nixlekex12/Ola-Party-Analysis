package com.bykv.vk.openvk.preload.a;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public k() {
    }

    public Number a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final p g() {
        if ((this instanceof p) == false) goto L7;
        return (p) this;
    L7:
        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(this)));
    }

    public String toString() {
        StringWriter r0 = new StringWriter();     // Catch: IOException -> L4
        com.bykv.vk.openvk.preload.a.d.c r1 = new com.bykv.vk.openvk.preload.a.d.c(r0);     // Catch: IOException -> L4
        r1.c = true;     // Catch: IOException -> L4
        com.bykv.vk.openvk.preload.a.b.k.a(this, r1);     // Catch: IOException -> L4
        return r0.toString();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }
}
