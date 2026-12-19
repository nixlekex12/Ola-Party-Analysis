package com.ycloud.toolbox.thread;

import android.os.Environment;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final String a = null;
    private static Map<String, ScheduledExecutorService> b;
    private static AtomicReference<Executor> c;
    private static AtomicReference<Executor> d;

    /* JADX INFO: renamed from: com.ycloud.toolbox.thread.a$a, reason: collision with other inner class name */
    static class ThreadFactoryC0719a implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        ThreadFactoryC0719a() {
            this.b = new AtomicInteger(1);
            this.a = Thread.currentThread().getThreadGroup();
            this.c = "ymrsdk_pool-t";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            f r8 = new f(this.a, r10, this.c + this.b.getAndIncrement(), 0, "\u200bcom.ycloud.toolbox.thread.ExecutorUtils$DefaultThreadFactory", "com.ycloud.toolbox.thread.ExecutorUtils$DefaultThreadFactory#newThread");
            if (r8.isDaemon() == false) goto L6;
            r8.setDaemon(false);
        L6:
            if (r8.getPriority() == 5) goto L8;
            r8.setPriority(5);
        L8:
            return r8;
        }
    }

    static {
        a = Environment.getExternalStorageDirectory().getPath() + File.separator + "yysdklog";
        b = new HashMap();
        c = new AtomicReference(null);
        d = new AtomicReference(null);
    }

    public a() {
    }

    public static Executor a(String r13) {
        Executor r0 = c.get();
        if (r0 == null) goto L7;
        c.l("[ymrsdk]", "ExecutorUtil basesdk getBackgroundExecutor:" + r13);
        return r0;
    L7:
        if (d.get() == null) goto L9;
    L18:
        c.l("[ymrsdk]", "myExecutorUtil getBackgroundExecutor:" + r13);
        return d.get();
    L9:
        monitor-enter(a.class);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (d.get() != null) goto L13;
        d.set(new g(0, 8, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0719a(), "\u200bcom.ycloud.toolbox.thread.ExecutorUtils", "com.ycloud.toolbox.thread.ExecutorUtils#getBackgroundExecutor"));     // Catch: Throwable -> L15
    L13:
        monitor-exit(a.class);     // Catch: Throwable -> L15
        goto L18
    }
}
