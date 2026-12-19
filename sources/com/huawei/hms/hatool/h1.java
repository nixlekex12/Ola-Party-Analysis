package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 {
    public static h1 b;
    public static final Object c = null;
    public Context a;

    static {
        c = new Object();
    }

    public h1() {
    }

    public static h1 a() {
        if (b != null) goto L6;
        b();
    L6:
        return b;
    }

    public static synchronized void b() {
        monitor-enter(h1.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new h1();     // Catch: Throwable -> L9
    L7:
        monitor-exit(h1.class);
    }

    public void a(Context r3) {
        Object r0 = c;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.a == null) goto L9;
        y.f("hmsSdk", "DataManager already initialized.");     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        this.a = r3;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        i.c().b().a(this.a);
        i.c().b().j(r3.getPackageName());
        z0.a().a(r3);
    }

    public void a(String r4) {
        y.c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context r1 = this.a;
        if (r1 != null) goto L6;
        y.e("hmsSdk", "sdk is not init");
        return;
    L6:
        String r5 = s0.a("appID", r4, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", r1.getPackageName());
        i.c().b().i(r5);
    }
}
