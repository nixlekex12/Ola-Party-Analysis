package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;

/* JADX INFO: loaded from: classes.dex */
public final class d implements u {
    private final com.bykv.vk.openvk.preload.a.b.c a;

    public d(com.bykv.vk.openvk.preload.a.b.c r1) {
        this.a = r1;
    }

    static t<?> a(com.bykv.vk.openvk.preload.a.b.c r3, com.bykv.vk.openvk.preload.a.f r4, com.bykv.vk.openvk.preload.a.c.a<?> r5, com.bykv.vk.openvk.preload.a.a.b r6) {
        Object r7 = r3.a(com.bykv.vk.openvk.preload.a.c.a.a(r6.a())).a();
        if ((r7 instanceof t) == false) goto L6;
        t<?> r8 = (t) r7;
    L23:
        if (r8 != null) goto L25;
        return r8;
    L25:
        if (r6.b() == true) goto L27;
        return r8;
    L27:
        return r8.a();
    L6:
        if ((r7 instanceof u) == false) goto L8;
        r8 = ((u) r7).a(r4, r5);
        goto L23
    L8:
        boolean r0 = r7 instanceof q;
        if (r0 == false) goto L11;
    L15:
        com.bykv.vk.openvk.preload.a.j r1 = null;
        if (r0 == false) goto L18;
        q r2 = (q) r7;
    L20:
        if ((r7 instanceof com.bykv.vk.openvk.preload.a.j) == false) goto L22;
        r1 = (com.bykv.vk.openvk.preload.a.j) r7;
    L22:
        r8 = new l(r2, r1, r4, r5);
        goto L23
    L18:
        r2 = null;
        goto L20
    L11:
        if ((r7 instanceof com.bykv.vk.openvk.preload.a.j) == true) goto L15;
        throw new IllegalArgumentException("Invalid attempt to bind an instance of " + r7.getClass().getName() + " as a @JsonAdapter for " + r5.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
    }

    @Override // com.bykv.vk.openvk.preload.a.u
    public final <T> t<T> a(com.bykv.vk.openvk.preload.a.f r3, com.bykv.vk.openvk.preload.a.c.a<T> r4) {
        com.bykv.vk.openvk.preload.a.a.b r0 = (com.bykv.vk.openvk.preload.a.a.b) r4.b.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return (t<T>) a(this.a, r3, r4, r0);
    }
}
