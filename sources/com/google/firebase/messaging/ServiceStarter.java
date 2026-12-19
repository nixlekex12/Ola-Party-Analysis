package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ServiceStarter {
    private static ServiceStarter instance;

    @Nullable
    @GuardedBy
    private String firebaseMessagingServiceClassName;
    private Boolean hasAccessNetworkStatePermission;
    private Boolean hasWakeLockPermission;
    private final Queue<Intent> messagingEvents;

    private ServiceStarter() {
        this.messagingEvents = new ArrayDeque();
    }

    private int doStartService(Context r4, Intent r5) {
        String r0 = resolveServiceClassName(r4, r5);
        if (r0 == null) goto L21;
        Log.isLoggable("FirebaseMessaging", 3);
        r5.setClassName(r4.getPackageName(), r0);
    L21:
    L15:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
        return 402;
    L18:
        e = move-exception;
        Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e);
        return 401;
    L6:
        if (hasWakeLockPermission(r4) == false) goto L8;
        ComponentName r6 = WakeLockHolder.startWakefulService(r4, r5);     // Catch: IllegalStateException -> L15 SecurityException -> L18
    L9:
        if (r6 != null) goto L13;
        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");     // Catch: IllegalStateException -> L15 SecurityException -> L18
        return 404;
    L13:
        return -1;
    L8:
        r6 = r4.startService(r5);     // Catch: IllegalStateException -> L15 SecurityException -> L18
        goto L9
    }

    static synchronized ServiceStarter getInstance() {
        monitor-enter(ServiceStarter.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (instance != null) goto L7;
        instance = new ServiceStarter();     // Catch: Throwable -> L10
    L7:
        ServiceStarter r1 = instance;     // Catch: Throwable -> L10
        monitor-exit(ServiceStarter.class);
        return r1;
    }

    @Nullable
    private synchronized String resolveServiceClassName(Context r4, Intent r5) {
        monitor-enter(this);
        String r0 = this.firebaseMessagingServiceClassName;     // Catch: Throwable -> L31
        if (r0 == null) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        ResolveInfo r6 = r4.getPackageManager().resolveService(r5, 0);     // Catch: Throwable -> L31
        if (r6 == null) goto L28;
        ServiceInfo r7 = r6.serviceInfo;     // Catch: Throwable -> L31
        if (r7 == null) goto L28;
        if (r4.getPackageName().equals(r7.packageName) == false) goto L25;
        String r1 = r7.name;     // Catch: Throwable -> L31
        if (r1 == null) goto L25;
        if (r1.startsWith(".") == false) goto L21;
        String r8 = r4.getPackageName() + r7.name;     // Catch: Throwable -> L31
    L20:
        this.firebaseMessagingServiceClassName = r8;     // Catch: Throwable -> L31
        String r9 = this.firebaseMessagingServiceClassName;     // Catch: Throwable -> L31
        monitor-exit(this);
        return r9;
    L21:
        r8 = r7.name;     // Catch: Throwable -> L31
    L25:
        Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + r7.packageName + "/" + r7.name);     // Catch: Throwable -> L31
        monitor-exit(this);
        return null;
    L28:
        Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");     // Catch: Throwable -> L31
        monitor-exit(this);
        return null;
    L31:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public static void setForTesting(ServiceStarter r0) {
        instance = r0;
    }

    @MainThread
    Intent getMessagingEvent() {
        return this.messagingEvents.poll();
    }

    boolean hasAccessNetworkStatePermission(Context r2) {
        if (this.hasAccessNetworkStatePermission != null) goto L10;
        if (r2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) goto L7;
        boolean r3 = true;
    L8:
        this.hasAccessNetworkStatePermission = Boolean.valueOf(r3);
        goto L10
    L7:
        r3 = false;
    L10:
        if (this.hasWakeLockPermission.booleanValue() == true) goto L13;
        Log.isLoggable("FirebaseMessaging", 3);
    L13:
        return this.hasAccessNetworkStatePermission.booleanValue();
    }

    boolean hasWakeLockPermission(Context r2) {
        if (this.hasWakeLockPermission != null) goto L10;
        if (r2.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") != 0) goto L7;
        boolean r3 = true;
    L8:
        this.hasWakeLockPermission = Boolean.valueOf(r3);
        goto L10
    L7:
        r3 = false;
    L10:
        if (this.hasWakeLockPermission.booleanValue() == true) goto L13;
        Log.isLoggable("FirebaseMessaging", 3);
    L13:
        return this.hasWakeLockPermission.booleanValue();
    }

    @MainThread
    public int startMessagingService(Context r3, Intent r4) {
        Log.isLoggable("FirebaseMessaging", 3);
        this.messagingEvents.offer(r4);
        Intent r5 = new Intent("com.google.firebase.MESSAGING_EVENT");
        r5.setPackage(r3.getPackageName());
        return doStartService(r3, r5);
    }
}
