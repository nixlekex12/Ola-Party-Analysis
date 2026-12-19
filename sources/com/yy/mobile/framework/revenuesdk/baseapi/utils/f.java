package com.yy.mobile.framework.revenuesdk.baseapi.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private static volatile f d;
    private Executor a;
    private c b;
    private Executor c;

    static /* synthetic */ class a {
    }

    private static class b implements c {
        private final Handler a;

        private b() {
            this.a = new Handler(Looper.getMainLooper());
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.utils.f.c
        public void W(Runnable r2) {
            this.a.removeCallbacks(r2);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r2) {
            this.a.post(r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.utils.f.c
        public void u(Runnable r2, long r3) {
            this.a.postDelayed(r2, r3);
        }
    }

    public interface c extends Executor {
        void W(Runnable r1);

        void u(Runnable r1, long r2);
    }

    public f() {
        this(com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.mobile.framework.revenuesdk.baseapi.utils.ThreadPool", "com.yy.mobile.framework.revenuesdk.baseapi.utils.ThreadPool#<init>"), com.yy.base.taskexecutor.hook.a.f(3, "\u200bcom.yy.mobile.framework.revenuesdk.baseapi.utils.ThreadPool", "com.yy.mobile.framework.revenuesdk.baseapi.utils.ThreadPool#<init>"), new b(null));
    }

    public f(Executor r1, c r2) {
        this.a = r1;
        this.c = r1;
        this.b = r2;
    }

    public f(ExecutorService r1, ScheduledExecutorService r2, c r3) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
    }

    public static f b() {
        if (d != null) goto L15;
        monitor-enter(f.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new f();     // Catch: Throwable -> L11
    L9:
        monitor-exit(f.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    public static void e(Executor r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("ThreadPool", "set outer threadpool");
        monitor-enter(f.class);
        d = new f(r4, new b(null));     // Catch: Throwable -> L9
        monitor-exit(f.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public Executor a() {
        return this.a;
    }

    public c c() {
        return this.b;
    }

    public Executor d() {
        return this.c;
    }
}
