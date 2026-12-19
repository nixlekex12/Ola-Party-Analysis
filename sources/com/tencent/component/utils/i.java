package com.tencent.component.utils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T, P> {
    private volatile T a;

    public i() {
    }

    protected abstract T a(P r1);

    public final T b(P r2) {
        if (this.a != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L8;
        this.a = a(r2);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.a;
    }
}
