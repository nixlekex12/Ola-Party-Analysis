package com.tp.common.util;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class AsyncTasks {
    public static Executor a;
    public static Handler b;

    public class a implements Runnable {
        public final /* synthetic */ AsyncTask a;
        public final /* synthetic */ Object[] b;

        public a(AsyncTask r1, Object[] r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.executeOnExecutor(AsyncTasks.a, this.b);
        }
    }

    static {
        a = AsyncTask.THREAD_POOL_EXECUTOR;
        b = new Handler(Looper.getMainLooper());
    }

    public AsyncTasks() {
    }

    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> r2, P... r3) {
        Preconditions.checkNotNull(r2, "Unable to execute null AsyncTask.");
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        r2.executeOnExecutor(a, r3);
        return;
    L5:
        InnerLog.v("Posting AsyncTask to main thread for execution.");
        b.post(new a(r2, r3));
    }

    public static void setExecutor(Executor r0) {
        a = r0;
    }
}
