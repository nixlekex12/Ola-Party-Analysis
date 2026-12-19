package com.yy.base.cache.lru;

import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class b<K, V> {
    public final K a;
    public final V b;
    public b<K, V> c;
    public b<K, V> d;
    public final int e;
    public final AtomicInteger f;
    public boolean g;

    public b(K r3, V r4, int r5) {
        this.f = new AtomicInteger(1);
        this.g = false;
        this.a = r3;
        this.b = r4;
        this.e = r5;
    }

    public void a() {
    L2:
        int r0 = this.f.get();
        if (r0 < 0) goto L7;
        AtomicInteger r2 = this.f;
        if (r2.compareAndSet(r0, r0 + 1) == false) goto L2;
        return;
    }

    public void b(int r2) {
        this.f.set(r2);
    }

    @NonNull
    public String toString() {
        return "LruNode@" + hashCode() + "[key:" + this.a + ", value:" + this.b + ", visitCount:" + this.f.get() + ", size:" + this.e + ", isColdNode:" + this.g + "]";
    }
}
