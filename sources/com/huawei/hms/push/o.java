package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.push.TransActivity;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    public static int a;

    public static Notification a(Context r3, k r4, int[] r5) {
        Notification.Builder r0 = new Notification.Builder(r3);
        if (m.a(r4) != n.b) goto L5;
        m.a(r0, r4.g(), r4);
    L5:
        l.a(r3, r0, r4);
        b(r4, r0);
        d(r4, r0);
        a(r3, r4, r0);
        a(r0);
        a(r4, r0);
        c(r4, r0);
        r0.setContentIntent(c(r3, r4, r5));
        r0.setDeleteIntent(b(r3, r4, r5));
        if (Build.VERSION.SDK_INT < 26) goto L8;
        androidx.browser.trusted.g.a(r0, "HwPushChannelID");
    L8:
        b(r3, r0, r4);
        a(r3, r0, r4);
        return r0.build();
    }

    public static Intent a(Context r3, k r4, int[] r5, String r6, int r7) {
        Intent r0 = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        r0.putExtra("selfshow_info", r4.o()).putExtra("selfshow_token", r4.y()).putExtra("selfshow_event_id", r6).putExtra("selfshow_notify_id", r5[0]).putExtra("selfshow_auto_clear_id", r5[3]).setPackage(r3.getPackageName()).setFlags(r7);
        return r0;
    }

    public static void a(Notification.Builder r2) {
        r2.setShowWhen(true);
        r2.setWhen(System.currentTimeMillis());
    }

    @SuppressLint({"NewApi"})
    public static void a(Context r3, Notification.Builder r4, k r5) {
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) goto L5;
        return;
    L5:
        if (q.a(r3) == false) goto L14;
        Bundle r0 = new Bundle();
        String r6 = r5.k();
        HMSLog.i("PushSelfShowLog", "the package name of notification is:" + r6);
        if (TextUtils.isEmpty(r6) == true) goto L11;
        String r7 = q.a(r3, r6);
        HMSLog.i("PushSelfShowLog", "the app name is:" + r7);
        if (r7 == null) goto L11;
        r0.putCharSequence("android.extraAppName", r7);
    L11:
        r4.setExtras(r0);
        return;
    }

    public static void a(Context r4, Intent r5, long r6, int r8) {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L13
        r1.append("enter setDelayAlarm(interval:");     // Catch: Exception -> L13
        r1.append(r6);     // Catch: Exception -> L13
        r1.append("ms.");     // Catch: Exception -> L13
        HMSLog.d("PushSelfShowLog", r1.toString());     // Catch: Exception -> L13
        AlarmManager r2 = (AlarmManager) r4.getSystemService("alarm");     // Catch: Exception -> L13
        if (r2 == null) goto L18;
        r2.set(0, System.currentTimeMillis() + r6, PendingIntent.getBroadcast(r4, r8, r5, q.b()));     // Catch: Exception -> L13
        return;
    L18:
        return;
    L13:
        e = move-exception;
        HMSLog.w("PushSelfShowLog", "set DelayAlarm error." + e.toString());
    }

    public static synchronized void a(Context r9, k r10) {
        monitor-enter(o.class);
        if (r9 != null) goto L43;
    L41:
        monitor-exit(o.class);
        return;
    L43:
    L38:
        th = move-exception;
        throw th;
    L6:
        if (a(r10) == true) goto L41;
        HMSLog.d("PushSelfShowLog", "showNotification, the msg id = " + r10.p());     // Catch: Throwable -> L38
        if (a != 0) goto L12;
        a = (r9.getPackageName() + System.currentTimeMillis()).hashCode();     // Catch: Throwable -> L38
    L12:
        if (TextUtils.isEmpty(r10.l()) == false) goto L21;
        String r1 = r10.q();     // Catch: Throwable -> L38
        if (TextUtils.isEmpty(r1) == true) goto L17;
        int r2 = r1.hashCode();     // Catch: Throwable -> L38
        r10.a(r2);     // Catch: Throwable -> L38
        HMSLog.d("PushSelfShowLog", "notification msgTag = " + r2);     // Catch: Throwable -> L38
    L17:
        if (r10.s() == (-1)) goto L20;
        int r3 = r10.s();     // Catch: Throwable -> L38
        int r4 = (r10.k() + System.currentTimeMillis()).hashCode();     // Catch: Throwable -> L38
        int r5 = r4 + 1;     // Catch: Throwable -> L38
        String r6 = r10.s() + r10.k() + r9.getPackageName();     // Catch: Throwable -> L38
    L19:
        int r7 = r6.hashCode();     // Catch: Throwable -> L38
    L22:
        HMSLog.d("PushSelfShowLog", "notifyId:" + r3 + ",openNotifyId:" + r4 + ",delNotifyId:" + r5 + ",alarmNotifyId:" + r7);     // Catch: Throwable -> L38
        int[] r8 = new int[4];     // Catch: Throwable -> L38
        r8[0] = r3;     // Catch: Throwable -> L38
        r8[1] = r4;     // Catch: Throwable -> L38
        r8[2] = r5;     // Catch: Throwable -> L38
        if (r10.f() > 0) goto L26;
        r7 = 0;
    L26:
        r8[3] = r7;     // Catch: Throwable -> L38
        Notification r11 = null;
        if (q.e() == false) goto L29;
        r11 = a(r9, r10, r8);     // Catch: Throwable -> L38
    L29:
        NotificationManager r12 = (NotificationManager) r9.getSystemService(RemoteMessageConst.NOTIFICATION);     // Catch: Throwable -> L38
        if (r12 == null) goto L36;
        if (r11 == null) goto L36;
        if (Build.VERSION.SDK_INT < 26) goto L35;
        androidx.browser.trusted.c.a(r12, new NotificationChannel("HwPushChannelID", r9.getString(ResourceLoaderUtil.getStringId("hms_push_channel")), 3));     // Catch: Throwable -> L38
    L35:
        r12.notify(r3, r11);     // Catch: Throwable -> L38
        d(r9, r10, r8);     // Catch: Throwable -> L38
        e.a(r9, r10.p(), r10.b(), "100");     // Catch: Throwable -> L38
    L36:
        monitor-exit(o.class);
        return;
    L20:
        r3 = a + 1;     // Catch: Throwable -> L38
        r4 = r3 + 1;     // Catch: Throwable -> L38
        r5 = r4 + 1;     // Catch: Throwable -> L38
        r7 = r5 + 1;     // Catch: Throwable -> L38
        a = r7;     // Catch: Throwable -> L38
        goto L22
    L21:
        r3 = (r10.l() + r10.k()).hashCode();     // Catch: Throwable -> L38
        r4 = a + 1;     // Catch: Throwable -> L38
        r5 = r4 + 1;     // Catch: Throwable -> L38
        a = r5;     // Catch: Throwable -> L38
        r6 = r10.l() + r10.k() + r9.getPackageName();     // Catch: Throwable -> L38
        goto L19
    }

    public static void a(Context r0, k r1, Notification.Builder r2) {
        Bitmap r3 = l.a(r0, r1);
        if (r3 == null) goto L6;
        r2.setLargeIcon(r3);
        return;
    }

    public static void a(k r2, Notification.Builder r3) {
        boolean r1 = true;
        if (r2.e() == 1) goto L6;
        r1 = false;
    L6:
        r3.setAutoCancel(r1);
        r3.setOngoing(false);
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean a(k r1) {
        if (r1 != null) goto L4;
    L9:
        return true;
    L4:
        if (TextUtils.isEmpty(r1.u()) == true) goto L6;
    L8:
        return false;
    L6:
        if (TextUtils.isEmpty(r1.j()) == false) goto L8;
        goto L8
    }

    public static PendingIntent b(Context r2, k r3, int[] r4) {
        Intent r5 = a(r2, r3, r4, "2", 268435456);
        if (a() == false) goto L7;
        r5.setClass(r2, TransActivity.class);
        r5.setFlags(268468224);
        return PendingIntent.getActivity(r2, r4[2], r5, q.b());
    L7:
        return PendingIntent.getBroadcast(r2, r4[2], r5, q.b());
    }

    @SuppressLint({"NewApi"})
    public static void b(Context r1, Notification.Builder r2, k r3) {
        if ("com.huawei.android.pushagent".equals(r1.getPackageName()) == false) goto L8;
        Bundle r4 = new Bundle();
        String r5 = r3.k();
        if (TextUtils.isEmpty(r5) == true) goto L9;
        r4.putString("hw_origin_sender_package_name", r5);
        r2.setExtras(r4);
        return;
    L9:
        return;
    }

    public static void b(k r1, Notification.Builder r2) {
        String r3 = r1.t();
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r2.setSubText(r3);
        return;
    }

    public static PendingIntent c(Context r2, k r3, int[] r4) {
        Intent r5 = a(r2, r3, r4, "1", 268435456);
        if (a() == false) goto L7;
        r5.setClass(r2, TransActivity.class);
        r5.setFlags(268468224);
        return PendingIntent.getActivity(r2, r4[1], r5, q.b());
    L7:
        return PendingIntent.getBroadcast(r2, r4[1], r5, q.b());
    }

    public static void c(k r0, Notification.Builder r1) {
        r1.setTicker(r0.x());
    }

    public static void d(Context r3, k r4, int[] r5) {
        HMSLog.i("PushSelfShowLog", "setAutoClear time is: " + r4.f());
        if (r4.f() > 0) goto L5;
        return;
    L5:
        a(r3, a(r3, r4, r5, "-1", 32), r4.f(), r5[3]);
    }

    public static void d(k r2, Notification.Builder r3) {
        String r0 = r2.u();
        String r4 = r2.j();
        if (TextUtils.isEmpty(r4) == false) goto L6;
        r3.setContentText(r0);
        return;
    L6:
        r3.setContentText(r4);
        if (TextUtils.isEmpty(r0) == true) goto L10;
        r3.setContentTitle(r0);
        return;
    }
}
