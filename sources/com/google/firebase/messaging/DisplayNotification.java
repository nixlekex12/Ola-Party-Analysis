package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
class DisplayNotification {
    private final Context context;
    private final ExecutorService networkIoExecutor;
    private final NotificationParams params;

    public DisplayNotification(Context r1, NotificationParams r2, ExecutorService r3) {
        this.networkIoExecutor = r3;
        this.context = r1;
        this.params = r2;
    }

    private boolean isAppForeground() {
        if (((KeyguardManager) this.context.getSystemService("keyguard")).inKeyguardRestrictedInputMode() == false) goto L6;
        return false;
    L6:
        if (PlatformVersion.isAtLeastLollipop() == true) goto L8;
        SystemClock.sleep(10);
    L8:
        int r0 = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> r2 = ((ActivityManager) this.context.getSystemService("activity")).getRunningAppProcesses();
        if (r2 == null) goto L22;
        Iterator<ActivityManager.RunningAppProcessInfo> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L24;
        ActivityManager.RunningAppProcessInfo r4 = r3.next();
        if (r4.pid != r0) goto L12;
        if (r4.importance != 100) goto L23;
        return true;
    L23:
        return false;
    L24:
        return false;
    L22:
        return false;
    }

    private void showNotification(CommonNotificationBuilder.DisplayNotificationInfo r4) {
        Log.isLoggable("FirebaseMessaging", 3);
        ((NotificationManager) this.context.getSystemService(RemoteMessageConst.NOTIFICATION)).notify(r4.tag, r4.id, r4.notificationBuilder.b());
    }

    @Nullable
    private ImageDownload startImageDownloadInBackground() {
        ImageDownload r0 = ImageDownload.create(this.params.getString("gcm.n.image"));
        if (r0 == null) goto L5;
        r0.start(this.networkIoExecutor);
    L5:
        return r0;
    }

    private void waitForAndApplyImageDownload(NotificationCompat.d r6, @Nullable ImageDownload r7) {
        if (r7 != null) goto L12;
        return;
    L12:
        Bitmap r1 = (Bitmap) Tasks.await(r7.getTask(), 5, TimeUnit.SECONDS);     // Catch: TimeoutException -> L7 InterruptedException -> L8 ExecutionException -> L9
        r6.A(r1);     // Catch: TimeoutException -> L7 InterruptedException -> L8 ExecutionException -> L9
        r6.K(new NotificationCompat.a().r(r1).q(null));     // Catch: TimeoutException -> L7 InterruptedException -> L8 ExecutionException -> L9
    L16:
        return;
    L8:
        Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
        r7.close();
        Thread.currentThread().interrupt();
        return;
    L9:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
        return;
    L7:
        Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
        r7.close();
    }

    boolean handleNotification() {
        if (this.params.getBoolean("gcm.n.noui") == false) goto L6;
        return true;
    L6:
        if (isAppForeground() == false) goto L9;
        return false;
    L9:
        ImageDownload r0 = startImageDownloadInBackground();
        CommonNotificationBuilder.DisplayNotificationInfo r2 = CommonNotificationBuilder.createNotificationInfo(this.context, this.params);
        waitForAndApplyImageDownload(r2.notificationBuilder, r0);
        showNotification(r2);
        return true;
    }
}
