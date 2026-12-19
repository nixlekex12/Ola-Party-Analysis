package com.huawei.hms.framework.common;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityUtil {
    private static final String TAG = "ActivityUtil";

    public ActivityUtil() {
    }

    public static PendingIntent getActivities(Context r2, int r3, Intent[] r4, int r5) {
        if (r2 != null) goto L11;
        Logger.w(TAG, "context is null");
        return null;
    L11:
        return PendingIntent.getActivities(r2, r3, r4, r5);
    L8:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return null;
    }

    public static boolean isForeground(Context r5) {
        if (r5 == null) goto L23;
        ActivityManager r1 = (ActivityManager) ContextCompat.getSystemService(r5, "activity");
        if (r1 == null) goto L35;
        List<ActivityManager.RunningAppProcessInfo> r2 = null;
        r2 = r1.getRunningAppProcesses();     // Catch: RuntimeException -> L9
    L11:
        if (r2 == null) goto L36;
        Iterator<ActivityManager.RunningAppProcessInfo> r3 = r2.iterator();
    L14:
        if (r3.hasNext() == false) goto L37;
        ActivityManager.RunningAppProcessInfo r4 = r3.next();
        String r6 = r4.processName;
        if (r6 == null) goto L14;
        if (r6.equals(r5.getPackageName()) == false) goto L14;
        if (r4.importance != 100) goto L14;
        Logger.v(TAG, "isForeground true");
        return true;
    L37:
        return false;
    L36:
        return false;
    L9:
        e = move-exception;
        Logger.w(TAG, "activityManager getRunningAppProcesses occur exception: ", e);
        goto L11
    L35:
        return false;
    L23:
        return false;
    }
}
