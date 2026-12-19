package com.applovin.impl.sdk;

import com.applovin.impl.oj;
import com.applovin.impl.ve;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class q {
    private static final a j = null;
    private final k a;
    private final AtomicBoolean b;
    private long c;
    private final Object d;
    private final AtomicBoolean e;
    private long f;
    private Object g;
    private final Map h;
    private final Object i;

    public static class a {
        private long a;
        private int b;

        public a() {
            this.a = -1;
        }

        static /* synthetic */ int a(a r2) {
            int r0 = r2.b;
            r2.b = r0 + 1;
            return r0;
        }

        static /* synthetic */ long a(a r0, long r1) {
            r0.a = r1;
            return r1;
        }

        public int a() {
            return this.b;
        }

        protected boolean a(Object r1) {
            return r1 instanceof a;
        }

        public long b() {
            return this.a;
        }

        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (r9.a(this) == true) goto L12;
            return false;
        L12:
            if (b() == r9.b()) goto L15;
            return false;
        L15:
            if (a() == r9.a()) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            long r0 = b();
            return ((((int) (r0 ^ (r0 >>> 32))) + 59) * 59) + a();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }
    }

    static {
        j = new a();
    }

    q(k r2) {
        this.b = new AtomicBoolean();
        this.d = new Object();
        this.e = new AtomicBoolean();
        this.h = new HashMap();
        this.i = new Object();
        this.a = r2;
    }

    public static /* synthetic */ void a(q r0, Long r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(Long r5) {
        if (d() == true) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - this.f) < r5.longValue()) goto L12;
        this.a.L();
        if (t.a() == false) goto L10;
        this.a.L().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
    L10:
        this.e.set(false);
        return;
    }

    private /* synthetic */ void a(Long r5, Object r6) {
        if (this.b.get() == true) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - this.c) < r5.longValue()) goto L12;
        this.a.L();
        if (t.a() == false) goto L10;
        this.a.L().a("FullScreenAdTracker", "Resetting \"display\" state...");
    L10:
        b(r6);
        return;
    }

    public static /* synthetic */ void b(q r0, Long r1, Object r2) {
        r0.a(r1, r2);
    }

    public Object a() {
        return this.g;
    }

    public void a(final Object r7) {
        if (ve.b(r7) == false) goto L6;
        return;
    L6:
        if (this.b.compareAndSet(false, true) == false) goto L14;
        this.g = r7;
        this.c = System.currentTimeMillis();
        this.a.L();
        if (t.a() == false) goto L10;
        this.a.L().a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.c);
    L10:
        AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", r7);
        final Long r0 = (Long) this.a.a(oj.d2);
        if (r0.longValue() < 0) goto L15;
        AppLovinSdkUtils.runOnUiThreadDelayed(new v1(this, r0, r7), r0.longValue());
        return;
    L15:
        return;
    }

    public void a(String r3) {
        Object r0 = this.i;
        monitor-enter(r0);
        this.h.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(boolean r8) {
        Object r0 = this.d;
        monitor-enter(r0);
        this.e.set(r8);     // Catch: Throwable -> L17
        if (r8 == false) goto L12;
        this.f = System.currentTimeMillis();     // Catch: Throwable -> L17
        this.a.L();     // Catch: Throwable -> L17
        if (t.a() == false) goto L9;
        this.a.L().a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f);     // Catch: Throwable -> L17
    L9:
        final Long r9 = (Long) this.a.a(oj.c2);     // Catch: Throwable -> L17
        if (r9.longValue() < 0) goto L15;
        AppLovinSdkUtils.runOnUiThreadDelayed(new u1(this, r9), r9.longValue());     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L12:
        this.f = 0;     // Catch: Throwable -> L17
        this.a.L();     // Catch: Throwable -> L17
        if (t.a() == false) goto L15;
        this.a.L().a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public long b() {
        return this.c;
    }

    public a b(String r3) {
        Object r0 = this.i;
        monitor-enter(r0);
        a r4 = (a) this.h.get(r3);     // Catch: Throwable -> L10
        if (r4 != null) goto L8;
        r4 = j;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    public void b(Object r5) {
        if (ve.b(r5) == false) goto L6;
        return;
    L6:
        if (this.b.compareAndSet(true, false) == false) goto L12;
        this.g = null;
        this.a.L();
        if (t.a() == false) goto L10;
        this.a.L().a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
    L10:
        AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", r5);
        return;
    }

    public void c(String r5) {
        Object r0 = this.i;
        monitor-enter(r0);
        a r1 = (a) this.h.get(r5);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new a();     // Catch: Throwable -> L10
        this.h.put(r5, r1);     // Catch: Throwable -> L10
    L7:
        a.a(r1, System.currentTimeMillis());     // Catch: Throwable -> L10
        a.a(r1);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public boolean c() {
        return this.b.get();
    }

    public boolean d() {
        return this.e.get();
    }
}
