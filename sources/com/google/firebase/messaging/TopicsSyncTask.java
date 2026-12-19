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
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class TopicsSyncTask implements Runnable {
    private static final Object TOPIC_SYNC_TASK_LOCK = null;

    @GuardedBy
    private static Boolean hasAccessNetworkStatePermission;

    @GuardedBy
    private static Boolean hasWakeLockPermission;
    private final Context context;
    private final Metadata metadata;
    private final long nextDelaySeconds;
    private final PowerManager.WakeLock syncWakeLock;
    private final TopicsSubscriber topicsSubscriber;

    @VisibleForTesting
    class ConnectivityChangeReceiver extends BroadcastReceiver {

        @Nullable
        @GuardedBy
        private TopicsSyncTask task;
        final /* synthetic */ TopicsSyncTask this$0;

        public ConnectivityChangeReceiver(TopicsSyncTask r1, TopicsSyncTask r2) {
            this.this$0 = r1;
            this.task = r2;
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context r4, Intent r5) {
            monitor-enter(this);
            TopicsSyncTask r6 = this.task;     // Catch: Throwable -> L14
            if (r6 != null) goto L8;
            monitor-exit(this);
            return;
        L8:
            if (TopicsSyncTask.access$000(r6) == true) goto L11;
            monitor-exit(this);
            return;
        L11:
            TopicsSyncTask.access$100();     // Catch: Throwable -> L14
            TopicsSyncTask.access$200(this.task).scheduleSyncTaskWithDelaySeconds(this.task, 0);     // Catch: Throwable -> L14
            r4.unregisterReceiver(this);     // Catch: Throwable -> L14
            this.task = null;     // Catch: Throwable -> L14
            monitor-exit(this);
            return;
        L14:
            th = move-exception;
            throw th;
        }

        public void registerReceiver() {
            TopicsSyncTask.access$100();
            TopicsSyncTask.access$300(this.this$0).registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    static {
        TOPIC_SYNC_TASK_LOCK = new Object();
    }

    TopicsSyncTask(TopicsSubscriber r1, Context r2, Metadata r3, long r4) {
        this.topicsSubscriber = r1;
        this.context = r2;
        this.nextDelaySeconds = r4;
        this.metadata = r3;
        this.syncWakeLock = ((PowerManager) r2.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    static /* synthetic */ boolean access$000(TopicsSyncTask r0) {
        return r0.isDeviceConnected();
    }

    static /* synthetic */ boolean access$100() {
        return isLoggable();
    }

    static /* synthetic */ TopicsSubscriber access$200(TopicsSyncTask r0) {
        return r0.topicsSubscriber;
    }

    static /* synthetic */ Context access$300(TopicsSyncTask r0) {
        return r0.context;
    }

    private static String createPermissionMissingLog(String r2) {
        return "Missing Permission: " + r2 + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean hasAccessNetworkStatePermission(Context r3) {
        Object r0 = TOPIC_SYNC_TASK_LOCK;
        monitor-enter(r0);
        Boolean r1 = hasAccessNetworkStatePermission;     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        boolean r4 = hasPermission(r3, "android.permission.ACCESS_NETWORK_STATE", r1);     // Catch: Throwable -> L11
    L8:
        Boolean r5 = Boolean.valueOf(r4);     // Catch: Throwable -> L11
        hasAccessNetworkStatePermission = r5;     // Catch: Throwable -> L11
        boolean r6 = r5.booleanValue();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r6;
    L7:
        r4 = r1.booleanValue();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private static boolean hasPermission(Context r0, String r1, Boolean r2) {
        if (r2 == null) goto L6;
        return r2.booleanValue();
    L6:
        if (r0.checkCallingOrSelfPermission(r1) != 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L11;
        Log.isLoggable("FirebaseMessaging", 3);
    L11:
        return r3;
    L8:
        r3 = false;
        goto L9
    }

    private static boolean hasWakeLockPermission(Context r3) {
        Object r0 = TOPIC_SYNC_TASK_LOCK;
        monitor-enter(r0);
        Boolean r1 = hasWakeLockPermission;     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        boolean r4 = hasPermission(r3, "android.permission.WAKE_LOCK", r1);     // Catch: Throwable -> L11
    L8:
        Boolean r5 = Boolean.valueOf(r4);     // Catch: Throwable -> L11
        hasWakeLockPermission = r5;     // Catch: Throwable -> L11
        boolean r6 = r5.booleanValue();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r6;
    L7:
        r4 = r1.booleanValue();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private synchronized boolean isDeviceConnected() {
        monitor-enter(this);
        ConnectivityManager r0 = (ConnectivityManager) this.context.getSystemService("connectivity");     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        NetworkInfo r1 = r0.getActiveNetworkInfo();     // Catch: Throwable -> L14
    L7:
        if (r1 == null) goto L11;
        if (r1.isConnected() == false) goto L11;
        boolean r2 = true;
    L12:
        monitor-exit(this);
        return r2;
    L11:
        r2 = false;
        goto L12
    L6:
        r1 = null;
    L14:
        th = move-exception;
        throw th;
    }

    private static boolean isLoggable() {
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

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (hasWakeLockPermission(this.context) == false) goto L58;
        this.syncWakeLock.acquire(Constants.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS);
    L58:
        this.topicsSubscriber.setSyncScheduledOrRunning(true);     // Catch: Throwable -> L34 IOException -> L36
        if (this.metadata.isGmscorePresent() == true) goto L16;
        this.topicsSubscriber.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L34 IOException -> L36
        if (hasWakeLockPermission(this.context) == false) goto L60;
        this.syncWakeLock.release();     // Catch: RuntimeException -> L13
        return;
    L13:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        return;
    L60:
        return;
    L16:
        if (hasAccessNetworkStatePermission(this.context) == false) goto L27;
        if (isDeviceConnected() == true) goto L27;
        new ConnectivityChangeReceiver(this, this).registerReceiver();     // Catch: Throwable -> L34 IOException -> L36
        if (hasWakeLockPermission(this.context) == false) goto L62;
        this.syncWakeLock.release();     // Catch: RuntimeException -> L24
        return;
    L24:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        return;
    L62:
        return;
    L27:
        if (this.topicsSubscriber.syncTopics() == false) goto L29;
        this.topicsSubscriber.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L34 IOException -> L36
    L31:
        if (hasWakeLockPermission(this.context) == false) goto L64;
        PowerManager.WakeLock r2 = this.syncWakeLock;     // Catch: RuntimeException -> L43
    L41:
        r2.release();     // Catch: RuntimeException -> L43
        return;
    L64:
        return;
    L29:
        this.topicsSubscriber.syncWithDelaySecondsInternal(this.nextDelaySeconds);     // Catch: Throwable -> L34 IOException -> L36
    L34:
        th = move-exception;
        if (hasWakeLockPermission(this.context) == true) goto L54;
    L50:
        throw th;
    L54:
        this.syncWakeLock.release();     // Catch: RuntimeException -> L49
    L49:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
    L36:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());     // Catch: Throwable -> L34
        this.topicsSubscriber.setSyncScheduledOrRunning(false);     // Catch: Throwable -> L34
        if (hasWakeLockPermission(this.context) == false) goto L65;
        r2 = this.syncWakeLock;     // Catch: RuntimeException -> L43
        goto L41
    L65:
        return;
    L43:
        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
    }
}
