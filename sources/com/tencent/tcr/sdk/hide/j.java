package com.tencent.tcr.sdk.hide;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    public static final ScheduledExecutorService a = null;
    public static final ScheduledExecutorService b = null;

    public static class a implements ThreadFactory {
        public final ThreadGroup a;
        public final AtomicInteger b;
        public final String c;

        public a(String r3) {
            this.b = new AtomicInteger(1);
            SecurityManager r0 = System.getSecurityManager();
            if (r0 == null) goto L5;
            ThreadGroup r1 = r0.getThreadGroup();
        L6:
            this.a = r1;
            this.c = r3;
            return;
        L5:
            r1 = Thread.currentThread().getThreadGroup();
            goto L6
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            com.yy.base.taskexecutor.hook.f r8 = new com.yy.base.taskexecutor.hook.f(this.a, r10, this.c + "-thread-" + this.b.getAndIncrement(), 0, "\u200bcom.tencent.tcr.sdk.hide.j$a", "com.tencent.tcr.sdk.hide.j$a#newThread");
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
        a = com.yy.base.taskexecutor.hook.a.g(1, new a("ThreadManager-IO"), "\u200bcom.tencent.tcr.sdk.hide.j", "com.tencent.tcr.sdk.hide.j#<clinit>");
        b = com.yy.base.taskexecutor.hook.a.g(1, new a("ThreadManager-CPU"), "\u200bcom.tencent.tcr.sdk.hide.j", "com.tencent.tcr.sdk.hide.j#<clinit>");
    }
}
