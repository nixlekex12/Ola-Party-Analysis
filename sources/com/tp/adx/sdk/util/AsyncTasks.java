package com.tp.adx.sdk.util;

import android.os.AsyncTask;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class AsyncTasks {
    public static Executor a;

    static {
        a = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public AsyncTasks() {
    }

    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> r1, P... r2) {
        Preconditions.checkNotNull(r1, "Unable to execute null AsyncTask.");
        Preconditions.checkUiThread("AsyncTask must be executed on the main thread");
        r1.executeOnExecutor(a, r2);
    }

    public static void setExecutor(Executor r0) {
        a = r0;
    }
}
