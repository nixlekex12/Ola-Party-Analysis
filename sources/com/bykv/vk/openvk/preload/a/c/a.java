package com.bykv.vk.openvk.preload.a.c;

import com.bykv.vk.openvk.preload.a.b.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {
    public final Class<? super T> b;
    public final Type c;
    final int d;

    protected a() {
        Type r0 = getClass().getGenericSuperclass();
        if ((r0 instanceof Class) == true) goto L7;
        Type r1 = b.a(((ParameterizedType) r0).getActualTypeArguments()[0]);
        this.c = r1;
        this.b = (Class<? super T>) b.b(r1);
        this.d = r1.hashCode();
        return;
    L7:
        throw new RuntimeException("Missing type parameter.");
    }

    private a(Type r2) {
        Type r3 = b.a((Type) com.bykv.vk.openvk.preload.a.b.a.a(r2));
        this.c = r3;
        this.b = (Class<? super T>) b.b(r3);
        this.d = r3.hashCode();
    }

    public static <T> a<T> a(Class<T> r1) {
        return new a(r1);
    }

    public static a<?> a(Type r1) {
        return new a(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof a) == true) goto L5;
        return false;
    L5:
        if (b.a(this.c, ((a) r2).c) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return b.c(this.c);
    }
}
