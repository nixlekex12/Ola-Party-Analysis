package com.yy.base.cache;

/* JADX INFO: loaded from: classes5.dex */
public class i<T> {
    public final h a;
    public final T b;
    public volatile long c;

    public i(h r3, T r4) {
        this.c = System.currentTimeMillis();
        this.a = r3;
        this.b = r4;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof i) == true) goto L7;
        return false;
    L7:
        return this.a.equals(((i) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
