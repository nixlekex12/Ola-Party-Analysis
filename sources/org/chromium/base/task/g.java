package org.chromium.base.task;

import android.view.Choreographer;
import java.util.HashMap;
import java.util.Map;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: classes10.dex */
class g implements j {
    private final Map<o, k> a;

    g() {
        this.a = new HashMap();
    }

    public static /* synthetic */ c b() {
        return e();
    }

    private synchronized c c() {
        monitor-enter(this);
        c r0 = (c) ThreadUtils.i(new f());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ c e() throws Exception {
        return new c(Choreographer.getInstance());
    }

    @Override // org.chromium.base.task.j
    public synchronized void a(o r3, Runnable r4, long r5) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (r3.a() == false) goto L6;
        d(r3).a(r4, r5);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        k r0 = this.a.get(r3);     // Catch: Throwable -> L12
        if (r0 != null) goto L9;
        r0 = d(r3);     // Catch: Throwable -> L12
        this.a.put(r3, r0);     // Catch: Throwable -> L12
    L9:
        r0.a(r4, r5);     // Catch: Throwable -> L12
        goto L10
    }

    public k d(o r2) {
        if (r2.f == false) goto L7;
        return c();
    L7:
        return new m(r2);
    }
}
