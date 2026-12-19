package com.huawei.hms.hatool;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class o0 {
    public static o0 b;
    public static o0 c;
    public static o0 d;
    public ThreadPoolExecutor a;

    public static class a implements Runnable {
        public Runnable a;

        public a(Runnable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable r0 = this.a;
            if (r0 == null) goto L10;
            r0.run();     // Catch: Exception -> L6
            return;
        L6:
            y.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
            return;
        }
    }

    public static class b implements ThreadFactory {
        public static final AtomicInteger d = null;
        public final ThreadGroup a;
        public final AtomicInteger b;
        public final String c;

        static {
            d = new AtomicInteger(1);
        }

        public b() {
            this.b = new AtomicInteger(1);
            SecurityManager r0 = System.getSecurityManager();
            if (r0 == null) goto L5;
            ThreadGroup r1 = r0.getThreadGroup();
        L6:
            this.a = r1;
            this.c = "FormalHASDK-base-" + d.getAndIncrement();
            return;
        L5:
            r1 = Thread.currentThread().getThreadGroup();
            goto L6
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            return new com.yy.base.taskexecutor.hook.f(this.a, r10, this.c + this.b.getAndIncrement(), 0, "\u200bcom.huawei.hms.hatool.o0$b", "com.huawei.hms.hatool.o0$b#newThread");
        }
    }

    static {
        new o0();
        new o0();
        b = new o0();
        c = new o0();
        d = new o0();
    }

    public o0() {
        LinkedBlockingQueue r6 = new LinkedBlockingQueue(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        this.a = new com.yy.base.taskexecutor.hook.g(0, 1, 60000, TimeUnit.MILLISECONDS, r6, new b(), "\u200bcom.huawei.hms.hatool.o0", "com.huawei.hms.hatool.o0#<init>");
    }

    public static o0 a() {
        return d;
    }

    public static o0 b() {
        return c;
    }

    public static o0 c() {
        return b;
    }

    public void a(n0 r3) {
        this.a.execute(new a(r3));     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        y.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
    }
}
