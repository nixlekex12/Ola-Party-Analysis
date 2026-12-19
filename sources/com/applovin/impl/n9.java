package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class n9 implements gb.a, AppLovinBroadcastManager.Receiver, zp.b, com.applovin.impl.adview.a.b {
    protected int A;
    protected boolean B;
    protected AppLovinAdClickListener C;
    protected AppLovinAdDisplayListener D;
    protected AppLovinAdVideoPlaybackListener E;
    protected final gb F;
    protected ho G;
    protected ho H;
    protected boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final com.applovin.impl.sdk.g f825J;
    private boolean K;
    protected final com.applovin.impl.sdk.ad.b a;
    protected final com.applovin.impl.sdk.k b;
    protected final com.applovin.impl.sdk.t c;
    protected Activity d;
    private final Handler f;
    private final p g;
    private final com.applovin.impl.sdk.f.a h;
    protected AppLovinAdView i;
    protected com.applovin.impl.adview.k j;
    protected final com.applovin.impl.adview.g k;
    protected final com.applovin.impl.adview.g l;
    protected final long m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;
    private final AtomicBoolean p;
    protected long q;
    protected long r;
    private boolean s;
    protected boolean t;
    protected int u;
    protected boolean v;
    private int w;
    private final ArrayList x;
    protected int y;
    protected int z;

    class a implements AppLovinAdDisplayListener {
        final /* synthetic */ n9 a;

        a(n9 r1) {
            this.a = r1;
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            this.a.c.a("AppLovinFullscreenActivity", "Web content rendered");
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd r3) {
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Closing from WebView");
        L5:
            this.a.f();
        }
    }

    class b implements com.applovin.impl.sdk.f.a {
        final /* synthetic */ n9 a;

        b(n9 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.sdk.f.a
        public void a(int r4) {
            n9 r0 = this.a;
            if (r0.A == com.applovin.impl.sdk.f.i) goto L5;
            r0.B = true;
        L5:
            com.applovin.impl.adview.b r1 = r0.i.getController().g();
            if (r1 != null) goto L11;
            com.applovin.impl.sdk.t r2 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L19;
            this.a.c.k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
        L19:
            this.a.A = r4;
            return;
        L11:
            if (com.applovin.impl.sdk.f.a(r4) == false) goto L16;
            if (com.applovin.impl.sdk.f.a(this.a.A) == true) goto L16;
            String r3 = "javascript:al_muteSwitchOn();";
        L18:
            r1.a(r3);
        L16:
            if (r4 != 2) goto L19;
            r3 = "javascript:al_muteSwitchOff();";
            goto L18
        }
    }

    class c extends p {
        final /* synthetic */ n9 a;

        c(n9 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
            String r3 = zp.l(r1.getApplicationContext());
            if (r1.getClass().getName().equals(r3) == false) goto L6;
            n9.a(this.a);
            return;
        }
    }

    public interface d {
        void a(n9 r1);

        void a(String r1, Throwable r2);
    }

    private class e implements AppLovinAdClickListener, View.OnClickListener {
        final /* synthetic */ n9 a;

        private e(n9 r1) {
            this.a = r1;
        }

        /* synthetic */ e(n9 r1, a r2) {
            this(r1);
        }

        private /* synthetic */ void a() {
            n9 r0 = this.a;
            r0.q = SystemClock.elapsedRealtime();
        }

        public static /* synthetic */ void a(e r0) {
            r0.a();
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd r4) {
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            this.a.c.a("AppLovinFullscreenActivity", "Clicking through graphic");
        L5:
            bc.a(this.a.C, r4);
            this.a.z++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            n9 r0 = this.a;
            if (r8 == r0.k) goto L5;
        L26:
            com.applovin.impl.sdk.t r1 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L32;
            this.a.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + r8);
            return;
        L32:
            return;
        L5:
            if (((Boolean) r0.b.a(oj.q2)).booleanValue() == false) goto L26;
            n9.c(this.a);
            if (this.a.a.R0() == false) goto L9;
            this.a.c("javascript:al_onCloseButtonTapped(" + n9.b(this.a) + "," + this.a.y + "," + this.a.z + ");");
        L9:
            List r9 = this.a.a.K();
            com.applovin.impl.sdk.t r2 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L12;
            this.a.c.a("AppLovinFullscreenActivity", "Handling close button tap " + n9.b(this.a) + " with multi close delay: " + r9);
        L12:
            if (r9 != null) goto L14;
        L25:
            this.a.f();
            return;
        L14:
            if (r9.size() <= n9.b(this.a)) goto L25;
            n9.d(this.a).add(Long.valueOf(SystemClock.elapsedRealtime() - this.a.q));
            List r3 = this.a.a.I();
            if (r3 != null) goto L19;
        L21:
            com.applovin.impl.sdk.t r4 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L24;
            this.a.c.a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + r9.get(n9.b(this.a)));
        L24:
            this.a.k.setVisibility(8);
            n9 r5 = this.a;
            r5.a(r5.k, ((Integer) r9.get(n9.b(r5))).intValue(), new r00(this));
            return;
        L19:
            if (r3.size() <= n9.b(this.a)) goto L21;
            n9 r6 = this.a;
            r6.k.a((com.applovin.impl.adview.e.a) r3.get(n9.b(r6)));
            goto L21
        }
    }

    n9(com.applovin.impl.sdk.ad.b r5, Activity r6, Map r7, com.applovin.impl.sdk.k r8, AppLovinAdClickListener r9, AppLovinAdDisplayListener r10, AppLovinAdVideoPlaybackListener r11) {
        this.f = new Handler(Looper.getMainLooper());
        this.m = SystemClock.elapsedRealtime();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.p = new AtomicBoolean();
        this.q = -1;
        this.w = 0;
        this.x = new ArrayList();
        this.y = 0;
        this.z = 0;
        this.A = com.applovin.impl.sdk.f.i;
        this.K = false;
        this.a = r5;
        this.b = r8;
        this.c = r8.L();
        this.d = r6;
        this.C = r9;
        this.D = r10;
        this.E = r11;
        gb r12 = new gb(r6, r8);
        this.F = r12;
        r12.a(this);
        this.f825J = new com.applovin.impl.sdk.g(r8);
        e r13 = new e(this, null);
        if (((Boolean) r8.a(oj.J2)).booleanValue() == false) goto L6;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    L6:
        if (((Boolean) r8.a(oj.P2)).booleanValue() == false) goto L8;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
    L8:
        l9 r14 = new l9(r8.v0(), AppLovinAdSize.INTERSTITIAL, r6);
        this.i = r14;
        r14.setAdClickListener(r13);
        this.i.setAdDisplayListener(new a(this));
        r5.e().putString("ad_view_address", ar.a(this.i));
        this.i.getController().a(this);
        ca r15 = new ca(r7, r8);
        if (r15.c() == false) goto L11;
        this.j = new com.applovin.impl.adview.k(r15, r6);
    L11:
        r8.i().trackImpression(r5);
        List r16 = r5.K();
        if (r5.p() >= 0) goto L16;
        if (r16 != null) goto L16;
        this.k = null;
    L17:
        com.applovin.impl.adview.g r17 = new com.applovin.impl.adview.g(com.applovin.impl.adview.e.a.c, r6);
        this.l = r17;
        r17.setOnClickListener(new m00(this));
        if (r5.S0() == false) goto L20;
        this.h = new b(this);
    L21:
        this.g = new c(this);
        return;
    L20:
        this.h = null;
    L16:
        com.applovin.impl.adview.g r18 = new com.applovin.impl.adview.g(r5.n(), r6);
        this.k = r18;
        r18.setVisibility(8);
        r18.setOnClickListener(r13);
        goto L17
    }

    private void C() {
        if (this.h == null) goto L6;
        this.b.m().a(this.h);
    L6:
        if (this.g == null) goto L9;
        this.b.e().a(this.g);
        return;
    }

    private void D() {
        AppLovinSdkUtils.runOnUiThread(new q00(this));
    }

    private /* synthetic */ void a(View r3) {
        if (zp.a(oj.k1, this.b) == false) goto L5;
        this.b.D().c(this.a, com.applovin.impl.sdk.k.k());
    L5:
        HashMap r4 = new HashMap();
        CollectionUtils.putStringIfValid("ad_size", this.a.getSize().getLabel(), r4);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(this.a.getAdIdNumber()), r4);
        CollectionUtils.putStringIfValid("dsp_name", this.a.getDspName(), r4);
        CollectionUtils.putStringIfValid("clcode", this.a.getClCode(), r4);
        this.b.B().a(com.applovin.impl.sdk.o.b.c, r4);
        if (((Boolean) this.b.a(oj.e6)).booleanValue() == false) goto L8;
        f();
        return;
    L8:
        this.K = ((Boolean) this.b.a(oj.f6)).booleanValue();
        if (((Boolean) this.b.a(oj.g6)).booleanValue() == false) goto L15;
        com.applovin.impl.adview.g r5 = this.k;
        if (r5 == null) goto L16;
        r5.setVisibility(0);
        return;
    L16:
        return;
    }

    private static /* synthetic */ void a(com.applovin.impl.adview.g r0, Runnable r1) {
        r0.bringToFront();
        r1.run();
    }

    static /* synthetic */ void a(n9 r0) {
        r0.h();
    }

    public static /* synthetic */ void a(n9 r0, String r1) {
        r0.a(r1);
    }

    public static void a(com.applovin.impl.sdk.ad.b r16, AppLovinAdClickListener r17, AppLovinAdDisplayListener r18, AppLovinAdVideoPlaybackListener r19, Map r20, com.applovin.impl.sdk.k r21, Activity r22, d r23) {
        boolean r0 = r16.b1();
        if ((r16 instanceof bq) == false) goto L23;
        if (r0 == true) goto L68;
        n9 r1 = new r9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L19
    L49:
        r1.C();
        r23.a(r1);
        return;
    L19:
        th = move-exception;
        r23.a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
        return;
    L68:
        r1 = new q9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r21.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        r21.L().d("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th);
    L56:
        r1 = new r9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        r23.a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
        return;
    L23:
        if (r16.hasVideoUrl() == true) goto L25;
        r1 = new o9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        r23.a("Failed to create FullscreenGraphicAdPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
        return;
    L25:
        if (r16.I0() == true) goto L62;
        if (r0 == false) goto L66;
        r1 = new s9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        r21.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L60;
        r21.L().d("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", th);
    L60:
        r1 = new t9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        r23.a("Failed to create FullscreenVideoAdExoPlayerPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
        return;
    L66:
        r1 = new t9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        r23.a("Failed to create FullscreenVideoAdPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
        return;
    L62:
        r1 = new v9(r16, r22, r20, r21, r17, r18, r19);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        r23.a("Failed to create FullscreenWebVideoAdPresenter with sdk: " + r21 + " and throwable: " + th.getMessage(), th);
    }

    private /* synthetic */ void a(String r2) {
        AppLovinAdView r0 = this.i;
        if (r0 == null) goto L8;
        com.applovin.impl.adview.b r1 = r0.getController().g();
        if (r1 == null) goto L9;
        r1.a(r2);
        return;
    L9:
        return;
    }

    static /* synthetic */ int b(n9 r0) {
        return r0.w;
    }

    private /* synthetic */ void b(View r1) {
        f();
    }

    private static /* synthetic */ void b(final com.applovin.impl.adview.g r3, final Runnable r4) {
        ar.a(r3, 400, new o00(r3, r4));
    }

    public static /* synthetic */ void b(n9 r0, View r1) {
        r0.a(r1);
    }

    static /* synthetic */ int c(n9 r2) {
        int r0 = r2.w;
        r2.w = r0 + 1;
        return r0;
    }

    private static /* synthetic */ void c(final com.applovin.impl.adview.g r1, final Runnable r2) {
        AppLovinSdkUtils.runOnUiThread(new j00(r1, r2));
    }

    static /* synthetic */ ArrayList d(n9 r0) {
        return r0.x;
    }

    public static /* synthetic */ void d(com.applovin.impl.adview.g r0, Runnable r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void e(com.applovin.impl.adview.g r0, Runnable r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void f(n9 r0) {
        r0.o();
    }

    public static /* synthetic */ void g(com.applovin.impl.adview.g r0, Runnable r1) {
        c(r0, r1);
    }

    private void h() {
        if (this.a.d() < 0) goto L6;
        this.p.set(true);
        return;
    L6:
        if (this.o.get() == true) goto L10;
        D();
        return;
    }

    public static /* synthetic */ void h(n9 r0, View r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void i(n9 r0) {
        r0.n();
    }

    private /* synthetic */ void n() {
        if (this.a.D0().getAndSet(true) == true) goto L6;
        fn r0 = new fn(this.a, this.b);
        this.b.l0().a(r0, sm.b.f);
        return;
    }

    private /* synthetic */ void o() {
        com.applovin.impl.sdk.t.h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
        f();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
        p();     // Catch: Throwable -> L9
        return;
    }

    public abstract void A();

    public boolean B() {
        return this.p.get();
    }

    public void a(int r4, KeyEvent r5) {
        if (this.c != null) goto L5;
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + r4 + ", " + r5);
        return;
    }

    protected void a(int r20, boolean r21, boolean r22, long r23) {
        if (this.n.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (this.a.hasVideoUrl() == false) goto L7;
    L8:
        bc.a(this.E, this.a, r20, r22);
    L9:
        long r8 = SystemClock.elapsedRealtime() - this.m;
        this.b.i().trackVideoEnd(this.a, TimeUnit.MILLISECONDS.toSeconds(r8), r20, r21);
        long r3 = -1;
        if (this.q == (-1)) goto L13;
        r3 = SystemClock.elapsedRealtime() - this.q;
    L13:
        this.b.i().trackFullScreenAdClosed(this.a, r3, this.x, r23, this.B, this.A);
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a("AppLovinFullscreenActivity", "Video ad ended at percent: " + r20 + "%, elapsedTime: " + r8 + "ms, skipTimeMillis: " + r23 + "ms, closeTimeMillis: " + r3 + "ms");
        return;
    L18:
        return;
    L7:
        if (l() == false) goto L9;
        goto L8
    }

    public abstract void a(long r1);

    public void a(Configuration r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + r4);
        return;
    }

    public abstract void a(ViewGroup r1);

    @Override // com.applovin.impl.adview.a.b
    public void a(com.applovin.impl.adview.a r3) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
    L5:
        this.I = true;
    }

    protected void a(final com.applovin.impl.adview.g r8, long r9, final Runnable r11) {
        if (r9 < ((Long) this.b.a(oj.p2)).longValue()) goto L5;
        return;
    L5:
        Runnable r0 = new p00(r8, r11);
        if (((Boolean) this.b.a(oj.Q2)).booleanValue() == false) goto L8;
        this.H = ho.a(TimeUnit.SECONDS.toMillis(r9), this.b, r0);
        return;
    L8:
        this.b.l0().a(new kn(this.b, "fadeInCloseButton", r0), sm.b.f, TimeUnit.SECONDS.toMillis(r9), true);
    }

    protected void a(Runnable r2, long r3) {
        AppLovinSdkUtils.runOnUiThreadDelayed(r2, r3, this.f);
    }

    protected void a(final String r4, long r5) {
        if (r5 >= 0) goto L5;
        return;
    L5:
        if (StringUtils.isValidString(r4) == false) goto L9;
        a(new n00(this, r4), r5);
        return;
    }

    protected void a(boolean r4) {
        zp.a(r4, this.a, this.b, com.applovin.impl.sdk.k.k(), this);
    }

    protected void a(boolean r2, long r3) {
        if (this.a.K0() == false) goto L9;
        if (r2 == false) goto L6;
        String r4 = "javascript:al_mute();";
    L7:
        a(r4, r3);
        return;
    L6:
        r4 = "javascript:al_unmute();";
        goto L7
    }

    protected void b(long r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(r5) + " seconds...");
    L5:
        this.G = ho.a(r5, this.b, new l00(this));
    }

    protected void b(String r3) {
        if (this.a.B0() == false) goto L6;
        a(r3, 0);
        return;
    }

    protected void b(boolean r5) {
        List r6 = zp.a(r5, this.a, this.b, this.d);
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        if (((Boolean) this.b.a(oj.P5)).booleanValue() == false) goto L11;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + r6);
    L9:
        ob.a(this.a, this.D, "Missing ad resources", null, null);
        f();
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + r6);
    L13:
        this.a.J0();
    }

    protected void c(String r3) {
        a(r3, 0);
    }

    public void c(boolean r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + r4);
    L5:
        b("javascript:al_onWindowFocusChanged( " + r4 + " );");
        ho r0 = this.H;
        if (r0 == null) goto L11;
        if (r4 == false) goto L9;
        r0.e();
        return;
    L9:
        r0.d();
        return;
    }

    protected void d(boolean r3) {
        a(r3, ((Long) this.b.a(oj.H2)).longValue());
        bc.a(this.D, this.a);
        this.b.E().a(this.a);
        if (this.a.hasVideoUrl() == false) goto L5;
    L6:
        bc.a(this.E, this.a);
    L7:
        new vg(this.d).a(this.a);
        this.a.setHasShown(true);
        return;
    L5:
        if (l() == false) goto L7;
        goto L6
    }

    public void f() {
        this.s = true;
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("AppLovinFullscreenActivity", "dismiss()");
    L5:
        com.applovin.impl.sdk.ad.b r0 = this.a;
        if (r0 == null) goto L8;
        r0.getAdEventTracker().f();
    L8:
        this.f.removeCallbacksAndMessages(null);
        com.applovin.impl.sdk.ad.b r1 = this.a;
        if (r1 == null) goto L11;
        long r2 = r1.C();
    L12:
        a("javascript:al_onPoststitialDismiss();", r2);
        p();
        this.f825J.b();
        if (this.h == null) goto L16;
        this.b.m().b(this.h);
    L16:
        if (this.g == null) goto L19;
        this.b.e().b(this.g);
    L19:
        if (m() == false) goto L21;
        this.d.finish();
        return;
    L21:
        this.b.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.b.L().a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
    L24:
        v();
        return;
    L11:
        r2 = 0;
        goto L12
    }

    protected int g() {
        int r0 = this.a.r();
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (((Boolean) this.b.a(oj.G2)).booleanValue() == true) goto L8;
        return r0;
    L8:
        return this.u + 1;
    }

    public void i() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        return;
    }

    public void j() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("AppLovinFullscreenActivity", "Handling render process crash");
    L5:
        this.t = true;
    }

    public boolean k() {
        return this.s;
    }

    protected boolean l() {
        if (AppLovinAdType.INCENTIVIZED != this.a.getType()) goto L5;
    L8:
        return true;
    L5:
        if (AppLovinAdType.AUTO_INCENTIVIZED == this.a.getType()) goto L8;
        return false;
    }

    protected boolean m() {
        return this.d instanceof AppLovinFullscreenActivity;
    }

    @Override // com.applovin.impl.zp.b
    public void onCachedResourcesChecked(boolean r4) {
        if (r4 == false) goto L5;
        return;
    L5:
        if (((Boolean) this.b.a(oj.P5)).booleanValue() == false) goto L11;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.b("AppLovinFullscreenActivity", "Dismissing ad due to unavailable resources");
    L9:
        ob.a(this.a, this.D, "Unavailable ad resources", null, null);
        f();
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.b("AppLovinFullscreenActivity", "Streaming ad due to unavailable ad resources");
    L13:
        this.a.J0();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r2, Map r3) {
        if ("com.applovin.render_process_gone".equals(r2.getAction()) == false) goto L8;
        if (this.t == true) goto L8;
        j();
        return;
    L8:
        if ("com.applovin.al_onPoststitialShow_evaluation_error".equals(r2.getAction()) == false) goto L12;
        i();
        return;
    }

    protected void p() {
        if (B() == false) goto L6;
        return;
    L6:
        if (this.o.compareAndSet(false, true) == false) goto L9;
        bc.b(this.D, this.a);
        this.b.E().b(this.a);
        return;
    }

    protected abstract void q();

    protected void r() {
        ho r0 = this.G;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    protected void s() {
        ho r0 = this.G;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    protected void t() {
        if (this.i != null) goto L5;
        return;
    L5:
        if (this.a.x0() == false) goto L13;
        com.applovin.impl.adview.b r0 = this.i.getController().g();
        if (r0 != null) goto L10;
        return;
    L10:
        this.f825J.a(r0, new k00(this));
        return;
    }

    public void u() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.d("AppLovinFullscreenActivity", "onBackPressed()");
    L6:
        if (this.K == false) goto L9;
        f();
    L9:
        if (this.a.R0() == false) goto L12;
        c("javascript:onBackPressed();");
        return;
    }

    public void v() {
        AppLovinAdView r0 = this.i;
        if (r0 == null) goto L9;
        ViewParent r1 = r0.getParent();
        this.i.destroy();
        this.i = null;
        if ((r1 instanceof ViewGroup) == false) goto L9;
        if (m() == false) goto L9;
        ((ViewGroup) r1).removeAllViews();
    L9:
        q();
        p();
        this.C = null;
        this.D = null;
        this.E = null;
        this.d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void w() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("AppLovinFullscreenActivity", "onPause()");
    L5:
        b("javascript:al_onAppPaused();");
        if (this.F.b() == false) goto L8;
        this.F.a();
    L8:
        r();
    }

    public void x() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("AppLovinFullscreenActivity", "onResume()");
    L5:
        b("javascript:al_onAppResumed();");
        s();
        if (this.F.b() == false) goto L9;
        this.F.a();
        return;
    }

    public void y() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.d("AppLovinFullscreenActivity", "onStop()");
        return;
    }

    public abstract void z();
}
