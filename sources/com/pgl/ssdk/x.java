package com.pgl.ssdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    private static int a = -1;
    private static int b = -1;

    private static boolean a(Context r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        List<ActivityManager.AppTask> r4 = ((ActivityManager) r3.getSystemService("activity")).getAppTasks();
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (r4.isEmpty() == true) goto L18;
        Iterator<ActivityManager.AppTask> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        ActivityManager.AppTask r1 = r5.next();
        if (r1.getTaskInfo() == null) goto L11;
        if (a(r1.getTaskInfo().baseIntent) == false) goto L11;
        return true;
    }

    private static boolean a(Intent r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if ((r2.getFlags() & 8388608) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static void b(Context r5) {
        if (a != (-1)) goto L5;
    L6:
        d(r5);     // Catch: Throwable -> L14
    L8:
        if (a(r5) == false) goto L10;
        a++;     // Catch: Throwable -> L14
    L10:
        b++;     // Catch: Throwable -> L14
        if (a == 0) goto L17;
        e(r5);     // Catch: Throwable -> L14
        com.pgl.ssdk.ces.a.meta(160, null, new int[]{a, b});     // Catch: Throwable -> L14
        return;
    L17:
        return;
    L5:
        if (b != (-1)) goto L8;
    }

    public static int c(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionCode;
    L8:
        return 0;
    }

    private static void d(Context r3) {
        String r0 = L.a(r3, "hac_date", null);
        if (TextUtils.isEmpty(r0) == true) goto L19;
        SimpleDateFormat r1 = new SimpleDateFormat("yyyy-MM-dd");
        r1.setTimeZone(TimeZone.getTimeZone("GMT"));
        if (r0.equals(r1.format(new Date())) == false) goto L19;
        SharedPreferences r2 = L.a(r3);
        if (r2 == null) goto L9;
        int r4 = r2.getInt("hac", -1);
    L10:
        SharedPreferences r5 = L.a(r3);
        if (r5 == null) goto L13;
        int r6 = r5.getInt("tac", -1);
    L14:
        if (r4 == (-1)) goto L19;
        if (r6 == (-1)) goto L19;
        a = r4;
    L17:
        b = r6;
        return;
    L13:
        r6 = -1;
        goto L14
    L9:
        r4 = -1;
    L19:
        r6 = 0;
        a = 0;
        goto L17
    }

    private static void e(Context r3) {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd");
        r0.setTimeZone(TimeZone.getTimeZone("GMT"));
        L.b(r3, "hac_date", r0.format(new Date()));
        int r1 = a;
        SharedPreferences r2 = L.a(r3);
        if (r2 == null) goto L5;
        r2.edit().putInt("hac", r1).apply();
    L5:
        int r4 = b;
        SharedPreferences r5 = L.a(r3);
        if (r5 == null) goto L9;
        r5.edit().putInt("tac", r4).apply();
        return;
    }
}
