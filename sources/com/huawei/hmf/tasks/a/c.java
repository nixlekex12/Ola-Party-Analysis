package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.CancellationToken;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends CancellationToken {
    public final List<Runnable> a;
    public final Object b;
    public boolean c;

    public c() {
        this.a = new ArrayList();
        this.b = new Object();
        this.c = false;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.c;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final CancellationToken register(Runnable r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.c == false) goto L7;
        r3.run();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return this;
    L7:
        this.a.add(r3);     // Catch: Throwable -> L10
        goto L8
    }
}
