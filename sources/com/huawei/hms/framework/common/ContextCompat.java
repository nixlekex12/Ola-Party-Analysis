package com.huawei.hms.framework.common;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
public class ContextCompat {
    private static final String TAG = "ContextCompat";

    public ContextCompat() {
    }

    public static boolean checkSelfPermission(Context r4, String r5) {
        if (r4 == null) goto L12;
        if (r5 == null) goto L12;
        if (r4.checkPermission(r5, Process.myPid(), Process.myUid()) == 0) goto L17;
        return false;
    L17:
        return true;
    L9:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return false;
    L12:
        Logger.w(TAG, "param is null");
        return false;
    }

    public static Context getProtectedStorageContext(Context r2) {
        if (r2 != null) goto L6;
        Logger.w(TAG, "context is null");
        return null;
    L6:
        if (Build.VERSION.SDK_INT >= 24) goto L9;
        return r2;
    L9:
        return androidx.core.content.e.a(r2);
    }

    public static Object getSystemService(Context r2, String r3) {
        if (r2 != null) goto L11;
        Logger.w(TAG, "context is null");
        return null;
    L11:
        return r2.getSystemService(r3);
    L8:
        e = move-exception;
        Logger.e(TAG, "SystemServer error:", e);
        return null;
    }

    public static Intent registerReceiver(Context r2, BroadcastReceiver r3, IntentFilter r4) {
        if (r2 != null) goto L11;
        Logger.w(TAG, "context is null");
        return null;
    L11:
        return r2.registerReceiver(r3, r4);
    L8:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return null;
    }

    public static Intent registerReceiver(Context r2, BroadcastReceiver r3, IntentFilter r4, String r5, Handler r6) {
        if (r2 != null) goto L11;
        Logger.w(TAG, "context is null");
        return null;
    L11:
        return r2.registerReceiver(r3, r4, r5, r6);
    L8:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return null;
    }

    public static ComponentName startService(Context r2, Intent r3) {
        if (r2 != null) goto L11;
        Logger.w(TAG, "context is null");
        return null;
    L11:
        return r2.startService(r3);
    L8:
        e = move-exception;
        Logger.e(TAG, "SystemServer error:", e);
        return null;
    }

    public static void unregisterReceiver(Context r1, BroadcastReceiver r2) {
        if (r1 != null) goto L11;
        Logger.w(TAG, "context is null");
        return;
    L11:
        r1.unregisterReceiver(r2);     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        Logger.e(TAG, "SystemServer error:", e);
    }
}
