package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
final class ProxyNotificationPreferences {
    private ProxyNotificationPreferences() {
    }

    private static SharedPreferences getPreference(Context r2) {
        Context r0 = r2.getApplicationContext();
        if (r0 == null) goto L7;
        r2 = r0;
    L7:
        return r2.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    @WorkerThread
    static boolean isProxyNotificationInitialized(Context r2) {
        return getPreference(r2).getBoolean("proxy_notification_initialized", false);
    }

    @WorkerThread
    static void setProxyNotificationsInitialized(Context r1, boolean r2) {
        SharedPreferences.Editor r3 = getPreference(r1).edit();
        r3.putBoolean("proxy_notification_initialized", r2);
        r3.apply();
    }
}
