package com.xiaomi.push.service;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class e {
    private static final SparseArray<ar.a<String, String, String>> a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final int[] f754a = null;
    private static final SparseArray<Integer> b = null;

    static {
        f754a = new int[]{1, 2, 4, 8, 16};
        a = new f(5);
        b = new g(5);
    }

    e() {
    }

    static int a(String r2, String r3) {
        int r0 = 8;
        if (a(r2, r3, 8) == true) goto L7;
        r0 = 0;
    L7:
        if (a(r2, r3, 16) == false) goto L10;
        r0 = r0 | 16;
    L10:
        if (a(r2, r3, 1) == false) goto L13;
        r0 = r0 | 1;
    L13:
        if (a(r2, r3, 2) == false) goto L16;
        r0 = r0 | 2;
    L16:
        if (a(r2, r3, 4) == true) goto L18;
        return r0;
    L18:
        return r0 | 4;
    }

    private static SharedPreferences a(Context r2) {
        return r2.getSharedPreferences("ch_permission_cache_file", 0);
    }

    static void a(Context r4, String r5) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r4) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L36;
        List<NotificationChannel> r6 = aq.a(r4, r5).m644a();
        if (r6 != null) goto L9;
        return;
    L9:
        monitor-enter(e.class);
        SharedPreferences r7 = a(r4);     // Catch: Throwable -> L23
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L23
        Iterator<NotificationChannel> r8 = r6.iterator();     // Catch: Throwable -> L23
    L12:
        if (r8.hasNext() == false) goto L19;
        String r2 = (String) com.xiaomi.push.z.a(r8.next(), "mId");     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r2) == true) goto L12;
        if (r7.contains(r2) == false) goto L12;
        r1.add(r2);     // Catch: Throwable -> L23
        goto L12
    L19:
        if (r1.size() <= 0) goto L21;
        a(r7, r1);     // Catch: Throwable -> L23
    L21:
        monitor-exit(e.class);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    static void a(Context r2, String r3, String r4, int r5, String r6, boolean r7, int r8) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r2) == false) goto L36;
        if (TextUtils.isEmpty(r6) == true) goto L36;
        if (TextUtils.isEmpty(r4) == true) goto L36;
        if (TextUtils.isEmpty(r3) == true) goto L36;
        int r9 = com.xiaomi.channel.commonutils.android.k.a(r6, 0);
        boolean r10 = a(r5, r9);
        if (r7 == false) goto L21;
        a(r3, r4, r9, r8);
        if (r10 == false) goto L43;
        monitor-enter(e.class);
        a(a(r2), r9, r4);     // Catch: Throwable -> L18
        monitor-exit(e.class);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    L43:
        return;
    L21:
        monitor-enter(e.class);
        SharedPreferences r11 = a(r2);     // Catch: Throwable -> L32
        if (r10 == false) goto L25;
    L26:
        a(r11, r9, r3, r4, r8);     // Catch: Throwable -> L32
        if (r10 == false) goto L29;
        a(r11, r9, r4);     // Catch: Throwable -> L32
    L30:
        monitor-exit(e.class);     // Catch: Throwable -> L32
        return;
    L29:
        a(r11, r4);     // Catch: Throwable -> L32
        goto L30
    L25:
        if (r11.contains(r4) == false) goto L30;
    L32:
        th = move-exception;
        throw th;
    L36:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r2) == false) goto L46;
        com.xiaomi.channel.commonutils.logger.b.m189a("ChannelPC: can`t setup permission with permissionCode:" + String.valueOf(r6) + " channelId:" + String.valueOf(r4) + " targetPkg:" + r3);
        return;
    }

    private static void a(SharedPreferences r0, int r1, String r2) {
        r0.edit().putInt(r2, r1).commit();
    }

    private static void a(SharedPreferences r1, int r2, String r3, String r4, int r5) {
        if (r1.getInt(r4, 0) == r2) goto L6;
        a(r3, r4, r2, r5);
        return;
    }

    private static void a(SharedPreferences r1, String r2) {
        a(r1, new h(r2));
    }

    private static void a(SharedPreferences r1, List<String> r2) {
        SharedPreferences.Editor r3 = r1.edit();
        Iterator<String> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.remove(r4.next());
        goto L4
    L6:
        r3.commit();
    }

    static void a(String r7, String r8, int r9, int r10) {
        int[] r0 = f754a;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L13;
        int r4 = r0[r3];
        if ((b.get(r4).intValue() & r10) == 0) goto L7;
        com.xiaomi.channel.commonutils.logger.b.m189a("ChannelPermissions.grantPermission:" + r7 + ":" + r8 + ": <" + r4 + "> :stoped by userLock");
    L12:
        r3 = r3 + 1;
        goto L3
    L7:
        if ((r9 & r4) <= 0) goto L9;
        boolean r5 = true;
    L10:
        a(r7, r8, r4, r5);
        goto L12
    L9:
        r5 = false;
        goto L10
    }

    private static void a(String r3, String r4, int r5, boolean r6) {
        com.xiaomi.channel.commonutils.logger.b.m189a("ChannelPermissions.grantPermission:" + r3 + ":" + r4 + ": <" + r5 + ContainerUtils.KEY_VALUE_DELIMITER + r6 + "> :" + ar.a(com.xiaomi.channel.commonutils.android.j.m184a(), r3, r4, a.get(r5), r6));
    }

    private static boolean a(int r1, int r2) {
        if (r1 < 4) goto L5;
    L14:
        return true;
    L5:
        if ((r2 & 2) > 0) goto L14;
        if ((r2 & 1) > 0) goto L14;
        if ((r2 & 8) > 0) goto L14;
        if ((r2 & 16) > 0) goto L14;
        return false;
    }

    private static boolean a(String r3, String r4, int r5) {
        boolean r1 = true;
        if (ar.a(com.xiaomi.channel.commonutils.android.j.m184a(), r3, r4, a.get(r5)) == 1) goto L6;
        r1 = false;
    L6:
        com.xiaomi.channel.commonutils.logger.b.m189a("ChannelPermissions.checkPermission:" + r3 + ":" + r4 + ": <" + r5 + ContainerUtils.KEY_VALUE_DELIMITER + r1 + ">");
        return r1;
    }
}
