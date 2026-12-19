package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.t;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
final class m<T> extends t<T> {
    private final com.bykv.vk.openvk.preload.a.f a;
    private final t<T> b;
    private final Type c;

    m(com.bykv.vk.openvk.preload.a.f r1, t<T> r2, Type r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final T a(com.bykv.vk.openvk.preload.a.d.a r2) throws IOException {
        return this.b.a(r2);
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final void a(com.bykv.vk.openvk.preload.a.d.c r4, T r5) throws IOException {
        t<T> r0 = this.b;
        Type r1 = this.c;
        if (r5 == null) goto L12;
        if (r1 != Object.class) goto L7;
    L10:
        r1 = r5.getClass();
        goto L12
    L7:
        if ((r1 instanceof TypeVariable) == true) goto L10;
        if ((r1 instanceof Class) == true) goto L10;
    L12:
        if (r1 == this.c) goto L18;
        r0 = this.a.a(com.bykv.vk.openvk.preload.a.c.a.a(r1));
        if ((r0 instanceof i.a) == false) goto L18;
        t<T> r2 = this.b;
        if ((r2 instanceof i.a) == true) goto L18;
        r0 = r2;
    L18:
        r0.a(r4, r5);
    }
}
