package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class p {
    private final Map<com.bumptech.glide.load.c, j<?>> a;
    private final Map<com.bumptech.glide.load.c, j<?>> b;

    p() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    private Map<com.bumptech.glide.load.c, j<?>> b(boolean r1) {
        if (r1 == false) goto L5;
        return this.b;
    L5:
        return this.a;
    }

    j<?> a(com.bumptech.glide.load.c r1, boolean r2) {
        return b(r2).get(r1);
    }

    void c(com.bumptech.glide.load.c r2, j<?> r3) {
        b(r3.p()).put(r2, r3);
    }

    void d(com.bumptech.glide.load.c r3, j<?> r4) {
        Map<com.bumptech.glide.load.c, j<?>> r0 = b(r4.p());
        if (r4.equals(r0.get(r3)) == false) goto L6;
        r0.remove(r3);
        return;
    }
}
