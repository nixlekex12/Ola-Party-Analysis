package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class bp implements ak {
    private static volatile bp a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f733a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f734a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f735a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f736a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f737a;

    public static abstract class a implements Runnable {
        long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f738a;

        a(String r1, long r2) {
            this.f738a = r1;
            this.a = r2;
        }

        abstract void a(bp r1);

        @Override // java.lang.Runnable
        public void run() {
            if (bp.a() == null) goto L13;
            Context r0 = bp.a().f734a;
            if (com.xiaomi.push.y.c(r0) == true) goto L8;
            return;
        L8:
            if ((System.currentTimeMillis() - bp.a(bp.a()).getLong(":ts-" + this.f738a, 0)) <= this.a) goto L10;
        L11:
            com.xiaomi.channel.commonutils.android.h.a(bp.a(bp.a()).edit().putLong(":ts-" + this.f738a, System.currentTimeMillis()));
            a(bp.a());
            return;
        L10:
            if (com.xiaomi.push.m.a(r0) == true) goto L11;
            return;
        }
    }

    private bp(Context r3) {
        this.f736a = new ConcurrentHashMap();
        this.f734a = r3.getApplicationContext();
        this.f735a = r3.getSharedPreferences("sync", 0);
    }

    static /* synthetic */ SharedPreferences a(bp r0) {
        return r0.f735a;
    }

    static /* synthetic */ bp a() {
        return a;
    }

    public static bp a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(bp.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new bp(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(bp.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ ConcurrentHashMap m668a(bp r0) {
        return r0.f736a;
    }

    static /* synthetic */ boolean a(bp r0, boolean r1) {
        r0.f737a = r1;
        return r1;
    }

    public String a(String r3, String r4) {
        return this.f735a.getString(r3 + ":" + r4, "");
    }

    @Override // com.xiaomi.push.service.ak
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo669a() {
        if (this.f737a == false) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis();
        if ((r0 - this.f733a) >= 3600000) goto L8;
        return;
    L8:
        this.f733a = r0;
        this.f737a = true;
        int r1 = (int) (Math.random() * 10.0d);
        com.xiaomi.push.o.a(this.f734a).a(new bq(this), r1);
    }

    public void a(a r5) {
        if (this.f736a.putIfAbsent(r5.f738a, r5) != null) goto L6;
        int r0 = ((int) (Math.random() * 30.0d)) + 10;
        com.xiaomi.push.o.a(this.f734a).a(r5, r0);
        return;
    }

    public void a(String r3, String r4, String r5) {
        com.xiaomi.channel.commonutils.android.h.a(a.f735a.edit().putString(r3 + ":" + r4, r5));
    }
}
