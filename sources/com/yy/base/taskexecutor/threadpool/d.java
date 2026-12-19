package com.yy.base.taskexecutor.threadpool;

import android.os.Process;
import android.util.Log;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class d implements ThreadFactory {
    private final AtomicInteger a;
    private final String b;
    private final int c;
    private final ThreadFactory d;
    private final ThreadGroup e;

    public d(String r3) {
        this(null, r3, 10);
    }

    public d(String r2, int r3) {
        this(null, r2, r3);
    }

    public d(ThreadFactory r2, String r3) {
        this(r2, r3, 10);
    }

    public d(ThreadFactory r3, String r4, int r5) {
        this.a = new AtomicInteger(1);
        this.d = r3;
        this.b = r4;
        this.c = r5;
        SecurityManager r6 = System.getSecurityManager();
        if (r6 == null) goto L5;
        ThreadGroup r7 = r6.getThreadGroup();
    L6:
        this.e = r7;
        return;
    L5:
        r7 = Thread.currentThread().getThreadGroup();
        goto L6
    }

    public static /* synthetic */ void a(d r0, Runnable r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(Runnable r4) {
        Process.setThreadPriority(this.c);     // Catch: Throwable -> L4
    L6:
        r4.run();
        return;
    L4:
        th = move-exception;
        Log.e("NamedThreadFactory", "setThreadPriority threw caught throwable", th);
        goto L6
    }

    public static ThreadFactory c(String r1) {
        return new d(r1);
    }

    public static ThreadFactory d(ThreadFactory r1, String r2) {
        return new d(r1, r2);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable r9) {
        ThreadFactory r0 = this.d;
        if (r0 != null) goto L9;
        b r10 = new b(this.e, new c(this, r9), this.b + "#" + this.a.getAndIncrement(), 0, this.b);
        if (r10.isDaemon() == false) goto L7;
        r10.setDaemon(false);
    L7:
        return r10;
    L9:
        return com.yy.base.taskexecutor.hook.f.h(r0.newThread(r9), this.b);
    }
}
