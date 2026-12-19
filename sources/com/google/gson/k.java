package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public k() {
    }

    public boolean a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public h d() {
        if (h() == false) goto L7;
        return (h) this;
    L7:
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public m e() {
        if (j() == false) goto L7;
        return (m) this;
    L7:
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public o f() {
        if (k() == false) goto L7;
        return (o) this;
    L7:
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public String g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean h() {
        return this instanceof h;
    }

    public boolean i() {
        return this instanceof l;
    }

    public boolean j() {
        return this instanceof m;
    }

    public boolean k() {
        return this instanceof o;
    }

    public String toString() {
        StringWriter r0 = new StringWriter();     // Catch: IOException -> L4
        com.google.gson.stream.b r1 = new com.google.gson.stream.b(r0);     // Catch: IOException -> L4
        r1.K(true);     // Catch: IOException -> L4
        com.google.gson.internal.i.b(this, r1);     // Catch: IOException -> L4
        return r0.toString();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }
}
