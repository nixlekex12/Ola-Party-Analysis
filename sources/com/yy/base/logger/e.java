package com.yy.base.logger;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private ExecutorService a;

    private static class a {
        private static final e a = null;

        static {
            a = new e(null);
        }

        static /* bridge */ /* synthetic */ e a() {
            return a;
        }
    }

    private e() {
        this.a = Executors.newSingleThreadExecutor();
    }

    /* synthetic */ e(f r1) {
        this();
    }

    public static /* synthetic */ void a(com.yy.hago.xlog.b r0) {
        d(r0);
    }

    public static e c() {
        return a.a();
    }

    private static /* synthetic */ void d(com.yy.hago.xlog.b r1) {
        r1.a(true);
    }

    public void b(@NonNull final com.yy.hago.xlog.b r4) {
        com.yy.hago.xlog.g.r("KLogUtils", "LogHandlerThread start flush to KLog!!!", new Object[0]);
        Runnable r0 = new d(r4);
        ExecutorService r5 = this.a;
        if (r5 == null) goto L6;
        r5.execute(r0);
        return;
    }

    public void e(j r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ExecutorService r0 = this.a;
        if (r0 == null) goto L8;
        r0.execute(r2);
        return;
    }
}
