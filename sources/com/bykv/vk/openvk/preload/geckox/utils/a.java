package com.bykv.vk.openvk.preload.geckox.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static String a;

    public static String a() {
        if (Build.VERSION.SDK_INT < 28) goto L12;
        return androidx.work.impl.utils.h.a();
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L12:
        return null;
    }

    public static String a(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionName;
    L4:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "getVersion:", e);
        return "null";
    }

    public static String b() {
        Method r1 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L7
        r1.setAccessible(true);     // Catch: Throwable -> L7
        Object r2 = r1.invoke(null, new Object[0]);     // Catch: Throwable -> L7
        if ((r2 instanceof String) == false) goto L12;
        return (String) r2;
    L12:
        return null;
    L7:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    public static String b(Context r3) {
        PackageManager r1 = r3.getPackageManager();     // Catch: Throwable -> L8
        ApplicationInfo r4 = r1.getApplicationInfo(r3.getPackageName(), 0);     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4.loadLabel(r1).toString();
    L8:
        th = move-exception;
        GeckoLogger.w("gecko-debug-tag", "getApplicationName:", th);
        return "";
    }

    public static String c(Context r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r1 = Process.myPid();
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");
        if (r5 == null) goto L16;
        List<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses();
        if (r6 == null) goto L16;
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L16;
        ActivityManager.RunningAppProcessInfo r2 = r7.next();
        if (r2.pid != r1) goto L11;
        return r2.processName;
    L16:
        return null;
    }
}
