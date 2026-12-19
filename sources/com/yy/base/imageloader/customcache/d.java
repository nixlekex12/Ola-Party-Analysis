package com.yy.base.imageloader.customcache;

import com.bumptech.glide.load.engine.cache.h;
import com.bumptech.glide.load.engine.t;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class d extends h {
    private static boolean f;

    static {
        if (g.a == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        f = r0;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        r0 = true;
        goto L8
    }

    public d(int r3) {
        super(r3);
    }

    @Override // com.bumptech.glide.load.engine.cache.h, com.bumptech.glide.load.engine.cache.i
    public t<?> b(com.bumptech.glide.load.c r2, t<?> r3) {
        boolean r0 = f;
        return (t) super.m(r2, r3);
    L5:
        e = move-exception;
        m.e("YYLruResourceCache", e);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.h, com.bumptech.glide.load.engine.cache.i
    public void c(int r5) {
        m.l("YYLruResourceCache", "trimMemory, level=" + r5, new Object[0]);
        if (r5 < 40) goto L5;
        super.c(r5);
        return;
    L5:
        super.o(i() / 2);
    }

    @Override // com.bumptech.glide.load.engine.cache.h, com.bumptech.glide.load.engine.cache.i
    public t<?> d(com.bumptech.glide.load.c r2) {
        if (f == false) goto L7;
        if (r2 == null) goto L7;
        m.o();
    L7:
        return (t) super.n(r2);
    }

    @Override // com.bumptech.glide.util.h
    public /* bridge */ /* synthetic */ t<?> h(com.bumptech.glide.load.c r1) {
        return t(r1);
    }

    @Override // com.bumptech.glide.util.h
    public /* bridge */ /* synthetic */ t<?> m(com.bumptech.glide.load.c r1, t<?> r2) {
        return b(r1, r2);
    }

    public t<?> t(com.bumptech.glide.load.c r1) {
        return (t) super.h(r1);
    }
}
