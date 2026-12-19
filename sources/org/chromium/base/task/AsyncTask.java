package org.chromium.base.task;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AsyncTask<Result> {
    public static final Executor a = null;
    public static final Executor b = null;
    private static final b c = null;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
    }

    class a extends FutureTask<Result> {
        Class a() {
            throw null;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            AsyncTask.c(null, get());     // Catch: CancellationException -> L5 ExecutionException -> L6 InterruptedException -> L9
        L15:
            return;
        L9:
            e = move-exception;
            org.chromium.base.h.g("AsyncTask", e.toString(), new Object[0]);
            return;
        L5:
            AsyncTask.c(null, null);
            return;
        L6:
            e = move-exception;
            throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            TraceEvent r0 = TraceEvent.i("AsyncTask.run: " + AsyncTask.b(null).a());
            super.run();     // Catch: Throwable -> L7
            if (r0 == null) goto L18;
            r0.close();
            return;
        L18:
            return;
        L7:
            th = move-exception;
            if (r0 != null) goto L16;
        L13:
            throw th;
        L16:
            r0.close();     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            th.addSuppressed(th);
            goto L13
        }
    }

    private static class b implements RejectedExecutionHandler {
        private b() {
        }

        /* synthetic */ b(org.chromium.base.task.b r1) {
            this();
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r1, ThreadPoolExecutor r2) {
            AsyncTask.a.execute(r1);
        }
    }

    static {
        a = new org.chromium.base.task.a();
        b = new i();
        c = new b(null);
    }

    public static /* synthetic */ void a(Runnable r0) {
        d(r0);
    }

    static /* synthetic */ a b(AsyncTask r0) {
        throw null;
    }

    static /* synthetic */ void c(AsyncTask r0, Object r1) {
        throw null;
    }

    private static /* synthetic */ void d(Runnable r1) {
        PostTask.e(o.h, r1);
    }
}
