package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.appcompat.widget.j0;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.concurrent.Executor;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
final class ProxyNotificationInitializer {
    private ProxyNotificationInitializer() {
    }

    public static /* synthetic */ void a(Context r0, boolean r1, TaskCompletionSource r2) {
        lambda$setEnableProxyNotification$0(r0, r1, r2);
    }

    private static boolean allowedToUse(Context r1) {
        if (Binder.getCallingUid() != r1.getApplicationInfo().uid) goto L5;
        return true;
    L5:
        return false;
    }

    @WorkerThread
    static void initialize(Context r2) {
        if (ProxyNotificationPreferences.isProxyNotificationInitialized(r2) == false) goto L5;
        return;
    L5:
        setEnableProxyNotification(new androidx.privacysandbox.ads.adservices.adid.c(), r2, shouldEnableProxyNotification(r2));
    }

    static boolean isProxyNotificationEnabled(Context r4) {
        if (PlatformVersion.isAtLeastQ() == true) goto L7;
        Log.isLoggable("FirebaseMessaging", 3);
        return false;
    L7:
        if (allowedToUse(r4) == true) goto L11;
        Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + r4.getPackageName());
        return false;
    L11:
        if ("com.google.android.gms".equals(x.a((NotificationManager) j0.a(r4, NotificationManager.class))) == false) goto L14;
        Log.isLoggable("FirebaseMessaging", 3);
        return true;
    L14:
        return false;
    }

    private static /* synthetic */ void lambda$setEnableProxyNotification$0(Context r3, boolean r4, TaskCompletionSource r5) {
    L18:
        th = move-exception;
        r5.trySetResult(null);
        throw th;
    L4:
        if (allowedToUse(r3) == true) goto L9;
        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + r3.getPackageName());     // Catch: Throwable -> L18
        r5.trySetResult(null);
        return;
    L9:
        ProxyNotificationPreferences.setProxyNotificationsInitialized(r3, true);     // Catch: Throwable -> L18
        NotificationManager r6 = (NotificationManager) j0.a(r3, NotificationManager.class);     // Catch: Throwable -> L18
        if (r4 == false) goto L14;
        w.a(r6, "com.google.android.gms");     // Catch: Throwable -> L18
    L16:
        r5.trySetResult(null);
        return;
    L14:
        if ("com.google.android.gms".equals(x.a(r6)) == false) goto L16;
        w.a(r6, null);     // Catch: Throwable -> L18
        goto L16
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    static Task<Void> setEnableProxyNotification(Executor r2, final Context r3, final boolean r4) {
        if (PlatformVersion.isAtLeastQ() == false) goto L5;
        final TaskCompletionSource r0 = new TaskCompletionSource();
        r2.execute(new y(r3, r4, r0));
        return r0.getTask();
    L5:
        return Tasks.forResult(null);
    }

    private static boolean shouldEnableProxyNotification(Context r3) {
        Context r4 = r3.getApplicationContext();     // Catch: PackageManager.NameNotFoundException -> L15
        PackageManager r1 = r4.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L15
        if (r1 == null) goto L13;
        ApplicationInfo r5 = r1.getApplicationInfo(r4.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r5 == null) goto L18;
        Bundle r2 = r5.metaData;     // Catch: PackageManager.NameNotFoundException -> L15
        if (r2 != null) goto L10;
        return true;
    L10:
        if (r2.containsKey("firebase_messaging_notification_delegation_enabled") == false) goto L20;
        return r5.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
    L20:
        return true;
    L18:
        return true;
    L13:
        return true;
    L21:
        return true;
    }
}
