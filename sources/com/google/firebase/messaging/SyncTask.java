package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class SyncTask implements Runnable {
    private final FirebaseMessaging firebaseMessaging;
    private final long nextDelaySeconds;

    @VisibleForTesting
    @SuppressLint({"ThreadPoolCreation"})
    ExecutorService processorExecutor;
    private final PowerManager.WakeLock syncWakeLock;

    @VisibleForTesting
    static class ConnectivityChangeReceiver extends BroadcastReceiver {

        @Nullable
        private SyncTask task;

        public ConnectivityChangeReceiver(SyncTask r1) {
            this.task = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            SyncTask r5 = this.task;
            if (r5 != null) goto L6;
            return;
        L6:
            if (r5.isDeviceConnected() == true) goto L8;
            return;
        L8:
            SyncTask.isDebugLogEnabled();
            SyncTask.access$000(this.task).enqueueTaskWithDelaySeconds(this.task, 0);
            this.task.getContext().unregisterReceiver(this);
            this.task = null;
        }

        public void registerReceiver() {
            SyncTask.isDebugLogEnabled();
            IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            this.task.getContext().registerReceiver(this, r0);
        }
    }

    @VisibleForTesting
    @SuppressLint({"InvalidWakeLockTag"})
    public SyncTask(FirebaseMessaging r12, long r13) {
        this.processorExecutor = new com.yy.base.taskexecutor.hook.g(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"), "\u200bcom.google.firebase.messaging.SyncTask", "com.google.firebase.messaging.SyncTask#<init>");
        this.firebaseMessaging = r12;
        this.nextDelaySeconds = r13;
        PowerManager.WakeLock r14 = ((PowerManager) getContext().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.syncWakeLock = r14;
        r14.setReferenceCounted(false);
    }

    static /* synthetic */ FirebaseMessaging access$000(SyncTask r0) {
        return r0.firebaseMessaging;
    }

    static boolean isDebugLogEnabled() {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L5;
    L10:
        return true;
    L5:
        if (Build.VERSION.SDK_INT == 23) goto L7;
    L9:
        return false;
    L7:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L9;
        goto L9
    }

    Context getContext() {
        return this.firebaseMessaging.getApplicationContext();
    }

    boolean isDeviceConnected() {
        ConnectivityManager r0 = (ConnectivityManager) getContext().getSystemService("connectivity");
        if (r0 == null) goto L5;
        NetworkInfo r1 = r0.getActiveNetworkInfo();
    L6:
        if (r1 != null) goto L8;
    L10:
        return false;
    L8:
        if (r1.isConnected() == false) goto L10;
        return true;
    L5:
        r1 = null;
        goto L6
    }

    @VisibleForTesting
    boolean maybeRefreshToken() throws IOException {
    L13:
        e = move-exception;
        if (GmsRpc.isErrorMessageForRetryableError(e.getMessage()) == false) goto L18;
        String r2 = "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval";
    L11:
        Log.w("FirebaseMessaging", r2);
        return false;
    L18:
        if (e.getMessage() != null) goto L20;
        r2 = "Token retrieval failed without exception message. Will retry token retrieval";
        goto L11
    L20:
        throw e;
    L10:
        r2 = "Token retrieval failed with SecurityException. Will retry token retrieval";
        goto L11
    L4:
        if (this.firebaseMessaging.blockingGetToken() != null) goto L7;
        Log.e("FirebaseMessaging", "Token retrieval failed: null");     // Catch: SecurityException -> L10 IOException -> L13
        return false;
    L7:
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: SecurityException -> L10 IOException -> L13
        return true;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L41;
        this.syncWakeLock.acquire();
    L41:
        this.firebaseMessaging.setSyncScheduledOrRunning(true);     // Catch: Throwable -> L29 IOException -> L31
        if (this.firebaseMessaging.isGmsCorePresent() == true) goto L14;
        this.firebaseMessaging.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29 IOException -> L31
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L42;
        this.syncWakeLock.release();
        return;
    L42:
        return;
    L14:
        if (ServiceStarter.getInstance().hasAccessNetworkStatePermission(getContext()) == false) goto L23;
        if (isDeviceConnected() == true) goto L23;
        new ConnectivityChangeReceiver(this).registerReceiver();     // Catch: Throwable -> L29 IOException -> L31
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L43;
        this.syncWakeLock.release();
        return;
    L43:
        return;
    L23:
        if (maybeRefreshToken() == false) goto L25;
        this.firebaseMessaging.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29 IOException -> L31
    L27:
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L36;
    L28:
        this.syncWakeLock.release();
        return;
    L36:
        return;
    L25:
        this.firebaseMessaging.syncWithDelaySecondsInternal(this.nextDelaySeconds);     // Catch: Throwable -> L29 IOException -> L31
    L29:
        th = move-exception;
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L40;
        this.syncWakeLock.release();
    L40:
        throw th;
    L31:
        e = move-exception;
        Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");     // Catch: Throwable -> L29
        this.firebaseMessaging.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == true) goto L28;
    }
}
