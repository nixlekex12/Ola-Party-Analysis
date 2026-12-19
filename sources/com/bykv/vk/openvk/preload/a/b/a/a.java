package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends t<Object> {
    public static final u a = null;
    private final Class<E> b;
    private final t<E> c;

    static {
        a = new AnonymousClass1();
    }

    public a(com.bykv.vk.openvk.preload.a.f r2, t<E> r3, Class<E> r4) {
        this.c = new m(r2, r3, r4);
        this.b = r4;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final Object a(com.bykv.vk.openvk.preload.a.d.a r5) throws IOException {
        if (r5.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L6;
        r5.k();
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        r5.a();
    L8:
        if (r5.e() == false) goto L10;
        r0.add(this.c.a(r5));
        goto L8
    L10:
        r5.b();
        int r6 = r0.size();
        Object r1 = Array.newInstance(this.b, r6);
        int r2 = 0;
    L11:
        if (r2 >= r6) goto L13;
        Array.set(r1, r2, r0.get(r2));
        r2 = r2 + 1;
        goto L11
    L13:
        return r1;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final void a(com.bykv.vk.openvk.preload.a.d.c r5, Object r6) throws IOException {
        if (r6 != null) goto L5;
        r5.e();
        return;
    L5:
        r5.a();
        int r0 = 0;
        int r1 = Array.getLength(r6);
    L6:
        if (r0 >= r1) goto L8;
        Object r2 = Array.get(r6, r0);
        this.c.a(r5, (E) r2);
        r0 = r0 + 1;
        goto L6
    L8:
        r5.b();
    }
}
