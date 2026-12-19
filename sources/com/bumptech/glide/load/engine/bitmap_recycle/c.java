package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class c<T extends l> {
    private final Queue<T> a;

    c() {
        this.a = com.bumptech.glide.util.m.g(20);
    }

    abstract T a();

    T b() {
        T r0 = this.a.poll();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return (T) a();
    }

    public void c(T r3) {
        if (this.a.size() >= 20) goto L6;
        this.a.offer(r3);
        return;
    }
}
