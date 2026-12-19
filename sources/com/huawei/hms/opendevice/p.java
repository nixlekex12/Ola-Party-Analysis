package com.huawei.hms.opendevice;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p {
    public static String a;

    public static String a() {
    L45:
        String r1 = "get current app processes IOException!";
    L46:
        HMSLog.e("CommFun", r1);
        return "";
    L43:
        e = move-exception;
        r1 = "get current app processes exception!" + e.getMessage();
        goto L46
    L5:
        FileInputStream r2 = new FileInputStream("/proc/self/cmdline");     // Catch: Exception -> L43 IOException -> L45
        InputStreamReader r3 = new InputStreamReader(r2, StandardCharsets.UTF_8);     // Catch: Throwable -> L35
        BufferedReader r4 = new BufferedReader(r3);     // Catch: Throwable -> L27
        String r5 = r4.readLine();     // Catch: Throwable -> L19
        if (r5 == null) goto L15;
        String r6 = r5.trim();     // Catch: Throwable -> L19
        r4.close();     // Catch: Throwable -> L27
        r3.close();     // Catch: Throwable -> L35
        r2.close();     // Catch: Exception -> L43 IOException -> L45
        return r6;
    L15:
        r4.close();     // Catch: Throwable -> L27
        r3.close();     // Catch: Throwable -> L35
        r2.close();     // Catch: Exception -> L43 IOException -> L45
        return "";
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L24
    L26:
        throw th;     // Catch: Throwable -> L27
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L32
    L34:
        throw th;     // Catch: Throwable -> L35
    L32:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        r2.close();     // Catch: Throwable -> L40
    L42:
        throw th;     // Catch: Exception -> L43 IOException -> L45
    L40:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L43 IOException -> L45
        goto L42
    }

    public static String a(Context r1) {
        if (TextUtils.isEmpty(a) == false) goto L5;
        String r2 = b(r1);
        a = r2;
        if (TextUtils.isEmpty(r2) == false) goto L9;
        String r3 = a();
        a = r3;
        return r3;
    L9:
        return a;
    L5:
        return a;
    }

    public static String b(Context r5) {
        ActivityManager r6 = (ActivityManager) r5.getSystemService("activity");
        if (r6 != null) goto L5;
        return "";
    L5:
        List<ActivityManager.RunningAppProcessInfo> r7 = r6.getRunningAppProcesses();
        if (r7 != null) goto L8;
    L20:
        HMSLog.w("CommFun", "get running app processes null!");
        return "";
    L8:
        if (r7.size() == 0) goto L20;
        int r2 = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> r8 = r7.iterator();
    L12:
        if (r8.hasNext() == false) goto L19;
        ActivityManager.RunningAppProcessInfo r3 = r8.next();
        if (r3.pid != r2) goto L12;
        if (r3.processName == null) goto L12;
        HMSLog.i("CommFun", "info.pid -> " + r3.pid + ", info.processName -> " + r3.processName);
        return r3.processName;
    L19:
        return "";
    }

    public static boolean b() {
        int r0 = HwBuildEx.VERSION.EMUI_SDK_INT;
        HMSLog.d("CommFun", "Emui Api Level:" + r0);
        if (r0 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static String c(Context r2) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        String r3 = androidx.core.content.f.a(androidx.core.content.e.a(r2)) + "";
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        HMSLog.e("CommFun", "get storage root path of the current user failed.");
    L9:
        return r3;
    L5:
        r3 = r2.getFilesDir().getParent();
        goto L7
    }

    public static long d(Context r2) {
    L6:
        HMSLog.e("CommFun", "get nc versionCode error");
        return -1;
    L4:
        return r2.getPackageManager().getPackageInfo("com.huawei.android.pushagent", 16384).versionCode;
    }

    public static boolean e(Context r4) {
        if (b() == true) goto L5;
        return false;
    L5:
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 21) goto L7;
        return false;
    L7:
        if (d(r4) >= 110001400) goto L13;
        return true;
    L13:
        return false;
    }
}
