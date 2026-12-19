package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class EnhancedIntentService extends Service {
    private Binder binder;

    @VisibleForTesting
    final ExecutorService executor;
    private int lastStartId;
    private final Object lock;
    private int runningTasks;

    public EnhancedIntentService() {
        this.executor = FcmExecutors.newIntentHandleExecutor();
        this.lock = new Object();
        this.runningTasks = 0;
    }

    public static /* synthetic */ void a(EnhancedIntentService r0, Intent r1, Task r2) {
        r0.lambda$onStartCommand$1(r1, r2);
    }

    static /* synthetic */ Task access$000(EnhancedIntentService r0, Intent r1) {
        return r0.processIntent(r1);
    }

    public static /* synthetic */ void b(EnhancedIntentService r0, Intent r1, TaskCompletionSource r2) {
        r0.lambda$processIntent$0(r1, r2);
    }

    private void finishTask(Intent r2) {
        if (r2 == null) goto L4;
        WakeLockHolder.completeWakefulIntent(r2);
    L4:
        Object r3 = this.lock;
        monitor-enter(r3);
        int r0 = this.runningTasks - 1;     // Catch: Throwable -> L11
        this.runningTasks = r0;     // Catch: Throwable -> L11
        if (r0 != 0) goto L9;
        stopSelfResultHook(this.lastStartId);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onStartCommand$1(Intent r1, Task r2) {
        finishTask(r1);
    }

    private /* synthetic */ void lambda$processIntent$0(Intent r2, TaskCompletionSource r3) {
        handleIntent(r2);     // Catch: Throwable -> L6
        r3.setResult(null);
        return;
    L6:
        th = move-exception;
        r3.setResult(null);
        throw th;
    }

    @MainThread
    private Task<Void> processIntent(final Intent r4) {
        if (handleIntentOnMainThread(r4) == true) goto L5;
        final TaskCompletionSource r0 = new TaskCompletionSource();
        this.executor.execute(new a(this, r4, r0));
        return r0.getTask();
    L5:
        return Tasks.forResult(null);
    }

    protected Intent getStartCommandIntent(Intent r1) {
        return r1;
    }

    public abstract void handleIntent(Intent r1);

    public boolean handleIntentOnMainThread(Intent r1) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent r2) {
        monitor-enter(this);
        Log.isLoggable("EnhancedIntentService", 3);     // Catch: Throwable -> L9
        if (this.binder != null) goto L6;
        this.binder = new WithinAppServiceBinder(new AnonymousClass1(this));     // Catch: Throwable -> L9
    L6:
        Binder r3 = this.binder;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent r2, int r3, int r4) {
        Object r5 = this.lock;
        monitor-enter(r5);
        this.lastStartId = r4;     // Catch: Throwable -> L16
        this.runningTasks++;     // Catch: Throwable -> L16
        monitor-exit(r5);     // Catch: Throwable -> L16
        Intent r6 = getStartCommandIntent(r2);
        if (r6 != null) goto L10;
        finishTask(r2);
        return 2;
    L10:
        Task<Void> r7 = processIntent(r6);
        if (r7.isComplete() == false) goto L14;
        finishTask(r2);
        return 2;
    L14:
        r7.addOnCompleteListener(new androidx.privacysandbox.ads.adservices.adid.c(), new b(this, r2));
        return 3;
    L16:
        th = move-exception;
        throw th;
    }

    boolean stopSelfResultHook(int r1) {
        return stopSelfResult(r1);
    }
}
