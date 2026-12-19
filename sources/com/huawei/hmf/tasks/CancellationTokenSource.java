package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.c;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class CancellationTokenSource {
    private c impl;

    public CancellationTokenSource() {
        this.impl = new c();
    }

    public void cancel() {
        c r0 = this.impl;
        if (r0.c == true) goto L16;
        Object r1 = r0.b;
        monitor-enter(r1);
        r0.c = true;     // Catch: Throwable -> L13
        Iterator<Runnable> r2 = r0.a.iterator();     // Catch: Throwable -> L13
    L9:
        if (r2.hasNext() == false) goto L11;
        r2.next().run();     // Catch: Throwable -> L13
        goto L9
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public CancellationToken getToken() {
        return this.impl;
    }
}
