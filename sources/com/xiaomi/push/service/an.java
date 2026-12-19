package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.db;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
class an {
    private static an a;

    private class a {
        final /* synthetic */ an a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        List<b> f684a;
        List<b> b;

        private a(an r1) {
            this.a = r1;
            this.f684a = new ArrayList();
            this.b = new ArrayList();
        }

        /* synthetic */ a(an r1, ao r2) {
            this(r1);
        }
    }

    private class b {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f685a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final /* synthetic */ an f686a;

        public b(an r1, int r2, Notification r3) {
            this.f686a = r1;
            this.a = r2;
            this.f685a = r3;
        }

        public String toString() {
            return "id:" + this.a;
        }
    }

    static {
        a = new an();
    }

    private an() {
    }

    private int a(String r3, String r4) {
        return ("GroupSummary" + r3 + r4).hashCode();
    }

    public static an a() {
        return a;
    }

    private String a(Notification r2) {
        if (r2 == null) goto L7;
        Bundle r3 = r2.extras;
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.getString("push_src_group_name");
    L7:
        return null;
    }

    private List<StatusBarNotification> a(aq r3) {
        if (r3 == null) goto L5;
        List<StatusBarNotification> r4 = r3.m646b();
    L6:
        if (r4 != null) goto L8;
    L11:
        return null;
    L8:
        if (r4.size() == 0) goto L11;
        return r4;
    L5:
        r4 = null;
        goto L6
    }

    private void a(Context r8, int r9, Notification r10, boolean r11) {
        String r0 = ar.c(r10);
        if (TextUtils.isEmpty(r0) == false) goto L7;
        String r12 = "group auto not extract pkg from notification:" + r9;
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a(r12);
        return;
    L7:
        List<StatusBarNotification> r1 = a(aq.a(r8, r0));
        if (r1 != null) goto L10;
        r12 = "group auto not get notifications";
        goto L5
    L10:
        String r2 = b(r10);
        HashMap r3 = new HashMap();
        Iterator<StatusBarNotification> r4 = r1.iterator();
    L12:
        if (r4.hasNext() == false) goto L19;
        StatusBarNotification r5 = r4.next();
        if (r5.getNotification() == null) goto L12;
        if (r5.getId() == r9) goto L12;
        a(r3, r5);
        goto L12
    L19:
        Iterator<Map.Entry<String, a>> r6 = r3.entrySet().iterator();
    L21:
        if (r6.hasNext() == false) goto L44;
        Map.Entry<String, a> r7 = r6.next();
        String r13 = r7.getKey();
        if (TextUtils.isEmpty(r13) == true) goto L21;
        a r14 = r7.getValue();
        if (r11 == true) goto L28;
    L36:
        int r15 = r14.f684a.size();
        if (r14.b.size() <= 0) goto L38;
        if (r15 > 0) goto L21;
        a(r8, r0, r13);
        goto L21
    L38:
        if (r11 == false) goto L21;
        if (r15 < 2) goto L21;
        a(r8, r0, r13, r14.f684a.get(0).f685a);
        goto L21
    L28:
        if (r13.equals(r2) == false) goto L36;
        if (m635b(r10) == true) goto L36;
        b r16 = new b(this, r9, r10);
        if (m634a(r10) == false) goto L34;
        List<b> r17 = r14.b;
    L35:
        r17.add(r16);
        goto L36
    L34:
        r17 = r14.f684a;
        goto L35
    }

    private void a(Context r3, String r4, String r5) {
        com.xiaomi.channel.commonutils.logger.b.b("group cancel summary:" + r5);
        aq.a(r3, r4).a(a(r4, r5));
    }

    private void a(Context r7, String r8, String r9, Notification r10) {
    L26:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("group show summary error " + e);
        return;
    L4:
        if (TextUtils.isEmpty(r9) == false) goto L7;
        com.xiaomi.channel.commonutils.logger.b.m189a("group show summary group is null");     // Catch: Exception -> L26
        return;
    L7:
        int r2 = ar.a(r7, r8);     // Catch: Exception -> L26
        if (r2 != 0) goto L11;
        com.xiaomi.channel.commonutils.logger.b.m189a("group show summary not get icon from " + r8);     // Catch: Exception -> L26
        return;
    L11:
        aq r3 = aq.a(r7, r8);     // Catch: Exception -> L26
        if (Build.VERSION.SDK_INT < 26) goto L18;
        String r11 = r3.b(o0.a(r10), "groupSummary");     // Catch: Exception -> L26
        NotificationChannel r4 = r3.m640a(r11);     // Catch: Exception -> L26
        if ("groupSummary".equals(r11) == false) goto L17;
        if (r4 != null) goto L17;
        r3.a(new NotificationChannel(r11, "group_summary", 3));     // Catch: Exception -> L26
    L17:
        Notification.Builder r1 = new Notification.Builder(r7, r11);     // Catch: Exception -> L26
    L19:
        ar.a(r1, true);     // Catch: Exception -> L26
        Notification r12 = androidx.core.app.x.a(r1.setContentTitle("GroupSummary").setContentText("GroupSummary"), androidx.core.graphics.drawable.f.a(r8, r2)).setAutoCancel(true).setGroup(r9).setGroupSummary(true).build();     // Catch: Exception -> L26
        if (com.xiaomi.channel.commonutils.android.f.m182b() == false) goto L22;
    L24:
        int r13 = a(r8, r9);     // Catch: Exception -> L26
        r3.a(r13, r12);     // Catch: Exception -> L26
        com.xiaomi.channel.commonutils.logger.b.b("group show summary notify:" + r13);     // Catch: Exception -> L26
        return;
    L22:
        if ("com.xiaomi.xmsf".equals(r7.getPackageName()) == false) goto L24;
        ar.m647a(r12, r8);     // Catch: Exception -> L26
        goto L24
    L18:
        r1 = new Notification.Builder(r7).setPriority(0).setDefaults(-1);     // Catch: Exception -> L26
        goto L19
    }

    private void a(Map<String, a> r4, StatusBarNotification r5) {
        String r0 = b(r5.getNotification());
        a r1 = r4.get(r0);
        if (r1 != null) goto L5;
        r1 = new a(this, null);
        r4.put(r0, r1);
    L5:
        b r6 = new b(this, r5.getId(), r5.getNotification());
        if (m634a(r5.getNotification()) == false) goto L8;
        List<b> r7 = r1.b;
    L9:
        r7.add(r6);
        return;
    L8:
        r7 = r1.f684a;
        goto L9
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m633a() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m634a(Notification r3) {
        if (r3 == null) goto L7;
        Object r4 = com.xiaomi.push.z.a(r3, "isGroupSummary", null);
        if ((r4 instanceof Boolean) == true) goto L6;
        return false;
    L6:
        return ((Boolean) r4).booleanValue();
    L7:
        return false;
    }

    private boolean a(Context r3) {
        if (b(r3) == true) goto L5;
        return false;
    L5:
        aq.m638a(r3);
        return false;
    }

    private String b(Notification r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r0 = r3.getGroup();
        if (m635b(r3) == true) goto L8;
        return r0;
    L8:
        return a(r3);
    }

    private void b(Context r6, int r7, Notification r8) {
        String r9 = ar.c(r8);
        if (TextUtils.isEmpty(r9) == false) goto L7;
        String r10 = "group restore not extract pkg from notification:" + r7;
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a(r10);
        return;
    L7:
        aq r11 = aq.a(r6, r9);
        List<StatusBarNotification> r0 = a(r11);
        if (r0 != null) goto L10;
        r10 = "group restore not get notifications";
        goto L5
    L10:
        Iterator<StatusBarNotification> r1 = r0.iterator();
    L12:
        if (r1.hasNext() == false) goto L21;
        StatusBarNotification r2 = r1.next();
        Notification r3 = r2.getNotification();
        if (r3 == null) goto L12;
        if (m635b(r3) == false) goto L12;
        if (r2.getId() == r7) goto L12;
        Notification.Builder r4 = androidx.browser.trusted.f.a(r6, r2.getNotification());
        r4.setGroup(a(r3));
        ar.a(r4, m634a(r3));
        r11.a(r2.getId(), r4.build());
        com.xiaomi.channel.commonutils.logger.b.b("group restore notification:" + r2.getId());
        goto L12
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m635b(Notification r6) {
        if (r6 != null) goto L5;
    L11:
        return false;
    L5:
        if (r6.getGroup() == null) goto L11;
        Bundle r1 = r6.extras;
        if (r1 == null) goto L11;
        long r2 = r1.getLong("push_src_group_time");
        String r3 = a(r6);
        return r6.getGroup().equals(String.format("pushmask_%s_%s", new Object[]{Long.valueOf(r2), r3}));
    }

    private boolean b(Context r3) {
        return at.a(r3).a(db.aW.a(), true);
    }

    public String a(Context r3, Notification.Builder r4, String r5) {
        if (m633a() == true) goto L5;
    L8:
        return r5;
    L5:
        if (a(r3) == false) goto L8;
        long r0 = System.currentTimeMillis();
        Bundle r6 = r4.getExtras();
        r6.putString("push_src_group_name", r5);
        r6.putLong("push_src_group_time", r0);
        return String.format("pushmask_%s_%s", new Object[]{Long.valueOf(r0), r5});
    }

    public void a(Context r4, int r5, Notification r6) {
        if (m633a() == true) goto L6;
        return;
    L6:
        if (a(r4) == false) goto L12;
        b(r4, r5, r6);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("group notify handle restore error " + e);
    L12:
        if (b(r4) == true) goto L19;
        return;
    L19:
        a(r4, r5, r6, true);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("group notify handle auto error " + e);
    }
}
