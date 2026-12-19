package com.tradplus.ads.common.util;

import android.os.AsyncTask;
import com.tradplus.ads.common.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class AsyncTasks {
    private static Executor sExecutor;

    static {
        init();
    }

    public AsyncTasks() {
    }

    private static void init() {
        sExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> r1, P... r2) {
        Preconditions.checkNotNull(r1, "Unable to execute null AsyncTask.");
        Preconditions.checkUiThread("AsyncTask must be executed on the main thread");
        r1.executeOnExecutor(sExecutor, r2);
    }

    public static void setExecutor(Executor r0) {
        sExecutor = r0;
    }
}
