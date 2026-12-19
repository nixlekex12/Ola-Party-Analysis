package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class WithinAppServiceConnection implements ServiceConnection {

    @Nullable
    private WithinAppServiceBinder binder;

    @GuardedBy
    private boolean connectionInProgress;
    private final Intent connectionIntent;
    private final Context context;
    private final Queue<BindRequest> intentQueue;
    private final ScheduledExecutorService scheduledExecutorService;

    static class BindRequest {
        final Intent intent;
        private final TaskCompletionSource<Void> taskCompletionSource;

        BindRequest(Intent r2) {
            this.taskCompletionSource = new TaskCompletionSource();
            this.intent = r2;
        }

        public static /* synthetic */ void a(BindRequest r0) {
            r0.lambda$arrangeTimeout$0();
        }

        public static /* synthetic */ void b(ScheduledFuture r0, Task r1) {
            lambda$arrangeTimeout$1(r0, r1);
        }

        private /* synthetic */ void lambda$arrangeTimeout$0() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.intent.getAction() + " Releasing WakeLock.");
            finish();
        }

        private static /* synthetic */ void lambda$arrangeTimeout$1(ScheduledFuture r0, Task r1) {
            r0.cancel(false);
        }

        void arrangeTimeout(ScheduledExecutorService r5) {
            if ((this.intent.getFlags() & 268435456) == 0) goto L5;
            boolean r0 = true;
        L6:
            Runnable r1 = new e0(this);
            if (r0 == false) goto L9;
            long r2 = WakeLockHolder.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS;
        L10:
            final ScheduledFuture<?> r3 = r5.schedule(r1, r2, TimeUnit.MILLISECONDS);
            getTask().addOnCompleteListener(r5, new f0(r3));
            return;
        L9:
            r2 = 9000;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        void finish() {
            this.taskCompletionSource.trySetResult(null);
        }

        Task<Void> getTask() {
            return this.taskCompletionSource.getTask();
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    WithinAppServiceConnection(Context r6, String r7) {
        this(r6, r7, new com.yy.base.taskexecutor.hook.c(0, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection"), "\u200bcom.google.firebase.messaging.WithinAppServiceConnection", "com.google.firebase.messaging.WithinAppServiceConnection#<init>"));
    }

    @VisibleForTesting
    WithinAppServiceConnection(Context r2, String r3, ScheduledExecutorService r4) {
        this.intentQueue = new ArrayDeque();
        this.connectionInProgress = false;
        Context r5 = r2.getApplicationContext();
        this.context = r5;
        this.connectionIntent = new Intent(r3).setPackage(r5.getPackageName());
        this.scheduledExecutorService = r4;
    }

    @GuardedBy
    private void finishAllInQueue() {
    L3:
        if (this.intentQueue.isEmpty() == true) goto L5;
        this.intentQueue.poll().finish();
        goto L3
    }

    private synchronized void flushQueue() {
        monitor-enter(this);
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L16
    L5:
        if (this.intentQueue.isEmpty() == true) goto L14;
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L16
        WithinAppServiceBinder r0 = this.binder;     // Catch: Throwable -> L16
        if (r0 == null) goto L11;
        if (r0.isBinderAlive() == false) goto L11;
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L16
        BindRequest r1 = this.intentQueue.poll();     // Catch: Throwable -> L16
        this.binder.send(r1);     // Catch: Throwable -> L16
    L11:
        startConnectionIfNeeded();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    private void startConnectionIfNeeded() {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L6;
        StringBuilder r1 = new StringBuilder();
        r1.append("binder is dead. start connection? ");
        r1.append(!this.connectionInProgress);
        Log.d("FirebaseMessaging", r1.toString());
    L6:
        if (this.connectionInProgress == false) goto L8;
        return;
    L8:
        this.connectionInProgress = true;
    L14:
        e = move-exception;
        Log.e("FirebaseMessaging", "Exception while binding the service", e);
    L16:
        this.connectionInProgress = false;
        finishAllInQueue();
        return;
    L10:
        if (ConnectionTracker.getInstance().bindService(this.context, this.connectionIntent, this, 65) == false) goto L12;
        return;
    L12:
        Log.e("FirebaseMessaging", "binding to the service failed");     // Catch: SecurityException -> L14
        goto L16
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName r3, IBinder r4) {
        monitor-enter(this);
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L11
        this.connectionInProgress = false;     // Catch: Throwable -> L11
        if ((r4 instanceof WithinAppServiceBinder) == true) goto L8;
        Log.e("FirebaseMessaging", "Invalid service connection: " + r4);     // Catch: Throwable -> L11
        finishAllInQueue();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.binder = (WithinAppServiceBinder) r4;     // Catch: Throwable -> L11
        flushQueue();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r2) {
        Log.isLoggable("FirebaseMessaging", 3);
        flushQueue();
    }

    synchronized Task<Void> sendIntent(Intent r3) {
        monitor-enter(this);
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L6
        BindRequest r0 = new BindRequest(r3);     // Catch: Throwable -> L6
        r0.arrangeTimeout(this.scheduledExecutorService);     // Catch: Throwable -> L6
        this.intentQueue.add(r0);     // Catch: Throwable -> L6
        flushQueue();     // Catch: Throwable -> L6
        Task<Void> r4 = r0.getTask();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
