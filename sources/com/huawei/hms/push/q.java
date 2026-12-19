package com.huawei.hms.push;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import java.util.Date;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class q {
    public static int a() {
        if (d() == false) goto L6;
        return 603979776;
    L6:
        return 536870912;
    }

    public static long a(String r11) {
        if (r11 != null) goto L31;
        r11 = "";
    L31:
        Date r3 = new Date();     // Catch: Exception -> L28
        int r4 = (r3.getHours() * 2) + (r3.getMinutes() / 30);     // Catch: Exception -> L28
        String r12 = r11.concat(r11);     // Catch: Exception -> L28
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L28
        r5.append("startIndex is ");     // Catch: Exception -> L28
        r5.append(r4);     // Catch: Exception -> L28
        r5.append(",ap is:");     // Catch: Exception -> L28
        r5.append(r12);     // Catch: Exception -> L28
        r5.append(",length is:");     // Catch: Exception -> L28
        r5.append(r12.length());     // Catch: Exception -> L28
        HMSLog.i("PushSelfShowLog", r5.toString());     // Catch: Exception -> L28
        int r6 = r12.length();     // Catch: Exception -> L28
        int r7 = r4;
    L13:
        if (r7 >= r6) goto L30;
        if (r12.charAt(r7) != '0') goto L16;
        r7 = r7 + 1;
        goto L13
    L16:
        long r9 = ((long) (((r7 - r4) * 30) - (r3.getMinutes() % 30))) * 60000;     // Catch: Exception -> L28
        StringBuilder r13 = new StringBuilder();     // Catch: Exception -> L28
        r13.append("startIndex is:");     // Catch: Exception -> L28
        r13.append(r4);     // Catch: Exception -> L28
        r13.append(" i is:");     // Catch: Exception -> L28
        r13.append(r7);     // Catch: Exception -> L28
        r13.append(" delay:");     // Catch: Exception -> L28
        r13.append(r9);     // Catch: Exception -> L28
        HMSLog.d("PushSelfShowLog", r13.toString());     // Catch: Exception -> L28
        if (r9 >= 0) goto L26;
        return 0;
    L26:
        return r9;
    L30:
        return 0;
    L28:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "error ", e);
        goto L30
    }

    public static Boolean a(Context r2, String r3, Intent r4) {
        int r0 = 0;
        List<ResolveInfo> r5 = r2.getPackageManager().queryIntentActivities(r4, 0);     // Catch: Exception -> L15
        if (r5 == null) goto L18;
        if (r5.size() <= 0) goto L18;
        int r6 = r5.size();     // Catch: Exception -> L15
    L7:
        if (r0 >= r6) goto L18;
        if (r5.get(r0).activityInfo == null) goto L14;
        if (r3.equals(r5.get(r0).activityInfo.applicationInfo.packageName) == false) goto L14;
        return Boolean.TRUE;
    L14:
        r0 = r0 + 1;
    L18:
        return Boolean.FALSE;
    L15:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", e.toString(), e);
        goto L18
    }

    public static String a(Context r1, String r2) {
        PackageManager r3 = r1.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L4
        return r3.getApplicationLabel(r3.getApplicationInfo(r2, TJ.FLAG_FORCESSE3)).toString();
    L4:
        HMSLog.i("PushSelfShowLog", "get the app name of package:" + r2 + " failed.");
        return null;
    }

    public static void a(Context r2, int r3) {
        if (r2 != null) goto L14;
        HMSLog.e("PushSelfShowLog", "context is null");
        return;
    L14:
        NotificationManager r4 = (NotificationManager) r2.getSystemService(RemoteMessageConst.NOTIFICATION);     // Catch: Exception -> L11
        if (r4 == null) goto L16;
        r4.cancel(r3);     // Catch: Exception -> L11
        return;
    L16:
        return;
    L11:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "removeNotifiCationById err:" + e.toString());
    }

    public static void a(Context r4, Intent r5) {
        int r6 = r5.getIntExtra("selfshow_auto_clear_id", 0);     // Catch: Exception -> L21
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L21
        r1.append("setDelayAlarm(cancel) alarmNotityId ");     // Catch: Exception -> L21
        r1.append(r6);     // Catch: Exception -> L21
        HMSLog.d("PushSelfShowLog", r1.toString());     // Catch: Exception -> L21
        if (r6 != 0) goto L10;
        return;
    L10:
        Intent r2 = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");     // Catch: Exception -> L21
        r2.setPackage(r4.getPackageName()).setFlags(32);     // Catch: Exception -> L21
        AlarmManager r3 = (AlarmManager) r4.getSystemService("alarm");     // Catch: Exception -> L21
        PendingIntent r7 = PendingIntent.getBroadcast(r4, r6, r2, a());     // Catch: Exception -> L21
        if (r7 == null) goto L19;
        if (r3 == null) goto L19;
        HMSLog.d("PushSelfShowLog", "alarm cancel");     // Catch: Exception -> L21
        r3.cancel(r7);     // Catch: Exception -> L21
    L24:
        return;
    L19:
        HMSLog.d("PushSelfShowLog", "alarm not exist");     // Catch: Exception -> L21
    L21:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "cancelAlarm err:" + e.toString());
    }

    public static void a(Context r6, Intent r7, long r8) {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L13
        r1.append("enter setAPDelayAlarm(interval:");     // Catch: Exception -> L13
        r1.append(r8);     // Catch: Exception -> L13
        r1.append("ms.");     // Catch: Exception -> L13
        HMSLog.d("PushSelfShowLog", r1.toString());     // Catch: Exception -> L13
        AlarmManager r2 = (AlarmManager) r6.getSystemService("alarm");     // Catch: Exception -> L13
        if (r2 == null) goto L18;
        r2.set(0, System.currentTimeMillis() + r8, PendingIntent.getBroadcast(r6, (int) (System.currentTimeMillis() / 1000), r7, b()));     // Catch: Exception -> L13
        return;
    L18:
        return;
    L13:
        e = move-exception;
        HMSLog.w("PushSelfShowLog", "set DelayAlarm error" + e.toString());
    }

    public static boolean a(Context r1) {
        return "com.huawei.hwid".equals(r1.getPackageName());
    }

    public static int b() {
        if (c() == false) goto L6;
        return 67108864;
    L6:
        return 134217728;
    }

    public static Intent b(Context r0, String r1) {
        return r0.getPackageManager().getLaunchIntentForPackage(r1);
    L5:
        HMSLog.w("PushSelfShowLog", r1 + " not have launch activity");
        return null;
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean c(Context r2, String r3) {
        if (r2 == null) goto L17;
        if (r3 == null) goto L17;
        if ("".equals(r3) == true) goto L17;
        if (r2.getPackageManager().getApplicationInfo(r3, Segment.SIZE) != null) goto L12;
        return false;
    L12:
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L18
        r1.append(r3);     // Catch: Exception -> L18
        r1.append(" is installed");     // Catch: Exception -> L18
        HMSLog.d("PushSelfShowLog", r1.toString());     // Catch: Exception -> L18
        return true;
    L17:
        return false;
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e() {
        return true;
    }
}
