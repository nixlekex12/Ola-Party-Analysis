package com.opensource.svgaplayer.recycle;

import com.opensource.svgaplayer.recycle.k;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
abstract class c<T extends k> {
    private final Queue<T> a;

    c() {
        this.a = com.opensource.svgaplayer.utils.g.b(20);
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
