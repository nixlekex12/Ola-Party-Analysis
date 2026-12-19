package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class o {
    private final Executor a;

    public o(Executor r2) {
        if (r2 == null) goto L7;
        this.a = r2;
        return;
    L7:
        throw new IllegalStateException("Executor must not be null");
    }

    public Executor a() {
        return this.a;
    }

    public abstract void b(int r1, long r2, int r4);
}
