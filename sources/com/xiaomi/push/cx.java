package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cx {
    private static volatile int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f272a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f273a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static r f274a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f275a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f276a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<a> f277a;

    static class a {
        public int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public long f278a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f279a;
        public int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public long f280b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f281b;

        public a(String r1, long r2, int r4, int r5, String r6, long r7) {
            this.f279a = r1;
            this.f278a = r2;
            this.a = r4;
            this.b = r5;
            this.f281b = r6;
            this.f280b = r7;
        }

        public boolean a(a r5) {
            if (TextUtils.equals(r5.f279a, this.f279a) == true) goto L5;
            return false;
        L5:
            if (TextUtils.equals(r5.f281b, this.f281b) == true) goto L7;
            return false;
        L7:
            if (r5.a == this.a) goto L9;
            return false;
        L9:
            if (r5.b == this.b) goto L11;
            return false;
        L11:
            if (Math.abs(r5.f278a - this.f278a) > 5000) goto L20;
            return true;
        L20:
            return false;
        }
    }

    static {
        f274a = new r(true);
        a = -1;
        f272a = System.currentTimeMillis();
        f275a = new Object();
        f277a = Collections.synchronizedList(new ArrayList());
        f276a = "";
        f273a = null;
    }

    public static int a(Context r2) {
        if (a != (-1)) goto L6;
        a = b(r2);
    L6:
        return a;
    }

    public static int a(String r1) {
        return r1.getBytes("UTF-8").length;
    L5:
        return r1.getBytes().length;
    }

    private static long a(int r2, long r3, boolean r5, long r6, boolean r8) {
        if (r5 == false) goto L10;
        if (r8 == false) goto L10;
        long r0 = f272a;
        f272a = r6;
        if ((r6 - r0) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L10;
        if (r3 <= 1024) goto L10;
        return r3 * 2;
    L10:
        if (r2 != 0) goto L12;
        int r4 = 13;
    L14:
        return (r3 * ((long) r4)) / 10;
    L12:
        r4 = 11;
        goto L14
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m440a(Context r1) {
        com.xiaomi.push.providers.a r0 = f273a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.xiaomi.push.providers.a r2 = new com.xiaomi.push.providers.a(r1);
        f273a = r2;
        return r2;
    }

    static /* synthetic */ Object a() {
        return f275a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized String m441a(Context r1) {
        monitor-enter(cx.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(f276a) == true) goto L10;
        String r0 = f276a;     // Catch: Throwable -> L12
        monitor-exit(cx.class);
        return r0;
    L10:
        monitor-exit(cx.class);
        return "";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ List m442a() {
        return f277a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m443a(Context r0) {
        a = b(r0);
    }

    private static void a(Context r13, String r14, long r15, boolean r17, long r18) {
        if (r13 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r14) == false) goto L7;
        return;
    L7:
        if ("com.xiaomi.xmsf".equals(r13.getPackageName()) == true) goto L9;
        return;
    L9:
        if ("com.xiaomi.xmsf".equals(r14) == true) goto L34;
        int r6 = a(r13);
        if ((-1) != r6) goto L14;
        return;
    L14:
        Object r1 = f275a;
        monitor-enter(r1);
        boolean r11 = f277a.isEmpty();     // Catch: Throwable -> L25
        if (r6 != 0) goto L19;
        String r2 = m441a(r13);     // Catch: Throwable -> L25
    L20:
        int r19 = r17 ? 1 : 0;
        a(new a(r14, r18, r6, r19, r2, r15));     // Catch: Throwable -> L25
        monitor-exit(r1);     // Catch: Throwable -> L25
        if (r11 == false) goto L31;
        f274a.a(new cy(r13), 5000);
        return;
    L31:
        return;
    L19:
        r2 = "";
    L25:
        th = move-exception;
        throw th;
    }

    public static void a(Context r8, String r9, long r10, boolean r12, boolean r13, long r14) {
        a(r8, r9, a(a(r8), r10, r12, r14, r13), r12, r14);
    }

    static /* synthetic */ void a(Context r0, List r1) {
        b(r0, r1);
    }

    private static void a(a r6) {
        Iterator<a> r0 = f277a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a r1 = r0.next();
        if (r1.a(r6) == false) goto L4;
        r1.f280b += r6.f280b;
        return;
    L9:
        f277a.add(r6);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized void m444a(String r2) {
        monitor-enter(cx.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (com.xiaomi.channel.commonutils.android.f.m183c() == false) goto L7;
    L9:
        monitor-exit(cx.class);
        return;
    L7:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        f276a = r2;     // Catch: Throwable -> L11
        goto L9
    }

    private static int b(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L11
        if (r3 != null) goto L6;
        return -1;
    L6:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L11
        if (r4 != null) goto L10;
        return -1;
    L10:
        return r4.getType();
    L11:
        return -1;
    }

    private static void b(Context r6, List<a> r7) {
        Object r0 = com.xiaomi.push.providers.a.f612a;     // Catch: Throwable -> L19
        monitor-enter(r0);     // Catch: Throwable -> L19
        SQLiteDatabase r8 = m440a(r6).getWritableDatabase();     // Catch: Throwable -> L16
        r8.beginTransaction();     // Catch: Throwable -> L16
        Iterator<a> r9 = r7.iterator();     // Catch: Throwable -> L13
    L7:
        if (r9.hasNext() == false) goto L9;
        a r1 = r9.next();     // Catch: Throwable -> L13
        ContentValues r2 = new ContentValues();     // Catch: Throwable -> L13
        r2.put("package_name", r1.f279a);     // Catch: Throwable -> L13
        r2.put("message_ts", Long.valueOf(r1.f278a));     // Catch: Throwable -> L13
        r2.put("network_type", Integer.valueOf(r1.a));     // Catch: Throwable -> L13
        r2.put("bytes", Long.valueOf(r1.f280b));     // Catch: Throwable -> L13
        r2.put("rcv", Integer.valueOf(r1.b));     // Catch: Throwable -> L13
        r2.put("imsi", r1.f281b);     // Catch: Throwable -> L13
        r8.insert("traffic", null, r2);     // Catch: Throwable -> L13
        goto L7
    L9:
        r8.setTransactionSuccessful();     // Catch: Throwable -> L13
        r8.endTransaction();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L13:
        th = move-exception;
        r8.endTransaction();     // Catch: Throwable -> L16
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);
    }
}
