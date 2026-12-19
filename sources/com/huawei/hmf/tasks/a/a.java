package com.huawei.hmf.tasks.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static final int a = 0;
    static final int b = 0;
    private static final a c = null;
    private static final int e = 0;
    private final Executor d;

    /* JADX INFO: renamed from: com.huawei.hmf.tasks.a.a$a, reason: collision with other inner class name */
    static class ExecutorC0531a implements Executor {
        private ExecutorC0531a() {
        }

        /* synthetic */ ExecutorC0531a(byte r1) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable r3) {
            new Handler(Looper.getMainLooper()).post(r3);
        }
    }

    static {
        c = new a();
        int r0 = Runtime.getRuntime().availableProcessors();
        e = r0;
        a = r0 + 1;
        b = (r0 * 2) + 1;
    }

    public a() {
        this.d = new ExecutorC0531a(0);
    }

    public static ExecutorService a() {
        com.yy.base.taskexecutor.hook.g r9 = new com.yy.base.taskexecutor.hook.g(a, b, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.huawei.hmf.tasks.a.a", "com.huawei.hmf.tasks.a.a#a");
        r9.allowCoreThreadTimeOut(true);
        return r9;
    }

    public static Executor b() {
        return c.d;
    }
}
