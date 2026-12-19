package com.yy.mobile.framework.revenuesdk.baseapi.utils;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e<T> {
    private T a;

    public e() {
    }

    protected abstract T a();

    public final T b() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        this.a = a();     // Catch: Throwable -> L9
    L6:
        T r0 = this.a;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return r0;
    }
}
