package com.google.gson.internal.bind;

import com.google.gson.r;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes2.dex */
final class m<T> extends r<T> {
    private final com.google.gson.e a;
    private final r<T> b;
    private final Type c;

    m(com.google.gson.e r1, r<T> r2, Type r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private Type a(Type r2, Object r3) {
        if (r3 != null) goto L4;
        return r2;
    L4:
        if (r2 == Object.class) goto L10;
        if ((r2 instanceof TypeVariable) == true) goto L10;
        if ((r2 instanceof Class) == true) goto L10;
        return r2;
    L10:
        return r3.getClass();
    }

    @Override // com.google.gson.r
    public T read(com.google.gson.stream.a r2) throws IOException {
        return this.b.read(r2);
    }

    @Override // com.google.gson.r
    public void write(com.google.gson.stream.b r4, T r5) throws IOException {
        r<T> r0 = this.b;
        Type r1 = a(this.c, r5);
        if (r1 == this.c) goto L10;
        r0 = this.a.n(com.google.gson.reflect.a.get(r1));
        if ((r0 instanceof i.b) == false) goto L10;
        r<T> r2 = this.b;
        if ((r2 instanceof i.b) == true) goto L10;
        r0 = r2;
    L10:
        r0.write(r4, r5);
    }
}
