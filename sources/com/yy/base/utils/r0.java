package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class r0 {
    private static volatile boolean a;
    private static volatile boolean b;

    static {
    }

    @SuppressLint({"NewApi"})
    public static synchronized boolean a(Context r12) {
        monitor-enter(r0.class);
        int r1 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L29
        if (a == false) goto L9;
        boolean r13 = b;     // Catch: Throwable -> L29
        monitor-exit(r0.class);
        return r13;
    L9:
        boolean r2 = true;
        a = true;     // Catch: Throwable -> L29
        com.yy.base.a.l("NotificationsUtils", "start!", new Object[0]);     // Catch: Throwable -> L29
        if (r1 < 24) goto L32;
        b = androidx.core.app.u0.d(r12).a();     // Catch: Throwable -> L29
        com.yy.base.a.l("NotificationsUtils", "end!", new Object[0]);     // Catch: Throwable -> L29
        boolean r14 = b;     // Catch: Throwable -> L29
        monitor-exit(r0.class);
        return r14;
    L32:
        ApplicationInfo r3 = r12.getApplicationInfo();     // Catch: Exception -> L22 Throwable -> L29
        String r4 = r12.getApplicationContext().getPackageName();     // Catch: Exception -> L22 Throwable -> L29
        int r5 = r3.uid;     // Catch: Exception -> L22 Throwable -> L29
        Class<?> r6 = Class.forName(AppOpsManager.class.getName());     // Catch: Exception -> L22 Throwable -> L29
        Class<?> r9 = Integer.TYPE;     // Catch: Exception -> L22 Throwable -> L29
        Method r7 = r6.getMethod("checkOpNoThrow", new Class[]{r9, r9, String.class});     // Catch: Exception -> L22 Throwable -> L29
        int r8 = ((Integer) r6.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue();     // Catch: Exception -> L22 Throwable -> L29
        com.yy.base.a.l("NotificationsUtils", "end!", new Object[0]);     // Catch: Exception -> L22 Throwable -> L29
        if (((Integer) r7.invoke(q1.d(r12), new Object[]{Integer.valueOf(r8), Integer.valueOf(r5), r4})).intValue() == 0) goto L19;
        r2 = false;
    L19:
        b = r2;     // Catch: Exception -> L22 Throwable -> L29
        boolean r15 = b;     // Catch: Exception -> L22 Throwable -> L29
        monitor-exit(r0.class);
        return r15;
    L22:
        e = move-exception;
        if (com.yy.base.a.b == false) goto L26;
        com.yy.base.a.d("NotificationsUtils", e);     // Catch: Throwable -> L29
    L26:
        com.yy.base.a.l("NotificationsUtils", "end!", new Object[0]);     // Catch: Throwable -> L29
        b = false;     // Catch: Throwable -> L29
        return b;
    L29:
        th = move-exception;
        throw th;
    }

    public static void b(Context r4) {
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

    public static synchronized void c() {
        monitor-enter(r0.class);
        a = false;     // Catch: Throwable -> L8
        monitor-exit(r0.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
