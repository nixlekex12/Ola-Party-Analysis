package com.yy.hiidostatis.inner.util;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j implements Runnable {
    final Object a;
    int b;
    long c;
    long d;

    public j() {
        this.a = new Object();
        this.b = 0;
    }

    public boolean a() {
        Object r0 = this.a;
        monitor-enter(r0);
        boolean r2 = true;
        if (this.b == 1) goto L8;
        r2 = false;
    L8:
        this.b = 3;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }
}
