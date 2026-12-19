package com.applovin.impl;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class cr {
    private final com.applovin.impl.sdk.t a;
    private final Object b;
    private final Rect c;
    private final Handler d;
    private final Runnable e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private final WeakReference g;
    private final long h;
    private WeakReference i;
    private WeakReference j;
    private int k;
    private float l;
    private float m;
    private long n;
    private long o;

    public interface a {
        void onLogVisibilityImpression();
    }

    public cr(final View r3, com.applovin.impl.sdk.k r4, a r5) {
        this.b = new Object();
        this.c = new Rect();
        this.i = new WeakReference(null);
        this.j = new WeakReference(null);
        this.o = Long.MIN_VALUE;
        this.a = r4.L();
        this.h = ((Long) r4.a(oj.S1)).longValue();
        this.d = new Handler(Looper.getMainLooper());
        this.g = new WeakReference(r3);
        final WeakReference r6 = new WeakReference(r5);
        this.e = new zv(this, r6);
        this.f = new aw(this, r3);
    }

    private void a() {
        this.d.postDelayed(this.e, this.h);
    }

    public static /* synthetic */ void a(cr r0, WeakReference r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(WeakReference r4) {
        View r0 = (View) this.g.get();
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ViewGroup r1 = (ViewGroup) r0;
    L6:
        View r2 = (View) this.j.get();
        if (r1 == null) goto L20;
        if (r2 != null) goto L11;
        return;
    L11:
        if (a(r1, r2) == true) goto L13;
        a();
        return;
    L13:
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        this.a.a("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
    L15:
        b();
        a r5 = (a) r4.get();
        if (r5 == null) goto L21;
        r5.onLogVisibilityImpression();
        return;
    L21:
        return;
    L20:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private /* synthetic */ boolean a(View r1) {
        a();
        b(r1);
        return true;
    }

    private boolean a(View r5, View r6) {
        if (b(r5, r6) == true) goto L5;
        return false;
    L5:
        if (this.o != Long.MIN_VALUE) goto L8;
        this.o = SystemClock.uptimeMillis();
    L8:
        if ((SystemClock.uptimeMillis() - this.o) < this.n) goto L12;
        return true;
    L12:
        return false;
    }

    private void b(View r3) {
        ViewTreeObserver r0 = (ViewTreeObserver) this.i.get();
        if (r0 == null) goto L8;
        if (r0.isAlive() == false) goto L8;
        r0.removeOnPreDrawListener(this.f);
    L19:
        this.i.clear();
        return;
    L8:
        if (r3 == null) goto L16;
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        if (r4.isAlive() == false) goto L13;
        r4.removeOnPreDrawListener(this.f);
        goto L19
    L13:
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        com.applovin.impl.sdk.t r5 = this.a;
        String r1 = "Could not remove on pre-draw listener. View tree observer is not alive.";
    L18:
        r5.a("VisibilityTracker", r1);
        goto L19
    L16:
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        r5 = this.a;
        r1 = "Could not remove on pre-draw listener. Root view is null.";
        goto L18
    }

    private boolean b(View r6, View r7) {
        if (r7 != null) goto L5;
    L28:
        return false;
    L5:
        if (r7.getVisibility() != 0) goto L28;
        if (r6.getParent() == null) goto L28;
        if (r7.getWidth() <= 0) goto L28;
        if (r7.getHeight() <= 0) goto L28;
        if (r7.getGlobalVisibleRect(this.c) == true) goto L17;
        return false;
    L17:
        long r1 = AppLovinSdkUtils.pxToDp(r7.getContext(), this.c.width()) * AppLovinSdkUtils.pxToDp(r7.getContext(), this.c.height());
        if (r1 >= this.k) goto L21;
        return false;
    L21:
        if (((r1 / (AppLovinSdkUtils.pxToDp(r7.getContext(), r7.getWidth()) * AppLovinSdkUtils.pxToDp(r7.getContext(), r7.getHeight()))) * 100.0f) >= this.l) goto L24;
        return false;
    L24:
        if ((((this.c.width() * this.c.height()) / (r7.getWidth() * r7.getHeight())) * 100.0f) >= this.m) goto L26;
        return false;
    L26:
        return true;
    }

    public static /* synthetic */ boolean b(cr r0, View r1) {
        return r0.a(r1);
    }

    private void c(View r3) {
        View r0 = ar.b((View) this.g.get());
        if (r0 != null) goto L6;
        r0 = ar.b(r3);
    L6:
        if (r0 == null) goto L8;
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1.isAlive() == false) goto L14;
        this.i = new WeakReference(r1);
        r1.addOnPreDrawListener(this.f);
        return;
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        this.a.k("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
        return;
    L20:
        return;
    L8:
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.a("VisibilityTracker", "Unable to set view tree observer due to no root view.");
        return;
    }

    public void a(int r6, float r7, float r8, long r9, View r11) {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.a("VisibilityTracker", "Tracking visibility for " + r11);     // Catch: Throwable -> L10
    L7:
        b();     // Catch: Throwable -> L10
        WeakReference r1 = new WeakReference(r11);     // Catch: Throwable -> L10
        this.j = r1;     // Catch: Throwable -> L10
        this.k = r6;     // Catch: Throwable -> L10
        this.l = r7;     // Catch: Throwable -> L10
        this.m = r8;     // Catch: Throwable -> L10
        this.n = r9;     // Catch: Throwable -> L10
        c((View) r1.get());     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    public void a(ie r9) {
        if ((r9 instanceof ce) == false) goto L7;
        View r0 = r9.x();
    L5:
        View r7 = r0;
        a(r9.d0(), r9.f0(), r9.g0(), r9.h0(), r7);
        return;
    L7:
        if ((r9 instanceof ee) == false) goto L11;
        r0 = ((ee) r9).l0();
        goto L5
    }

    public void b() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.d.removeMessages(0);     // Catch: Throwable -> L7
        b((View) this.g.get());     // Catch: Throwable -> L7
        this.o = Long.MIN_VALUE;     // Catch: Throwable -> L7
        this.j.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
