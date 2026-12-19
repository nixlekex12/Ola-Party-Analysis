package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {
    androidx.work.impl.utils.futures.a<ListenableWorker.a> mFuture;

    class a implements Runnable {
        final /* synthetic */ Worker a;

        a(Worker r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableWorker.a r0 = this.a.doWork();     // Catch: Throwable -> L4
            this.a.mFuture.o(r0);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            this.a.mFuture.p(th);
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(@NonNull Context r1, @NonNull WorkerParameters r2) {
        super(r1, r2);
    }

    @NonNull
    @WorkerThread
    public abstract ListenableWorker.a doWork();

    @Override // androidx.work.ListenableWorker
    @NonNull
    public final com.google.common.util.concurrent.m<ListenableWorker.a> startWork() {
        this.mFuture = androidx.work.impl.utils.futures.a.s();
        getBackgroundExecutor().execute(new a(this));
        return this.mFuture;
    }
}
