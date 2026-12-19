package com.yy.hiyo.home.base.startup;

import android.app.Application;
import android.os.AsyncTask;
import android.util.Log;
import com.yy.base.taskexecutor.p;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    private static volatile p a;

    class a extends AsyncTask {
        a() {
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object[] r1) {
            return null;
        }
    }

    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r2) {
            d.a().execute(r2);
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.o();
            return;
        }
    }

    static /* synthetic */ p a() {
        return a;
    }

    private static void b() {
        a r0 = new a();
        if (a != null) goto L6;
        a = new p(15, "AsyncTask");
    L6:
        if (com.yy.base.taskexecutor.util.b.b(r0, "setDefaultExecutor", new Class[]{Executor.class}, new Object[]{new b()}) == null) goto L13;
        Executor r1 = AsyncTask.THREAD_POOL_EXECUTOR;
        if ((r1 instanceof ThreadPoolExecutor) == false) goto L13;
        ((ThreadPoolExecutor) r1).setCorePoolSize(1);     // Catch: Throwable -> L11
        ((ThreadPoolExecutor) AsyncTask.THREAD_POOL_EXECUTOR).setMaximumPoolSize(2);     // Catch: Throwable -> L11
        com.yy.base.logger.m.l("ExecutorAdapter AsyncTask", "success!", new Object[0]);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        Log.e("ExecutorAdapter", "initAsyncTaskExecutor", th);
        return;
    L13:
        com.yy.base.logger.m.d("ExecutorAdapter AsyncTask", "failed!", new Object[0]);
    }

    public static void c(Application r0) {
        b();
    }
}
