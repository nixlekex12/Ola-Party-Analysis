package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.huawei.hms.api.ConnectionResult;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class br {
    private static int a(Map<String, String> r1) {
        return Math.max(0, com.xiaomi.channel.commonutils.android.k.a(r1.get("notification_top_period"), 0));
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static Notification a(Notification r4, int r5, String r6, aq r7) {
        if (r4 != null) goto L5;
        List<StatusBarNotification> r8 = r7.m646b();
        if (r8 == null) goto L27;
        Iterator<StatusBarNotification> r9 = r8.iterator();
    L13:
        if (r9.hasNext() == false) goto L28;
        StatusBarNotification r10 = r9.next();
        Notification r2 = r10.getNotification();
        String r3 = r2.extras.getString("message_id");
        if (r5 != r10.getId()) goto L13;
        if (r6.equals(r3) == false) goto L13;
        return r2;
    L28:
        return null;
    L27:
        return null;
    L5:
        if (r6.equals(r4.extras.getString("message_id")) == true) goto L26;
        r4 = null;
    L26:
        return r4;
    }

    private static com.xiaomi.push.o.a a(Context r7, String r8, int r9, String r10, Notification r11) {
        return new bs(r9, r10, r7, r8, r11);
    }

    static /* synthetic */ String a(int r0, String r1) {
        return b(r0, r1);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m670a(Context r3, String r4, int r5, String r6, Notification r7) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r3) == false) goto L9;
        if (r7 != null) goto L6;
        return;
    L6:
        if (r7.extras.getBoolean("mipush_n_top_flag", false) == false) goto L11;
        c(r3, r4, r5, r6, r7);
        return;
    L11:
        return;
    }

    static void a(Context r2, Map<String, String> r3, com.xiaomi.push.ay r4, long r5) {
        if (r3 == null) goto L18;
        if (r4 != null) goto L6;
        return;
    L6:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r2) == true) goto L8;
        return;
    L8:
        if (m671a(r3) == false) goto L20;
        int r6 = a(r3);
        int r7 = b(r3);
        if (r6 <= 0) goto L16;
        if (r7 > r6) goto L16;
        r4.setPriority(2);
        Bundle r0 = new Bundle();
        r0.putLong("mipush_org_when", r5);
        r0.putBoolean("mipush_n_top_flag", true);
        if (r7 <= 0) goto L15;
        r0.putInt("mipush_n_top_fre", r7);
    L15:
        r0.putInt("mipush_n_top_prd", r6);
        r4.a(r0);
        return;
    L16:
        com.xiaomi.channel.commonutils.logger.b.d("set top notification failed - period:" + r6 + " frequency:" + r7);
        return;
    L20:
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m671a(Map<String, String> r2) {
        String r3 = r2.get("notification_top_repeat");
        if (TextUtils.isEmpty(r3) == true) goto L5;
        boolean r4 = Boolean.parseBoolean(r3);
        com.xiaomi.channel.commonutils.logger.b.c("top notification' repeat is " + r4);
        return r4;
    L5:
        return false;
    }

    private static int b(Map<String, String> r1) {
        return Math.max(0, com.xiaomi.channel.commonutils.android.k.a(r1.get("notification_top_frequency"), 0));
    }

    private static String b(int r2, String r3) {
        return "n_top_update_" + r2 + "_" + r3;
    }

    static /* synthetic */ void b(Context r0, String r1, int r2, String r3, Notification r4) {
        c(r0, r1, r2, r3, r4);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static void c(Context r17, String r18, int r19, String r20, Notification r21) {
        if (r17 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r18) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r20) == false) goto L9;
        return;
    L9:
        if (Build.VERSION.SDK_INT < 26) goto L48;
        aq r4 = aq.a(r17, r18);
        Notification r5 = a(r21, r19, r20, r4);
        if (r5 != null) goto L14;
        return;
    L14:
        if (r21 == null) goto L16;
        boolean r3 = true;
    L18:
        if (r0.a(r5) == 1) goto L20;
        com.xiaomi.push.z.a(r5, "mGroupAlertBehavior", 1);
    L20:
        long r8 = System.currentTimeMillis();
        long r10 = r5.extras.getLong("mipush_org_when", 0);
        int r6 = r5.extras.getInt("mipush_n_top_fre", 0);
        int r14 = r5.extras.getInt("mipush_n_top_prd", 0);
        if (r14 <= 0) goto L45;
        if (r14 < r6) goto L46;
        long r15 = ((long) (r14 * 1000)) + r10;
        if (r10 < r8) goto L26;
    L30:
        int r16 = 0;
    L31:
        if (r3 == true) goto L38;
        if (r16 <= 0) goto L34;
        r5.when = r8;
        com.xiaomi.channel.commonutils.logger.b.m189a("update top notification: " + r20);
        r4.a(r19, r5);
        goto L38
    L34:
        Notification.Builder r7 = androidx.browser.trusted.f.a(r17, r5);
        r7.setPriority(0);
        r7.setWhen(r8);
        Bundle r9 = r7.getExtras();
        if (r9 == null) goto L37;
        r9.remove("mipush_n_top_flag");
        r9.remove("mipush_org_when");
        r9.remove("mipush_n_top_fre");
        r9.remove("mipush_n_top_prd");
        r7.setExtras(r9);
    L37:
        com.xiaomi.channel.commonutils.logger.b.m189a("update top notification to common: " + r20);
        r4.a(r19, r7.build());
    L38:
        if (r16 <= 0) goto L47;
        com.xiaomi.channel.commonutils.logger.b.m189a("schedule top notification next update delay: " + r16);
        com.xiaomi.push.o.a(r17).m585a(b(r19, r20));
        com.xiaomi.push.o.a(r17).b(a(r17, r18, r19, r20, null), r16);
        return;
    L47:
        return;
    L26:
        if (r8 >= r15) goto L30;
        if (r6 <= 0) goto L29;
        r16 = (int) Math.min((r15 - r8) / 1000, r6);
        goto L31
    L29:
        r16 = r14;
        goto L31
    L46:
        return;
    L45:
        return;
    L16:
        r3 = false;
        goto L18
    }
}
