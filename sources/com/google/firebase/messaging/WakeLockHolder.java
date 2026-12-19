package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.RestrictedApi;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class WakeLockHolder {
    static final long WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = 0;
    private static final Object syncObject = null;

    @GuardedBy
    private static WakeLock wakeLock;

    static {
        WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = TimeUnit.MINUTES.toMillis(1);
        syncObject = new Object();
    }

    WakeLockHolder() {
    }

    public static /* synthetic */ void a(Intent r0, Task r1) {
        lambda$sendWakefulServiceIntent$0(r0, r1);
    }

    @RestrictedApi
    static void acquireWakeLock(Intent r2, long r3) {
        Object r0 = syncObject;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (wakeLock == null) goto L7;
        setAsWakefulIntent(r2, true);     // Catch: Throwable -> L9
        wakeLock.acquire(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @GuardedBy
    private static void checkAndInitWakeLock(Context r3) {
        if (wakeLock != null) goto L6;
        WakeLock r0 = new WakeLock(r3, 1, "wake:com.google.firebase.iid.WakeLockHolder");
        wakeLock = r0;
        r0.setReferenceCounted(true);
        return;
    }

    static void completeWakefulIntent(@NonNull Intent r2) {
        Object r0 = syncObject;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (wakeLock != null) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (isWakefulIntent(r2) == false) goto L9;
        setAsWakefulIntent(r2, false);     // Catch: Throwable -> L11
        wakeLock.release();     // Catch: Throwable -> L11
        goto L9
    }

    @RestrictedApi
    static void initWakeLock(Context r1) {
        Object r0 = syncObject;
        monitor-enter(r0);
        checkAndInitWakeLock(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    static boolean isWakefulIntent(@NonNull Intent r2) {
        return r2.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    private static /* synthetic */ void lambda$sendWakefulServiceIntent$0(Intent r0, Task r1) {
        completeWakefulIntent(r0);
    }

    @RestrictedApi
    static void reset() {
        Object r0 = syncObject;
        monitor-enter(r0);
        wakeLock = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"TaskMainThread"})
    static void sendWakefulServiceIntent(Context r3, WithinAppServiceConnection r4, final Intent r5) {
        Object r0 = syncObject;
        monitor-enter(r0);
        checkAndInitWakeLock(r3);     // Catch: Throwable -> L10
        boolean r6 = isWakefulIntent(r5);     // Catch: Throwable -> L10
        setAsWakefulIntent(r5, true);     // Catch: Throwable -> L10
        if (r6 == true) goto L7;
        wakeLock.acquire(WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS);     // Catch: Throwable -> L10
    L7:
        r4.sendIntent(r5).addOnCompleteListener(new c0(r5));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private static void setAsWakefulIntent(@NonNull Intent r1, boolean r2) {
        r1.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", r2);
    }

    static ComponentName startWakefulService(@NonNull Context r3, @NonNull Intent r4) {
        Object r0 = syncObject;
        monitor-enter(r0);
        checkAndInitWakeLock(r3);     // Catch: Throwable -> L13
        boolean r1 = isWakefulIntent(r4);     // Catch: Throwable -> L13
        setAsWakefulIntent(r4, true);     // Catch: Throwable -> L13
        ComponentName r5 = r3.startService(r4);     // Catch: Throwable -> L13
        if (r5 == null) goto L7;
        if (r1 == true) goto L11;
        wakeLock.acquire(WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r5;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return null;
    L13:
        th = move-exception;
        throw th;
    }
}
