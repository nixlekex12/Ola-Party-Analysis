package com.yy.mobile.framework.revenuesdk.payservice.revenueservice;

import android.os.Handler;
import com.yy.mobile.framework.revenuesdk.baseapi.RetryPolicy;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e implements RetryPolicy {
    private Handler a;
    private int b;
    private final int c;
    private volatile int d;
    private final int e;
    private final int f;
    private int g;

    public e(Handler r1, int r2, int r3, int r4, int r5) {
        this.a = r1;
        this.g = r2;
        this.c = r3;
        this.e = r4;
        this.f = r5;
    }

    public static /* synthetic */ void f(e r0) {
        r0.n();
    }

    public static /* synthetic */ void g(e r0) {
        r0.p();
    }

    public static /* synthetic */ void h(e r0) {
        r0.m();
    }

    public static /* synthetic */ void i(e r0) {
        r0.o();
    }

    private boolean l() {
        if (this.b >= this.c) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void m() {
        q();
    }

    private /* synthetic */ void n() {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "retry currentRetryCount=" + this.b);
        q();
    }

    private /* synthetic */ void o() {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "retry currentRetryCount=" + this.b);
        q();
    }

    private /* synthetic */ void p() {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "retry currentRetryCount=" + this.b);
        q();
    }

    public void j() {
        this.b = 1;
        this.d = 0;
        this.a.post(new d(this));
    }

    public void k() {
        this.d = 1;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "done");
    }

    public abstract void q();

    public void r() {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "retry mTimeoutMs=" + this.g + ", mMaxNumRetries=" + this.c + ",mIntervalMs=" + this.e);
        if (this.d == 0) goto L6;
        return;
    L6:
        if (l() == true) goto L8;
        d();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("DefaultRetryPolicy", "retryCountExhaust");
        return;
    L8:
        if (this.f != 1) goto L13;
        int r0 = this.b + 1;
        this.b = r0;
        if (r0 > (this.c / 2)) goto L12;
        Handler r1 = this.a;
        Runnable r2 = new a(this);
    L14:
        long r3 = this.e;
    L15:
        r1.postDelayed(r2, r3);
        return;
    L12:
        r1 = this.a;
        r2 = new b(this);
        r3 = 60000;
        goto L15
    L13:
        this.b++;
        r1 = this.a;
        r2 = new c(this);
        goto L14
    }
}
