package com.yy.hiidostatis.inner.implementation;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class g extends com.yy.hiidostatis.inner.implementation.a {
    private final c a;
    private ScheduledExecutorService b;
    private com.yy.mobile.perf.taskexecutor.b c;

    class a implements ThreadFactory {
        final /* synthetic */ String a;
        final /* synthetic */ g b;

        a(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor$1", "com.yy.hiidostatis.inner.implementation.TaskExecutor$1#newThread");
            r0.setName(com.yy.base.taskexecutor.hook.f.f(this.a, "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor$1"));
            return r0;
        }
    }

    class b implements ThreadFactory {
        final /* synthetic */ String a;
        final /* synthetic */ g b;

        b(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor$2", "com.yy.hiidostatis.inner.implementation.TaskExecutor$2#newThread");
            r0.setName(com.yy.base.taskexecutor.hook.f.f(this.a, "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor$2"));
            return r0;
        }
    }

    g(c r4, String r5, int r6) {
        if (com.yy.hiidostatis.api.a.a() == null) goto L12;
        if (r6 > 1) goto L7;
        com.yy.mobile.perf.taskexecutor.b r0 = com.yy.hiidostatis.api.a.a().a();     // Catch: Throwable -> L9
    L6:
        this.c = r0;     // Catch: Throwable -> L9
        goto L12
    L7:
        r0 = com.yy.hiidostatis.api.a.a();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    L12:
        if (this.c == null) goto L14;
    L18:
        this.a = r4;
        return;
    L14:
        if (r6 > 1) goto L16;
        ScheduledExecutorService r7 = com.yy.base.taskexecutor.hook.a.g(1, new a(this, r5), "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor", "com.yy.hiidostatis.inner.implementation.TaskExecutor#<init>");
    L17:
        this.b = r7;
        goto L18
    L16:
        r7 = com.yy.base.taskexecutor.hook.a.g(r6, new b(this, r5), "\u200bcom.yy.hiidostatis.inner.implementation.TaskExecutor", "com.yy.hiidostatis.inner.implementation.TaskExecutor#<init>");
        goto L17
    }
}
