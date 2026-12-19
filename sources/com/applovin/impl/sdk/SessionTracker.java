package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.aa;
import com.applovin.impl.oj;
import com.applovin.impl.zp;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class SessionTracker {
    final k a;
    private final AtomicBoolean b;
    private final AtomicBoolean c;
    private final AtomicInteger d;
    private final AtomicLong e;
    private final AtomicLong f;
    private Date g;
    private Date h;

    class a extends com.applovin.impl.p {
        final /* synthetic */ SessionTracker a;

        a(SessionTracker r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r1) {
            super.onActivityResumed(r1);
            SessionTracker.a(this.a);
        }
    }

    class b implements ComponentCallbacks2 {
        final /* synthetic */ SessionTracker a;

        b(SessionTracker r1) {
            this.a = r1;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration r1) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int r2) {
            SessionTracker.b(this.a).set(r2);
            if (r2 != 20) goto L6;
            SessionTracker.c(this.a);
            return;
        }
    }

    class c extends BroadcastReceiver {
        final /* synthetic */ SessionTracker a;

        c(SessionTracker r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            String r3 = r2.getAction();
            if ("android.intent.action.USER_PRESENT".equals(r3) == false) goto L8;
            if (zp.g() == false) goto L11;
            SessionTracker.a(this.a);
            return;
        L11:
            return;
        L8:
            if ("android.intent.action.SCREEN_OFF".equals(r3) == false) goto L13;
            SessionTracker.c(this.a);
            return;
        }
    }

    SessionTracker(k r3) {
        this.b = new AtomicBoolean();
        this.c = new AtomicBoolean();
        this.d = new AtomicInteger();
        this.e = new AtomicLong();
        this.f = new AtomicLong();
        this.a = r3;
        Application r4 = (Application) k.k();
        r4.registerActivityLifecycleCallbacks(new a(this));
        r4.registerComponentCallbacks(new b(this));
        IntentFilter r0 = new IntentFilter("android.intent.action.SCREEN_OFF");
        r0.addAction("android.intent.action.USER_PRESENT");
        r4.registerReceiver(new c(this), r0);
    }

    private void a() {
        if (this.c.compareAndSet(false, true) == false) goto L6;
        c();
        return;
    }

    static /* synthetic */ void a(SessionTracker r0) {
        r0.b();
    }

    static /* synthetic */ AtomicInteger b(SessionTracker r0) {
        return r0.d;
    }

    private void b() {
        if (this.c.compareAndSet(true, false) == false) goto L6;
        d();
        return;
    }

    private void c() {
        this.a.L();
        if (t.a() == false) goto L5;
        this.a.L().a("SessionTracker", "Application Paused");
    L5:
        this.e.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent("com.applovin.application_paused"), null);
        if (this.b.get() == false) goto L8;
        return;
    L8:
        boolean r0 = ((Boolean) this.a.a(oj.C3)).booleanValue();
        long r1 = ((Long) this.a.a(oj.E3)).longValue();
        long r2 = TimeUnit.MINUTES.toMillis(r1);
        if (this.g != null) goto L11;
    L12:
        this.a.C().trackEvent("paused");
        if (r0 == false) goto L15;
        this.g = new Date();
    L15:
        if (r0 == true) goto L18;
        this.g = new Date();
        return;
    L18:
        return;
    L11:
        if ((System.currentTimeMillis() - this.g.getTime()) < r2) goto L15;
        goto L12
    }

    static /* synthetic */ void c(SessionTracker r0) {
        r0.a();
    }

    private void d() {
        this.a.L();
        if (t.a() == false) goto L5;
        this.a.L().a("SessionTracker", "Application Resumed");
    L5:
        this.f.set(System.currentTimeMillis());
        boolean r0 = ((Boolean) this.a.a(oj.C3)).booleanValue();
        long r1 = ((Long) this.a.a(oj.D3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent("com.applovin.application_resumed"), null);
        if (this.b.getAndSet(false) == false) goto L8;
        return;
    L8:
        long r2 = TimeUnit.MINUTES.toMillis(r1);
        if (this.h != null) goto L11;
    L12:
        this.a.C().trackEvent("resumed");
        if (r0 == false) goto L15;
        this.h = new Date();
    L15:
        if (r0 == true) goto L17;
        this.h = new Date();
    L17:
        this.a.F().c(aa.p);
        return;
    L11:
        if ((System.currentTimeMillis() - this.h.getTime()) < r2) goto L15;
        goto L12
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.e.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.f.get();
    }

    public int getLastTrimMemoryLevel() {
        return this.d.get();
    }

    public boolean isApplicationPaused() {
        return this.c.get();
    }

    public void pauseForClick() {
        this.b.set(true);
    }

    public void resumeForClick() {
        this.b.set(false);
    }
}
