package io.objectbox.reactive;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class e<T> implements d {
    private volatile boolean a;
    private b<T> b;
    private Object c;
    private a<T> d;

    e(b<T> r1, @Nullable Object r2, a<T> r3) {
        this.b = r1;
        this.c = r2;
        this.d = r3;
    }

    @Override // io.objectbox.reactive.d
    public synchronized void cancel() {
        monitor-enter(this);
        this.a = true;     // Catch: Throwable -> L9
        b<T> r0 = this.b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(this.d, this.c);     // Catch: Throwable -> L9
        this.b = null;     // Catch: Throwable -> L9
        this.d = null;     // Catch: Throwable -> L9
        this.c = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // io.objectbox.reactive.d
    public boolean isCanceled() {
        return this.a;
    }
}
