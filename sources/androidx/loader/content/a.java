package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends c<D> {
    volatile a<D>.RunnableC0070a mCancellingTask;
    private final Executor mExecutor;
    Handler mHandler;
    long mLastLoadCompleteTime;
    volatile a<D>.RunnableC0070a mTask;
    long mUpdateThrottle;

    /* JADX INFO: renamed from: androidx.loader.content.a$a, reason: collision with other inner class name */
    final class RunnableC0070a extends ModernAsyncTask<Void, Void, D> implements Runnable {
        private final CountDownLatch l;
        boolean m;
        final /* synthetic */ a n;

        RunnableC0070a(a r2) {
            this.n = r2;
            this.l = new CountDownLatch(1);
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected /* bridge */ /* synthetic */ Object b(Void[] r1) {
            return n(r1);
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void h(D r2) {
            this.n.dispatchOnCancelled(this, r2);     // Catch: Throwable -> L5
            this.l.countDown();
            return;
        L5:
            th = move-exception;
            this.l.countDown();
            throw th;
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void i(D r2) {
            this.n.dispatchOnLoadComplete(this, r2);     // Catch: Throwable -> L5
            this.l.countDown();
            return;
        L5:
            th = move-exception;
            this.l.countDown();
            throw th;
        }

        protected D n(Void... r2) {
            return (D) this.n.onLoadInBackground();
        L4:
            e = move-exception;
            if (f() == false) goto L9;
            return null;
        L9:
            throw e;
        }

        public void o() {
            this.l.await();     // Catch: InterruptedException -> L4
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m = false;
            this.n.executePendingTask();
        }
    }

    public a(@NonNull Context r2) {
        this(r2, ModernAsyncTask.i);
    }

    private a(@NonNull Context r3, @NonNull Executor r4) {
        super(r3);
        this.mLastLoadCompleteTime = -10000;
        this.mExecutor = r4;
    }

    public void cancelLoadInBackground() {
    }

    void dispatchOnCancelled(a<D>.RunnableC0070a r1, D r2) {
        onCanceled(r2);
        if (this.mCancellingTask != r1) goto L6;
        rollbackContentChanged();
        this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
        this.mCancellingTask = null;
        deliverCancellation();
        executePendingTask();
        return;
    }

    void dispatchOnLoadComplete(a<D>.RunnableC0070a r3, D r4) {
        if (this.mTask == r3) goto L6;
        dispatchOnCancelled(r3, r4);
        return;
    L6:
        if (isAbandoned() == false) goto L8;
        onCanceled(r4);
        return;
    L8:
        commitContentChanged();
        this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
        this.mTask = null;
        deliverResult(r4);
    }

    @Override // androidx.loader.content.c
    @Deprecated
    public void dump(String r5, FileDescriptor r6, PrintWriter r7, String[] r8) {
        super.dump(r5, r6, r7, r8);
        if (this.mTask == null) goto L6;
        r7.print(r5);
        r7.print("mTask=");
        r7.print(this.mTask);
        r7.print(" waiting=");
        r7.println(this.mTask.m);
    L6:
        if (this.mCancellingTask == null) goto L9;
        r7.print(r5);
        r7.print("mCancellingTask=");
        r7.print(this.mCancellingTask);
        r7.print(" waiting=");
        r7.println(this.mCancellingTask.m);
    L9:
        if (this.mUpdateThrottle == 0) goto L12;
        r7.print(r5);
        r7.print("mUpdateThrottle=");
        i.c(this.mUpdateThrottle, r7);
        r7.print(" mLastLoadCompleteTime=");
        i.b(this.mLastLoadCompleteTime, SystemClock.uptimeMillis(), r7);
        r7.println();
        return;
    }

    void executePendingTask() {
        if (this.mCancellingTask == null) goto L5;
        return;
    L5:
        if (this.mTask != null) goto L7;
        return;
    L7:
        if (this.mTask.m == false) goto L10;
        this.mTask.m = false;
        this.mHandler.removeCallbacks(this.mTask);
    L10:
        if (this.mUpdateThrottle > 0) goto L12;
    L15:
        this.mTask.c(this.mExecutor, null);
        return;
    L12:
        if (SystemClock.uptimeMillis() >= (this.mLastLoadCompleteTime + this.mUpdateThrottle)) goto L15;
        this.mTask.m = true;
        this.mHandler.postAtTime(this.mTask, this.mLastLoadCompleteTime + this.mUpdateThrottle);
    }

    public boolean isLoadInBackgroundCanceled() {
        if (this.mCancellingTask == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public abstract D loadInBackground();

    @Override // androidx.loader.content.c
    protected boolean onCancelLoad() {
        if (this.mTask != null) goto L5;
        return false;
    L5:
        if (this.mStarted == true) goto L8;
        this.mContentChanged = true;
    L8:
        if (this.mCancellingTask == null) goto L15;
        if (this.mTask.m == false) goto L12;
        this.mTask.m = false;
        this.mHandler.removeCallbacks(this.mTask);
    L12:
        this.mTask = null;
        return false;
    L15:
        if (this.mTask.m == false) goto L18;
        this.mTask.m = false;
        this.mHandler.removeCallbacks(this.mTask);
        this.mTask = null;
        return false;
    L18:
        boolean r0 = this.mTask.a(false);
        if (r0 == false) goto L21;
        this.mCancellingTask = this.mTask;
        cancelLoadInBackground();
    L21:
        this.mTask = null;
        return r0;
    }

    public void onCanceled(@Nullable D r1) {
    }

    @Override // androidx.loader.content.c
    protected void onForceLoad() {
        super.onForceLoad();
        cancelLoad();
        this.mTask = new RunnableC0070a(this);
        executePendingTask();
    }

    @Nullable
    protected D onLoadInBackground() {
        return loadInBackground();
    }

    public void setUpdateThrottle(long r4) {
        this.mUpdateThrottle = r4;
        if (r4 == 0) goto L6;
        this.mHandler = new Handler();
        return;
    }

    @RestrictTo
    public void waitForLoader() {
        a<D>.RunnableC0070a r0 = this.mTask;
        if (r0 == null) goto L6;
        r0.o();
        return;
    }
}
