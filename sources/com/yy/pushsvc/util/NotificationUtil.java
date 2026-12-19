package com.yy.pushsvc.util;

import android.annotation.SuppressLint;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import androidx.core.app.u0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationUtil {
    private static final String OP_POST_NOTIFICATION = "OP_POST_NOTIFICATION";
    private static volatile boolean sHasTest;
    private static volatile boolean sSsNotificationEnabled;

    static {
    }

    public NotificationUtil() {
    }

    public static void cancelNotification(Context r1, int r2) {
        ((NotificationManager) r1.getSystemService(RemoteMessageConst.NOTIFICATION)).cancel(r2);
    }

    public static void collapseStatusBar(Context r4) {
        Object r5 = r4.getSystemService("statusbar");     // Catch: Throwable -> L4
        Method r0 = r5.getClass().getMethod("collapsePanels", new Class[0]);     // Catch: Throwable -> L4
        r0.setAccessible(true);     // Catch: Throwable -> L4
        r0.invoke(r5, new Object[0]);     // Catch: Throwable -> L4
        return;
    }

    public static int createNotificationId(long r3) {
        if (r3 < 2147483647L) goto L10;
        return (int) (r3 % 2147483647L);
    L8:
        return (int) r3;
    L10:
        return (int) r3;
    }

    public static int getNotificationStatus(Context r12) {
        ApplicationInfo r3 = r12.getApplicationInfo();     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        String r4 = r12.getApplicationContext().getPackageName();     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        int r5 = r3.uid;     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        Class<?> r6 = Class.forName(AppOpsManager.class.getName());     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        Class<?> r9 = Integer.TYPE;     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        Method r7 = r6.getMethod("checkOpNoThrow", new Class[]{r9, r9, String.class});     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        int r8 = ((Integer) r6.getDeclaredField(OP_POST_NOTIFICATION).get(Integer.class)).intValue();     // Catch: Throwable -> L7 IllegalAccessException -> L9 Throwable -> L11 NoSuchFieldException -> L13 NoSuchMethodException -> L15 ClassNotFoundException -> L17
        if (((Integer) r7.invoke(r12.getSystemService("appops"), new Object[]{Integer.valueOf(r8), Integer.valueOf(r5), r4})).intValue() != 0) goto L6;
        return 1;
    L6:
        return 0;
    L11:
        e = move-exception;
        Log.e("NotificationsUtils", "printStackTrace", e);
        return 2;
    }

    @SuppressLint({"NewApi"})
    public static boolean isNotificationEnabled(Context r10) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return u0.d(r10).a();
    L7:
        if (sHasTest == true) goto L9;
        boolean r0 = true;
        sHasTest = true;
        ApplicationInfo r2 = r10.getApplicationInfo();     // Catch: Throwable -> L17
        String r3 = r10.getApplicationContext().getPackageName();     // Catch: Throwable -> L17
        int r4 = r2.uid;     // Catch: Throwable -> L17
        Class<?> r5 = Class.forName(AppOpsManager.class.getName());     // Catch: Throwable -> L17
        Class<?> r8 = Integer.TYPE;     // Catch: Throwable -> L17
        if (((Integer) r5.getMethod("checkOpNoThrow", new Class[]{r8, r8, String.class}).invoke(r10.getSystemService("appops"), new Object[]{Integer.valueOf(((Integer) r5.getDeclaredField(OP_POST_NOTIFICATION).get(Integer.class)).intValue()), Integer.valueOf(r4), r3})).intValue() == 0) goto L15;
        r0 = false;
    L15:
        sSsNotificationEnabled = r0;     // Catch: Throwable -> L17
        return sSsNotificationEnabled;
    L17:
        th = move-exception;
        PushLog.inst().log("isNotificationEnabled," + th);
        sSsNotificationEnabled = false;
        return sSsNotificationEnabled;
    L9:
        return sSsNotificationEnabled;
    }

    public static void openNotificationSetting(Context r4) {
        Intent r0 = r4.getPackageManager().getLaunchIntentForPackage("com.iqoo.secure");
        if (r0 == null) goto L6;
        r4.startActivity(r0);
        return;
    L6:
        Intent r1 = r4.getPackageManager().getLaunchIntentForPackage("com.oppo.safe");
        if (r1 == null) goto L10;
        r4.startActivity(r1);
        return;
    L10:
        Intent r2 = new Intent();
        int r3 = Build.VERSION.SDK_INT;
        r2.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        if (r3 < 26) goto L13;
        r2.putExtra("android.provider.extra.APP_PACKAGE", r4.getPackageName());
    L14:
        r4.startActivity(r2);
        return;
    L13:
        r2.putExtra("app_package", r4.getPackageName());
        r2.putExtra("app_uid", r4.getApplicationInfo().uid);
        goto L14
    }

    public static void resetHasTestFlag() {
        sHasTest = false;
    }
}
