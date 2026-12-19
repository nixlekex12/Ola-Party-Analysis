package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.cv;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bn {
    private static bn a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f728a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.at.a f729a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.r.b f730a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f731a;

    public static abstract class a {
        public a() {
        }

        public void a(com.xiaomi.push.at.a r1) {
        }

        public void a(com.xiaomi.push.au.b r1) {
        }
    }

    static {
        a = new bn();
    }

    private bn() {
        this.f731a = new ArrayList();
    }

    static /* synthetic */ com.xiaomi.push.at.a a(bn r0) {
        return r0.f729a;
    }

    static /* synthetic */ com.xiaomi.push.at.a a(bn r0, com.xiaomi.push.at.a r1) {
        r0.f729a = r1;
        return r1;
    }

    static /* synthetic */ com.xiaomi.push.r.b a(bn r0, com.xiaomi.push.r.b r1) {
        r0.f730a = r1;
        return r1;
    }

    public static bn a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m663a() {
        monitor-enter(bn.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (f728a != null) goto L11;
        SharedPreferences r1 = com.xiaomi.channel.commonutils.android.j.m184a().getSharedPreferences("XMPushServiceConfig", 0);     // Catch: Throwable -> L14
        String r2 = r1.getString("DeviceUUID", null);     // Catch: Throwable -> L14
        f728a = r2;     // Catch: Throwable -> L14
        if (r2 != null) goto L11;
        String r3 = com.xiaomi.channel.commonutils.android.c.a(com.xiaomi.channel.commonutils.android.j.m184a());     // Catch: Throwable -> L14
        f728a = r3;     // Catch: Throwable -> L14
        if (r3 == null) goto L11;
        r1.edit().putString("DeviceUUID", f728a).commit();     // Catch: Throwable -> L14
    L11:
        String r4 = f728a;     // Catch: Throwable -> L14
        monitor-exit(bn.class);
        return r4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ List m664a(bn r0) {
        return r0.f731a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ void m665a(bn r0) {
        r0.e();
    }

    private void b() {
        if (this.f729a != null) goto L6;
        d();
        return;
    }

    private void c() {
        if (this.f730a == null) goto L5;
        return;
    L5:
        bo r0 = new bo(this);
        this.f730a = r0;
        cv.a(r0);
    }

    private void d() {
        BufferedInputStream r2 = new BufferedInputStream(com.xiaomi.channel.commonutils.android.j.m184a().openFileInput("XMCloudCfg"));     // Catch: Throwable -> L8 Exception -> L10
        this.f729a = com.xiaomi.push.at.a.b(com.xiaomi.push.b.a(r2));     // Catch: Exception -> L6 Throwable -> L18
        r2.close();     // Catch: Exception -> L6 Throwable -> L18
    L5:
        com.xiaomi.push.h.a(r2);
        if (this.f729a != null) goto L26;
        this.f729a = new com.xiaomi.push.at.a();
        return;
    L26:
        return;
    L6:
        Exception e = e;
    L12:
        com.xiaomi.channel.commonutils.logger.b.m189a("load config failure: " + e.getMessage());     // Catch: Throwable -> L18
        goto L5
    L18:
        Throwable th = th;
    L19:
        com.xiaomi.push.h.a(r2);
        throw th;
    L10:
        e = move-exception;
        r2 = null;
        e = e;
    L8:
        th = move-exception;
        r2 = null;
        th = th;
        goto L19
    }

    private void e() {
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("save config failure: " + e.getMessage());
        return;
    L3:
        if (this.f729a == null) goto L11;
        BufferedOutputStream r1 = new BufferedOutputStream(com.xiaomi.channel.commonutils.android.j.m184a().openFileOutput("XMCloudCfg", 0));     // Catch: Exception -> L6
        com.xiaomi.push.c r0 = com.xiaomi.push.c.a(r1);     // Catch: Exception -> L6
        this.f729a.a(r0);     // Catch: Exception -> L6
        r0.m403a();     // Catch: Exception -> L6
        r1.close();     // Catch: Exception -> L6
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    int m666a() {
        b();
        com.xiaomi.push.at.a r0 = this.f729a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m667a() {
        monitor-enter(this);
        this.f731a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void a(com.xiaomi.push.au.b r5) {
        if (r5.m299d() == true) goto L5;
    L7:
        monitor-enter(this);
        List<a> r0 = this.f731a;     // Catch: Throwable -> L14
        a[] r1 = (a[]) r0.toArray(new a[r0.size()]);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        int r2 = r1.length;
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L13;
        r1[r3].a(r5);
        r3 = r3 + 1;
        goto L11
    L13:
        return;
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r5.d() <= m666a()) goto L7;
        c();
        goto L7
    }

    public synchronized void a(a r2) {
        monitor-enter(this);
        this.f731a.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
