package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class SyncTask implements Runnable {
    private final FirebaseInstanceId iid;
    private final long nextDelaySeconds;

    @VisibleForTesting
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
            FirebaseInstanceId.isDebugLogEnabled();
            SyncTask.access$000(this.task).enqueueTaskWithDelaySeconds(this.task, 0);
            this.task.getContext().unregisterReceiver(this);
            this.task = null;
        }

        public void registerReceiver() {
            FirebaseInstanceId.isDebugLogEnabled();
            IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            this.task.getContext().registerReceiver(this, r0);
        }
    }

    @VisibleForTesting
    SyncTask(FirebaseInstanceId r2, long r3) {
        this.processorExecutor = FirebaseIidExecutors.newCachedSingleThreadExecutor();
        this.iid = r2;
        this.nextDelaySeconds = r3;
        PowerManager.WakeLock r4 = ((PowerManager) getContext().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.syncWakeLock = r4;
        r4.setReferenceCounted(false);
    }

    static /* synthetic */ FirebaseInstanceId access$000(SyncTask r0) {
        return r0.iid;
    }

    Context getContext() {
        return this.iid.getApp().getApplicationContext();
    }

    boolean isDeviceConnected() {
        ConnectivityManager r0 = (ConnectivityManager) getContext().getSystemService("connectivity");
        if (r0 == null) goto L5;
        NetworkInfo r1 = r0.getActiveNetworkInfo();
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        if (r1.isConnected() == false) goto L13;
        return true;
    L13:
        return false;
    L5:
        r1 = null;
        goto L6
    }

    @VisibleForTesting
    boolean maybeRefreshToken() throws IOException {
        Store.Token r1 = this.iid.getTokenWithoutTriggeringSync();
        if (this.iid.tokenNeedsRefresh(r1) == true) goto L23;
        return true;
    L23:
    L15:
        e = move-exception;
        if (GmsRpc.isErrorMessageForRetryableError(e.getMessage()) == false) goto L20;
        String r2 = e.getMessage();
        StringBuilder r4 = new StringBuilder(String.valueOf(r2).length() + 52);
        r4.append("Token retrieval failed: ");
        r4.append(r2);
        r4.append(". Will retry token retrieval");
        String r3 = r4.toString();
    L13:
        Log.w("FirebaseInstanceId", r3);
        return false;
    L20:
        if (e.getMessage() != null) goto L22;
        r3 = "Token retrieval failed without exception message. Will retry token retrieval";
        goto L13
    L22:
        throw e;
    L12:
        r3 = "Token retrieval failed with SecurityException. Will retry token retrieval";
        goto L13
    L7:
        if (this.iid.blockingGetMasterToken() != null) goto L10;
        Log.e("FirebaseInstanceId", "Token retrieval failed: null");     // Catch: SecurityException -> L12 IOException -> L15
        return false;
    L10:
        Log.isLoggable("FirebaseInstanceId", 3);     // Catch: SecurityException -> L12 IOException -> L15
        return true;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L42;
        this.syncWakeLock.acquire();
    L42:
        this.iid.setSyncScheduledOrRunning(true);     // Catch: Throwable -> L29 IOException -> L31
        if (this.iid.isGmsCorePresent() == true) goto L14;
        this.iid.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29 IOException -> L31
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L43;
    L11:
        this.syncWakeLock.release();
        return;
    L43:
        return;
    L14:
        if (ServiceStarter.getInstance().hasAccessNetworkStatePermission(getContext()) == false) goto L23;
        if (isDeviceConnected() == true) goto L23;
        new ConnectivityChangeReceiver(this).registerReceiver();     // Catch: Throwable -> L29 IOException -> L31
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == true) goto L11;
        return;
    L23:
        if (maybeRefreshToken() == false) goto L25;
        this.iid.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29 IOException -> L31
    L27:
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == true) goto L11;
        return;
    L25:
        this.iid.syncWithDelaySecondsInternal(this.nextDelaySeconds);     // Catch: Throwable -> L29 IOException -> L31
    L29:
        th = move-exception;
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == false) goto L41;
        this.syncWakeLock.release();
    L41:
        throw th;
    L31:
        e = move-exception;
        String r1 = e.getMessage();     // Catch: Throwable -> L29
        StringBuilder r4 = new StringBuilder(String.valueOf(r1).length() + 93);     // Catch: Throwable -> L29
        r4.append("Topic sync or token retrieval failed on hard failure exceptions: ");     // Catch: Throwable -> L29
        r4.append(r1);     // Catch: Throwable -> L29
        r4.append(". Won't retry the operation.");     // Catch: Throwable -> L29
        Log.e("FirebaseInstanceId", r4.toString());     // Catch: Throwable -> L29
        this.iid.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L29
        if (ServiceStarter.getInstance().hasWakeLockPermission(getContext()) == true) goto L11;
    }
}
