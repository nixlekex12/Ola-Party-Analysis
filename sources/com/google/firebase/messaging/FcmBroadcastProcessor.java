package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class FcmBroadcastProcessor {

    @GuardedBy
    private static WithinAppServiceConnection fcmServiceConn;
    private static final Object lock = null;
    private final Context context;
    private final Executor executor;

    static {
        lock = new Object();
    }

    public FcmBroadcastProcessor(Context r1) {
        this.context = r1;
        this.executor = new androidx.privacysandbox.ads.adservices.adid.c();
    }

    public FcmBroadcastProcessor(Context r1, ExecutorService r2) {
        this.context = r1;
        this.executor = r2;
    }

    public static /* synthetic */ Integer a(Context r0, Intent r1) {
        return lambda$startMessagingService$0(r0, r1);
    }

    public static /* synthetic */ Integer b(Task r0) {
        return lambda$startMessagingService$1(r0);
    }

    private static Task<Integer> bindToMessagingService(Context r2, Intent r3) {
        Log.isLoggable("FirebaseMessaging", 3);
        if (ServiceStarter.getInstance().hasWakeLockPermission(r2) == false) goto L5;
        WakeLockHolder.sendWakefulServiceIntent(r2, getServiceConnection(r2, "com.google.firebase.MESSAGING_EVENT"), r3);
    L7:
        return Tasks.forResult(-1);
    L5:
        getServiceConnection(r2, "com.google.firebase.MESSAGING_EVENT").sendIntent(r3);
        goto L7
    }

    public static /* synthetic */ Task c(Context r0, Intent r1, Task r2) {
        return lambda$startMessagingService$2(r0, r1, r2);
    }

    private static WithinAppServiceConnection getServiceConnection(Context r2, String r3) {
        Object r0 = lock;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (fcmServiceConn != null) goto L7;
        fcmServiceConn = new WithinAppServiceConnection(r2, r3);     // Catch: Throwable -> L10
    L7:
        WithinAppServiceConnection r4 = fcmServiceConn;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    }

    private static /* synthetic */ Integer lambda$startMessagingService$0(Context r1, Intent r2) throws Exception {
        return Integer.valueOf(ServiceStarter.getInstance().startMessagingService(r1, r2));
    }

    private static /* synthetic */ Integer lambda$startMessagingService$1(Task r0) throws Exception {
        return 403;
    }

    private static /* synthetic */ Task lambda$startMessagingService$2(Context r2, Intent r3, Task r4) throws Exception {
        if (PlatformVersion.isAtLeastO() == true) goto L5;
    L9:
        return r4;
    L5:
        if (((Integer) r4.getResult()).intValue() != 402) goto L9;
        return bindToMessagingService(r2, r3).continueWith(new androidx.privacysandbox.ads.adservices.adid.c(), new e());
    }

    @VisibleForTesting
    public static void reset() {
        Object r0 = lock;
        monitor-enter(r0);
        fcmServiceConn = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public Task<Integer> process(Intent r4) {
        String r1 = r4.getStringExtra("gcm.rawData64");
        if (r1 == null) goto L6;
        r4.putExtra("rawData", Base64.decode(r1, 0));
        r4.removeExtra("gcm.rawData64");
    L6:
        return startMessagingService(this.context, r4);
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> startMessagingService(final Context r6, final Intent r7) {
        boolean r1 = true;
        if (PlatformVersion.isAtLeastO() == true) goto L5;
    L7:
        boolean r0 = false;
    L9:
        if ((r7.getFlags() & 268435456) != 0) goto L12;
        r1 = false;
    L12:
        if (r0 == false) goto L17;
        if (r1 == true) goto L17;
        return bindToMessagingService(r6, r7);
    L17:
        return Tasks.call(this.executor, new c(r6, r7)).continueWithTask(this.executor, new d(r6, r7));
    L5:
        if (r6.getApplicationInfo().targetSdkVersion < 26) goto L7;
        r0 = true;
        goto L9
    }
}
