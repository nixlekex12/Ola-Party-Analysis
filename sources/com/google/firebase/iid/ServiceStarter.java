package com.google.firebase.iid;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ServiceStarter {
    private static ServiceStarter instance;
    private Boolean hasAccessNetworkStatePermission;
    private Boolean hasWakeLockPermission;

    private ServiceStarter() {
    }

    @KeepForSdk
    public static synchronized ServiceStarter getInstance() {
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

    @VisibleForTesting
    public static void setForTesting(ServiceStarter r0) {
        instance = r0;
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
        Log.isLoggable("FirebaseInstanceId", 3);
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
        Log.isLoggable("FirebaseInstanceId", 3);
    L13:
        return this.hasWakeLockPermission.booleanValue();
    }
}
