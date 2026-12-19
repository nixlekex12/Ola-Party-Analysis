package com.applovin.impl.sdk;

import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.impl.oj;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final e l = null;
    private final AtomicLong a;
    private Handler b;
    private final HandlerThread c;
    private Handler d;
    private final AtomicBoolean e;
    private final AtomicBoolean f;
    private k g;
    private Thread h;
    private long i;
    private long j;
    private long k;

    static /* synthetic */ class a {
    }

    private class b implements Runnable {
        final /* synthetic */ e a;

        private b(e r1) {
            this.a = r1;
        }

        /* synthetic */ b(e r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.c(this.a).get() == true) goto L21;
            long r0 = System.currentTimeMillis() - e.d(this.a).get();
            if (r0 >= 0) goto L7;
        L8:
            e.h(this.a);
            if (e.i(this.a) != null) goto L11;
        L13:
            String r1 = "None";
        L14:
            long r2 = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - k.j());
            HashMap r3 = new HashMap(3);
            r3.put("top_main_method", r1);
            if (e.j(this.a).w0() == false) goto L17;
            String r4 = "non_first_session";
        L18:
            r3.put("source", r4);
            r3.put("details", "seconds_since_app_launch=" + r2);
            e.j(this.a).B().a(o.b.b, r3);
        L19:
            e.b(this.a).postDelayed(this, e.a(this.a));
            return;
        L17:
            r4 = "first_session";
            goto L18
        L11:
            if (e.i(this.a).getStackTrace().length <= 0) goto L13;
            StackTraceElement r5 = e.i(this.a).getStackTrace()[0];
            r1 = r5.getClassName() + "." + r5.getMethodName();
            goto L14
        L7:
            if (r0 <= e.g(this.a)) goto L19;
        }
    }

    private class c implements Runnable {
        final /* synthetic */ e a;

        private c(e r1) {
            this.a = r1;
        }

        /* synthetic */ c(e r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.c(this.a).get() == true) goto L6;
            e.d(this.a).set(System.currentTimeMillis());
            e.f(this.a).postDelayed(this, e.e(this.a));
            return;
        }
    }

    static {
        l = new e();
    }

    private e() {
        this.a = new AtomicLong(0);
        this.c = new com.yy.base.taskexecutor.hook.b("AppLovinSdk:anr_detector", "\u200bcom.applovin.impl.sdk.e", "com.applovin.impl.sdk.e#<init>");
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        TimeUnit r0 = TimeUnit.SECONDS;
        this.i = r0.toMillis(4);
        this.j = r0.toMillis(3);
        this.k = r0.toMillis(3);
    }

    static /* synthetic */ long a(e r2) {
        return r2.k;
    }

    private void a() {
        if (this.f.get() == false) goto L6;
        this.e.set(true);
        return;
    }

    private void a(k r6) {
        if (this.f.compareAndSet(false, true) == false) goto L6;
        this.g = r6;
        AppLovinSdkUtils.runOnUiThread(new f0(this));
        this.i = ((Long) r6.a(oj.U5)).longValue();
        this.j = ((Long) r6.a(oj.V5)).longValue();
        this.k = ((Long) r6.a(oj.W5)).longValue();
        this.b = new Handler(k.k().getMainLooper());
        com.yy.base.taskexecutor.hook.f.h(this.c, "\u200bcom.applovin.impl.sdk.e").start();
        a r1 = null;
        this.b.post(new c(this, r1));
        Handler r7 = new Handler(this.c.getLooper());
        this.d = r7;
        r7.postDelayed(new b(this, r1), this.k / 2);
        return;
    }

    static /* synthetic */ Handler b(e r0) {
        return r0.d;
    }

    private /* synthetic */ void b() {
        this.h = Thread.currentThread();
    }

    public static void b(k r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (((Boolean) r1.a(oj.T5)).booleanValue() == true) goto L6;
    L8:
        l.a();
        return;
    L6:
        if (zp.c(r1) == true) goto L8;
        l.a(r1);
    }

    static /* synthetic */ AtomicBoolean c(e r0) {
        return r0.e;
    }

    static /* synthetic */ AtomicLong d(e r0) {
        return r0.a;
    }

    static /* synthetic */ long e(e r2) {
        return r2.j;
    }

    static /* synthetic */ Handler f(e r0) {
        return r0.b;
    }

    static /* synthetic */ long g(e r2) {
        return r2.i;
    }

    static /* synthetic */ void h(e r0) {
        r0.a();
    }

    static /* synthetic */ Thread i(e r0) {
        return r0.h;
    }

    static /* synthetic */ k j(e r0) {
        return r0.g;
    }

    public static /* synthetic */ void k(e r0) {
        r0.b();
    }
}
