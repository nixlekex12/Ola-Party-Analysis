package io.objectbox.internal;

import com.yy.base.taskexecutor.hook.f;
import io.objectbox.BoxStore;
import io.objectbox.annotation.apihint.Internal;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class d extends ThreadPoolExecutor {
    private final BoxStore a;

    static class a implements ThreadFactory {
        private static final AtomicInteger d = null;
        private final ThreadGroup a;
        private final String b;
        private final AtomicInteger c;

        static {
            d = new AtomicInteger();
        }

        a() {
            this.b = "ObjectBox-" + d.incrementAndGet() + "-Thread-";
            this.c = new AtomicInteger();
            SecurityManager r0 = System.getSecurityManager();
            if (r0 == null) goto L5;
            ThreadGroup r1 = r0.getThreadGroup();
        L6:
            this.a = r1;
            return;
        L5:
            r1 = Thread.currentThread().getThreadGroup();
            goto L6
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r9) {
            f r0 = new f(this.a, r9, this.b + this.c.incrementAndGet(), "\u200bio.objectbox.internal.ObjectBoxThreadPool$ObjectBoxThreadFactory", "io.objectbox.internal.ObjectBoxThreadPool$ObjectBoxThreadFactory#newThread");
            if (r0.getPriority() == 5) goto L6;
            r0.setPriority(5);
        L6:
            if (r0.isDaemon() == false) goto L8;
            r0.setDaemon(false);
        L8:
            return r0;
        }
    }

    public d(BoxStore r9) {
        super(0, 20, 20, TimeUnit.SECONDS, new SynchronousQueue(), com.yy.base.taskexecutor.threadpool.d.d(new a(), "\u200bio.objectbox.internal.ObjectBoxThreadPool"));
        this.a = r9;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r1, Throwable r2) {
        super.afterExecute(r1, r2);
        this.a.k();
    }
}
