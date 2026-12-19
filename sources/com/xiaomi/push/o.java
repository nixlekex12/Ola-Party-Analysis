package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    private static volatile o a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f604a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f605a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, ScheduledFuture> f606a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ScheduledThreadPoolExecutor f607a;

    public static abstract class a implements Runnable {
        public a() {
        }

        public abstract String a();
    }

    private static class b implements Runnable {
        a a;

        public b(a r1) {
            this.a = r1;
        }

        void a() {
        }

        void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.a.run();
            b();
        }
    }

    private o(Context r5) {
        this.f607a = new com.yy.base.taskexecutor.hook.c(1, "\u200bcom.xiaomi.push.o", "com.xiaomi.push.o#<init>");
        this.f606a = new HashMap();
        this.f605a = new Object();
        this.f604a = r5.getSharedPreferences("mipush_extra", 0);
    }

    static /* synthetic */ SharedPreferences a(o r0) {
        return r0.f604a;
    }

    public static o a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(o.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new o(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(o.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ Object m583a(o r0) {
        return r0.f605a;
    }

    private static String a(String r2) {
        return "last_job_time" + r2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ Map m584a(o r0) {
        return r0.f606a;
    }

    private ScheduledFuture a(a r3) {
        Object r0 = this.f605a;
        monitor-enter(r0);
        ScheduledFuture r4 = this.f606a.get(r3.a());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(Runnable r2) {
        a(r2, 0);
    }

    public void a(Runnable r4, int r5) {
        this.f607a.schedule(r4, r5, TimeUnit.SECONDS);
    }

    public boolean a(a r2, int r3) {
        return a(r2, r3, 0);
    }

    public boolean a(a r2, int r3, int r4) {
        return a(r2, r3, r4, false);
    }

    public boolean a(a r9, int r10, int r11, boolean r12) {
        if (r9 != null) goto L4;
        return false;
    L4:
        if (a(r9) != null) goto L30;
        String r0 = a(r9.a());
        p r2 = new p(this, r9, r12, r0);
        if (r12 == true) goto L27;
        long r1 = Math.abs(System.currentTimeMillis() - this.f604a.getLong(r0, 0)) / 1000;
        if (r1 >= (r10 - r11)) goto L27;
        r11 = (int) (((long) r10) - r1);
    L27:
        ScheduledFuture<?> r13 = this.f607a.scheduleAtFixedRate(r2, r11, r10, TimeUnit.SECONDS);     // Catch: Exception -> L19
        Object r14 = this.f605a;     // Catch: Exception -> L19
        monitor-enter(r14);     // Catch: Exception -> L19
        this.f606a.put(r9.a(), r13);     // Catch: Throwable -> L16
        monitor-exit(r14);     // Catch: Throwable -> L16
    L29:
        return true;
    L16:
        th = move-exception;
        throw th;     // Catch: Exception -> L19
    L19:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return true;
    L30:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m585a(String r5) {
        Object r0 = this.f605a;
        monitor-enter(r0);
        ScheduledFuture r1 = this.f606a.get(r5);     // Catch: Throwable -> L12
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L8:
        this.f606a.remove(r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1.cancel(false);
    L12:
        th = move-exception;
        throw th;
    }

    public boolean b(a r5, int r6) {
        if (r5 != null) goto L4;
        return false;
    L4:
        if (a(r5) != null) goto L19;
        ScheduledFuture<?> r7 = this.f607a.schedule(new q(this, r5), r6, TimeUnit.SECONDS);
        Object r0 = this.f605a;
        monitor-enter(r0);
        this.f606a.put(r5.a(), r7);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        throw th;
    L19:
        return false;
    }
}
