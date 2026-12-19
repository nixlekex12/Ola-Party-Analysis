package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ServiceInfo;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {
    private static int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f183a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String f184a = null;

    interface a {
        void a();

        void a(boolean r1);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean mo370a();
    }

    static {
        f184a = XMJobService.class.getCanonicalName();
        a = 0;
    }

    public static synchronized void a() {
        monitor-enter(bc.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (f183a != null) goto L8;
        monitor-exit(bc.class);
        return;
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] stop alarm.");     // Catch: Throwable -> L11
        f183a.a();     // Catch: Throwable -> L11
        monitor-exit(bc.class);
    }

    public static void a(Context r9) {
        Context r10 = r9.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(r10.getPackageName()) == false) goto L6;
        bd r0 = new bd(r10);
    L5:
        f183a = r0;
        return;
    L6:
        int r2 = 0;
        ServiceInfo[] r1 = r10.getPackageManager().getPackageInfo(r10.getPackageName(), 4).services;     // Catch: Exception -> L32
        if (r1 == null) goto L34;
        int r4 = r1.length;     // Catch: Exception -> L32
        int r5 = 0;
    L11:
        if (r2 >= r4) goto L31;
        ServiceInfo r6 = r1[r2];     // Catch: Exception -> L29
        if ("android.permission.BIND_JOB_SERVICE".equals(r6.permission) == false) goto L24;
        String r7 = f184a;     // Catch: Exception -> L29
        if (r7.equals(r6.name) == false) goto L42;
    L16:
        r5 = 1;
    L21:
        if (r5 != 1) goto L24;
    L42:
        if (r7.equals(com.xiaomi.channel.commonutils.android.j.a(r10, r6.name).getSuperclass().getCanonicalName()) == false) goto L21;
    L24:
        if (f184a.equals(r6.name) == false) goto L28;
        if ("android.permission.BIND_JOB_SERVICE".equals(r6.permission) == false) goto L28;
        r2 = 1;
    L28:
        r2 = r2 + 1;
    L29:
        e = e;
        r2 = r5;
    L33:
        com.xiaomi.channel.commonutils.logger.b.m189a("check service err : " + e.getMessage());
    L31:
        r2 = r5;
    L34:
        if (r2 == 0) goto L36;
    L40:
        r0 = new bd(r10);
        goto L5
    L36:
        if (com.xiaomi.channel.commonutils.android.j.m186a(r10) == false) goto L40;
        throw new RuntimeException("Should export service: " + f184a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
    L32:
        e = e;
        goto L33
    }

    public static synchronized void a(Context r4, int r5) {
        monitor-enter(bc.class);
        int r1 = a;     // Catch: Throwable -> L15
        if ("com.xiaomi.xmsf".equals(r4.getPackageName()) == true) goto L9;
        if (r5 != 2) goto L8;
        a = 2;     // Catch: Throwable -> L15
        goto L9
    L8:
        a = 0;     // Catch: Throwable -> L15
    L9:
        int r6 = a;     // Catch: Throwable -> L15
        if (r1 == r6) goto L13;
        if (r6 != 2) goto L13;
        a();     // Catch: Throwable -> L15
        f183a = new bf(r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(bc.class);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(boolean r3) {
        monitor-enter(bc.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (f183a != null) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("timer is not initialized");     // Catch: Throwable -> L12
        monitor-exit(bc.class);
        return;
    L9:
        com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] register alarm. (" + r3 + ")");     // Catch: Throwable -> L12
        f183a.a(r3);     // Catch: Throwable -> L12
        monitor-exit(bc.class);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m369a() {
        monitor-enter(bc.class);
        a r1 = f183a;     // Catch: Throwable -> L12
        if (r1 == null) goto L7;
        boolean r2 = r1.mo370a();     // Catch: Throwable -> L12
        monitor-exit(bc.class);
        return r2;
    L7:
        monitor-exit(bc.class);
        return false;
    L12:
        th = move-exception;
        throw th;
    }
}
