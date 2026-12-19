package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.aa;
import com.applovin.impl.ar;
import com.applovin.impl.bc;
import com.applovin.impl.ca;
import com.applovin.impl.ig;
import com.applovin.impl.kg;
import com.applovin.impl.kn;
import com.applovin.impl.lb;
import com.applovin.impl.lc;
import com.applovin.impl.oj;
import com.applovin.impl.qb;
import com.applovin.impl.r6;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sm;
import com.applovin.impl.ur;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class a implements AppLovinCommunicatorSubscriber {
    private static final AtomicReference G = null;
    private volatile boolean A;
    private volatile AppLovinAdLoadListener B;
    private volatile AppLovinAdDisplayListener C;
    private volatile AppLovinAdViewEventListener D;
    private volatile AppLovinAdClickListener E;
    private volatile com.applovin.impl.g0 F;
    private Context a;
    private ViewGroup b;
    private com.applovin.impl.sdk.k c;
    private AppLovinAdServiceImpl d;
    private com.applovin.impl.sdk.t f;
    private AppLovinCommunicator g;
    private b h;
    private final Map i;
    private AppLovinAdSize j;
    private String k;
    private androidx.browser.customtabs.m l;
    private com.applovin.impl.adview.c m;
    private e n;
    private com.applovin.impl.adview.b o;
    private k p;
    private Runnable q;
    private Runnable r;
    private volatile com.applovin.impl.sdk.ad.b s;
    private volatile AppLovinAd t;
    private f u;
    private f v;
    private final AtomicReference w;
    private final AtomicBoolean x;
    private volatile boolean y;
    private volatile boolean z;

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0116a {
    }

    public interface b {
        void a(a r1);
    }

    private class c implements Runnable {
        final /* synthetic */ a a;

        private c(a r1) {
            this.a = r1;
        }

        /* synthetic */ c(a r1, C0116a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f(this.a) == null) goto L6;
            a.f(this.a).setVisibility(8);
            return;
        }
    }

    private class d implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.applovin.impl.adview.a$d$a, reason: collision with other inner class name */
        class C0117a implements k.a {
            final /* synthetic */ d a;

            C0117a(d r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.adview.k.a
            public void a() {
                a.f(this.a.a).addView(a.i(this.a.a), new ViewGroup.LayoutParams(-1, -1));
            }

            @Override // com.applovin.impl.adview.k.a
            public void onFailure() {
                a.h(this.a.a);
                if (com.applovin.impl.sdk.t.a() == false) goto L6;
                a.h(this.a.a).b("AppLovinAdView", "Watermark failed to render.");
                return;
            }
        }

        private d(a r1) {
            this.a = r1;
        }

        /* synthetic */ d(a r1, C0116a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.e(this.a) != null) goto L5;
            return;
        L5:
            if (a.f(this.a) == null) goto L20;
            a.g(this.a);
            a.h(this.a);
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            a.h(this.a).a("AppLovinAdView", "Rendering advertisement ad for #" + a.e(this.a).getAdIdNumber() + "...");
        L9:
            a.a(a.f(this.a), a.e(this.a).getSize());
            if (a.i(this.a) == null) goto L12;
            ar.c(a.i(this.a));
            a.a(this.a, null);
        L12:
            ca r0 = new ca(a.j(this.a), a.a(this.a));
            if (r0.c() == false) goto L15;
            a.a(this.a, new k(r0, a.b(this.a)));
            a.i(this.a).a(new C0117a(this));
        L15:
            a.f(this.a).setAdHtmlLoaded(false);
            a.f(this.a).a(a.e(this.a));
            if (a.e(this.a).getSize() != AppLovinAdSize.INTERSTITIAL) goto L18;
            return;
        L18:
            if (a.c(this.a) == true) goto L24;
            a.e(this.a).setHasShown(true);
            return;
        L24:
            return;
        L20:
            com.applovin.impl.sdk.t.h("AppLovinAdView", "Unable to render advertisement for ad #" + a.e(this.a).getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
            bc.a(a.d(this.a), a.e(this.a), null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
        }
    }

    static class e implements AppLovinAdLoadListener {
        private final a a;

        e(a r1, com.applovin.impl.sdk.k r2) {
            if (r1 == null) goto L10;
            if (r2 == null) goto L8;
            this.a = r1;
            return;
        L8:
            throw new IllegalArgumentException("No sdk specified");
        L10:
            throw new IllegalArgumentException("No view specified");
        }

        private a a() {
            return this.a;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd r2) {
            a r0 = a();
            if (r0 == null) goto L5;
            r0.b(r2);
            return;
        L5:
            com.applovin.impl.sdk.t.h("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r2) {
            a r0 = a();
            if (r0 == null) goto L6;
            a.a(r0, r2);
            return;
        }
    }

    static {
        G = new AtomicReference();
    }

    public a() {
        this.i = Collections.synchronizedMap(new HashMap());
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = new AtomicReference();
        this.x = new AtomicBoolean();
        this.y = false;
        this.z = false;
        this.A = false;
        this.F = null;
    }

    private void F() {
        if (this.f == null) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.f.a("AppLovinAdView", "Destroying...");
    L10:
        if (((Boolean) this.c.a(oj.G1)).booleanValue() == false) goto L14;
        com.applovin.impl.adview.b r0 = this.o;
        if (r0 == null) goto L14;
        ur.a(r0);
        f().a(this.o, new r());
    L15:
        this.o = null;
        this.l = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.D = null;
        this.z = true;
        return;
    L14:
        ur.b(this.o);
        goto L15
    }

    static /* synthetic */ k a(a r0, k r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(a r0) {
        return r0.c;
    }

    private /* synthetic */ void a(int r4) {
    L6:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinAdView", "Exception while running app load callback", th);
        com.applovin.impl.sdk.k r1 = this.c;
        if (r1 == null) goto L14;
        r1.B().a("AppLovinAdView", "notifyAdLoadFailed", th);
        return;
    L14:
        return;
    L3:
        if (this.B == null) goto L13;
        this.B.failedToReceiveAd(r4);     // Catch: Throwable -> L6
        return;
    }

    private /* synthetic */ void a(DialogInterface r1) {
        a();
    }

    static /* synthetic */ void a(View r0, AppLovinAdSize r1) {
        b(r0, r1);
    }

    private static /* synthetic */ void a(WebView r1) {
        r1.setVisibility(0);
    }

    private void a(AppLovinAdView r2, com.applovin.impl.sdk.k r3, AppLovinAdSize r4, String r5, Context r6) {
        if (r2 == null) goto L16;
        if (r3 == null) goto L14;
        if (r4 == null) goto L12;
        this.c = r3;
        this.d = r3.i();
        this.f = r3.L();
        this.g = AppLovinCommunicator.getInstance(r6);
        this.j = r4;
        this.k = r5;
        if ((r6 instanceof AppLovinFullscreenActivity) == true) goto L9;
        r6 = r6.getApplicationContext();
    L9:
        this.a = r6;
        this.b = r2;
        this.m = new com.applovin.impl.adview.c(this, r3);
        C0116a r7 = null;
        this.r = new c(this, r7);
        this.q = new d(this, r7);
        this.n = new e(this, r3);
        a(r4);
        return;
    L12:
        throw new IllegalArgumentException("No ad size specified");
    L14:
        throw new IllegalArgumentException("No sdk specified");
    L16:
        throw new IllegalArgumentException("No parent view specified");
    }

    static /* synthetic */ void a(a r0, int r1) {
        r0.b(r1);
    }

    private /* synthetic */ void a(AppLovinAd r4) {
        if (this.x.compareAndSet(true, false) == false) goto L14;
        a(this.j);
    L14:
    L9:
        th = move-exception;
        com.applovin.impl.sdk.t.h("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
        com.applovin.impl.sdk.k r0 = this.c;
        if (r0 == null) goto L17;
        r0.B().a("AppLovinAdView", "notifyAdLoaded", th);
        return;
    L17:
        return;
    L6:
        if (this.B == null) goto L16;
        this.B.adReceived(r4);     // Catch: Throwable -> L9
        return;
    }

    private void a(Runnable r1) {
        AppLovinSdkUtils.runOnUiThread(r1);
    }

    static /* synthetic */ Context b(a r0) {
        return r0.a;
    }

    private void b(final int r2) {
        if (this.z == true) goto L5;
        a(this.r);
    L5:
        a(new b0(this, r2));
    }

    private /* synthetic */ void b(MotionEvent r10) {
        if (this.u == null) goto L6;
        return;
    L6:
        if ((this.s instanceof com.applovin.impl.sdk.ad.a) == true) goto L9;
        return;
    L9:
        if (this.o != null) goto L11;
        return;
    L11:
        com.applovin.impl.sdk.ad.a r2 = (com.applovin.impl.sdk.ad.a) this.s;
        Context r0 = this.a;
        if ((r0 instanceof Activity) == false) goto L14;
        Activity r1 = (Activity) r0;
    L15:
        if (r1 != null) goto L17;
    L24:
        com.applovin.impl.sdk.t.h("AppLovinAdView", "Unable to expand ad. No Activity found.");
        Uri r5 = r2.j();
        if (r5 == null) goto L27;
        this.d.trackAndLaunchClick(r2, k(), this, r5, r10, this.A, null);
    L27:
        this.o.a("javascript:al_onFailedExpand();");
        return;
    L17:
        if (r1.isFinishing() == true) goto L24;
        ViewGroup r11 = this.b;
        if (r11 == null) goto L21;
        r11.removeView(this.o);
    L21:
        f r12 = new f(r2, this.o, r1, this.c);
        this.u = r12;
        r12.setOnDismissListener(new w(this));
        this.u.show();
        bc.c(this.D, this.s, (AppLovinAdView) this.b);
        if (this.s.isOpenMeasurementEnabled() == false) goto L29;
        this.s.getAdEventTracker().a(this.u.c());
        return;
    L29:
        return;
    L14:
        r1 = ar.a(this.o, this.c);
        goto L15
    }

    private static void b(View r6, AppLovinAdSize r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        DisplayMetrics r0 = r6.getResources().getDisplayMetrics();
        String r1 = r7.getLabel();
        AppLovinAdSize r2 = AppLovinAdSize.INTERSTITIAL;
        int r4 = -1;
        if (r1.equals(r2.getLabel()) == false) goto L8;
        int r3 = -1;
    L12:
        if (r7.getLabel().equals(r2.getLabel()) == false) goto L15;
    L18:
        ViewGroup.LayoutParams r8 = r6.getLayoutParams();
        if (r8 != null) goto L21;
        r8 = new RelativeLayout.LayoutParams(-2, -2);
    L21:
        r8.width = r3;
        r8.height = r4;
        if ((r8 instanceof RelativeLayout.LayoutParams) == false) goto L24;
        ((RelativeLayout.LayoutParams) r8).addRule(13);
    L24:
        r6.setLayoutParams(r8);
        return;
    L15:
        if (r7.getHeight() != (-1)) goto L17;
        r4 = r0.heightPixels;
        goto L18
    L17:
        r4 = (int) TypedValue.applyDimension(1, r7.getHeight(), r0);
        goto L18
    L8:
        if (r7.getWidth() != (-1)) goto L10;
        r3 = r0.widthPixels;
        goto L12
    L10:
        r3 = (int) TypedValue.applyDimension(1, r7.getWidth(), r0);
        goto L12
    }

    private /* synthetic */ void b(WebView r6) {
        this.s.getAdEventTracker().c(r6);
        k r0 = this.p;
        if (r0 != null) goto L5;
    L7:
        this.s.getAdEventTracker().a(r6);
    L8:
        this.s.getAdEventTracker().h();
        this.s.getAdEventTracker().g();
        return;
    L5:
        if (r0.a() == false) goto L7;
        ig r1 = this.s.getAdEventTracker();
        k r2 = this.p;
        r1.b(r6, Collections.singletonList(new kg(r2, FriendlyObstructionPurpose.NOT_VISIBLE, r2.getIdentifier())));
        goto L8
    }

    private void c() {
        a(new p(this));
    }

    static /* synthetic */ boolean c(a r0) {
        return r0.z;
    }

    static /* synthetic */ AppLovinAdViewEventListener d(a r0) {
        return r0.D;
    }

    private void d() {
        a(new c0(this));
    }

    public static /* synthetic */ void d(WebView r0) {
        a(r0);
    }

    static /* synthetic */ com.applovin.impl.sdk.ad.b e(a r0) {
        return r0.s;
    }

    public static /* synthetic */ void e(a r0, MotionEvent r1) {
        r0.b(r1);
    }

    static /* synthetic */ com.applovin.impl.adview.b f(a r0) {
        return r0.o;
    }

    public static qb f() {
        AtomicReference r0 = G;
        Object r1 = r0.get();
        if (r1 != null) goto L13;
        monitor-enter(r0);
        r1 = r0.get();     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        r1 = new qb.d();     // Catch: Throwable -> L10
        r0.set(r1);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L13:
        if (r1 != r0) goto L16;
        r1 = null;
    L16:
        return (qb) r1;
    }

    public static /* synthetic */ void f(a r0, int r1) {
        r0.a(r1);
    }

    static /* synthetic */ void g(a r0) {
        r0.w();
    }

    static /* synthetic */ com.applovin.impl.sdk.t h(a r0) {
        return r0.f;
    }

    static /* synthetic */ k i(a r0) {
        return r0.p;
    }

    static /* synthetic */ Map j(a r0) {
        return r0.i;
    }

    public static /* synthetic */ void k(a r0) {
        r0.p();
    }

    public static /* synthetic */ void l(a r0) {
        r0.t();
    }

    public static /* synthetic */ com.applovin.impl.adview.b m(a r0) {
        return r0.o();
    }

    public static /* synthetic */ void n(a r0, WebView r1) {
        r0.b(r1);
    }

    private /* synthetic */ com.applovin.impl.adview.b o() {
        return new com.applovin.impl.adview.b(this.c, this.a.getApplicationContext());
    }

    public static /* synthetic */ void o(a r0) {
        r0.u();
    }

    private /* synthetic */ void p() {
        this.o.loadDataWithBaseURL("/", "<html></html>", "text/html", null, "");
    }

    public static /* synthetic */ void p(a r0) {
        r0.s();
    }

    private /* synthetic */ void q() {
        d();
        if (this.b == null) goto L12;
        com.applovin.impl.adview.b r0 = this.o;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getParent() != null) goto L14;
        this.b.addView(this.o);
        b(this.o, this.s.getSize());
        if (this.s.isOpenMeasurementEnabled() == false) goto L15;
        this.s.getAdEventTracker().a(this.o);
        return;
    L15:
        return;
    L14:
        return;
    }

    public static /* synthetic */ void q(a r0, AppLovinAd r1) {
        r0.a(r1);
    }

    private /* synthetic */ void r() {
        if (this.o != null) goto L5;
    L7:
        F();
        return;
    L5:
        if (this.u == null) goto L7;
        a();
        goto L7
    }

    public static /* synthetic */ void r(a r0) {
        r0.r();
    }

    private /* synthetic */ void s() {
        if (this.u != null) goto L5;
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.f.a("AppLovinAdView", "Detaching expanded ad: " + this.u.b());
    L7:
        this.v = this.u;
        this.u = null;
        a(this.j);
    }

    public static /* synthetic */ void s(a r0) {
        r0.q();
    }

    private /* synthetic */ void t() {
        f r0 = this.v;
        if (r0 != null) goto L7;
        if (this.u != null) goto L7;
        return;
    L7:
        if (r0 == null) goto L9;
        com.applovin.impl.sdk.ad.a r1 = r0.b();
        this.v.dismiss();
        this.v = null;
    L10:
        bc.a(this.D, r1, (AppLovinAdView) this.b);
        return;
    L9:
        r1 = this.u.b();
        this.u.dismiss();
        this.u = null;
        goto L10
    }

    public static /* synthetic */ void t(a r0, DialogInterface r1) {
        r0.a(r1);
    }

    private /* synthetic */ void u() {
        g().loadUrl("chrome://crash");
    }

    private void w() {
        com.applovin.impl.sdk.ad.b r0 = this.s;
        lc r1 = new lc();
        r1.a().a(r0).a(k());
        if (zp.a(r0.getSize()) == true) goto L5;
        r1.a().a("Fullscreen Ad Properties").b(r0);
    L5:
        r1.a(this.c);
        r1.a();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.f.a("AppLovinAdView", r1.toString());
        return;
    }

    public void A() {
        if (com.applovin.impl.e0.a(this.o) == false) goto L6;
        this.c.F().c(aa.r);
        return;
    }

    public void B() {
        if (this.y == true) goto L5;
        return;
    L5:
        bc.b(this.C, this.s);
        if (this.s == null) goto L13;
        if (this.s.isOpenMeasurementEnabled() == false) goto L13;
        if (zp.a(this.s.getSize()) == false) goto L13;
        this.s.getAdEventTracker().f();
    L13:
        if (this.o == null) goto L21;
        if (this.u == null) goto L21;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.f.a("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
    L19:
        c();
        return;
    L21:
        if (com.applovin.impl.sdk.t.a() == false) goto L25;
        this.f.a("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
        return;
    }

    public void C() {
        this.A = true;
    }

    public void D() {
        this.A = false;
    }

    public void E() {
        if (this.y == true) goto L5;
        return;
    L5:
        if (this.z == true) goto L10;
        this.z = true;
        return;
    }

    public void G() {
        if (this.y == true) goto L5;
        return;
    L5:
        AppLovinAd r0 = (AppLovinAd) this.w.getAndSet(null);
        if (r0 == null) goto L8;
        c(r0);
    L8:
        this.z = false;
    }

    public void a() {
        a(new u(this));
    }

    public void a(final MotionEvent r2) {
        a(new q(this, r2));
    }

    public void a(final WebView r5, String r6) {
        if (this.s != null) goto L5;
        return;
    L5:
        a(new x(r5));
        if (((Boolean) this.c.a(oj.m6)).booleanValue() == false) goto L27;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.startsWith(this.s.h()) == true) goto L27;
        return;
    L27:
    L22:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinAdView", "Exception while notifying ad display listener", th);
        com.applovin.impl.sdk.k r0 = this.c;
        if (r0 == null) goto L33;
        r0.B().a("AppLovinAdView", "onAdHtmlLoaded", th);
        return;
    L33:
        return;
    L12:
        if (this.s == this.t) goto L30;
        this.t = this.s;     // Catch: Throwable -> L22
        this.o.setAdHtmlLoaded(true);     // Catch: Throwable -> L22
        if (this.C == null) goto L17;
        this.c.v().d(this.s);     // Catch: Throwable -> L22
        bc.a(this.C, this.s);     // Catch: Throwable -> L22
        this.o.a("javascript:al_onAdViewRendered();");     // Catch: Throwable -> L22
    L17:
        if ((this.s instanceof com.applovin.impl.sdk.ad.a) == true) goto L19;
        return;
    L19:
        if (this.s.isOpenMeasurementEnabled() == false) goto L32;
        this.c.l0().a(new kn(this.c, "StartOMSDK", new y(this, r5)), sm.b.f, 500);     // Catch: Throwable -> L22
        return;
    L32:
        return;
    }

    public void a(AppLovinAdView r7, Context r8, AppLovinAdSize r9, String r10, AppLovinSdk r11, AttributeSet r12) {
        if (r7 == null) goto L19;
        if (r8 != null) goto L6;
        com.applovin.impl.sdk.t.h("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
        return;
    L6:
        if (r9 != null) goto L10;
        r9 = com.applovin.impl.e0.a(r12);
        if (r9 != null) goto L10;
        r9 = AppLovinAdSize.BANNER;
    L10:
        AppLovinAdSize r3 = r9;
        if (r11 != null) goto L13;
        r11 = AppLovinSdk.getInstance(r8);
    L13:
        if (r11 == null) goto L20;
        a(r7, r11.a(), r3, r10, r8);
        if (com.applovin.impl.e0.b(r12) == false) goto L21;
        v();
        return;
    L21:
        return;
    L20:
        return;
    L19:
        throw new IllegalArgumentException("No parent view specified");
    }

    public void a(AppLovinAdViewEventListener r1) {
        this.D = r1;
    }

    public void a(b r1) {
        this.h = r1;
    }

    public void a(com.applovin.impl.g0 r1) {
        this.F = r1;
    }

    void a(com.applovin.impl.sdk.ad.b r9, AppLovinAdView r10, Uri r11, MotionEvent r12, Bundle r13) {
        if (r10 == null) goto L5;
        this.d.trackAndLaunchClick(r9, r10, this, r11, r12, this.A, r13);
    L7:
        bc.a(this.E, r9);
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.f.b("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        goto L7
    }

    public void a(AppLovinAd r5, String r6) {
        if (r5 == null) goto L42;
        zp.b(r5, this.c);
        if (this.y == false) goto L39;
        com.applovin.impl.sdk.ad.b r7 = (com.applovin.impl.sdk.ad.b) zp.a(r5, this.c);
        if (r7 != null) goto L10;
        com.applovin.impl.sdk.t.h("AppLovinAdView", "Unable to retrieve the loaded ad: " + r5);
        bc.a(this.C, "Unable to retrieve the loaded ad");
        return;
    L10:
        if (r7 != this.s) goto L20;
        com.applovin.impl.sdk.t.h("AppLovinAdView", "Attempting to show ad again: " + r7);
        if (((Boolean) this.c.a(oj.Y1)).booleanValue() == true) goto L14;
        return;
    L14:
        if ((this.C instanceof lb) == false) goto L17;
        bc.a(this.C, "Attempting to show ad again");
        return;
    L17:
        throw new IllegalStateException("Attempting to show ad again");
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.f.a("AppLovinAdView", "Rendering ad #" + r7.getAdIdNumber() + " (" + r7.getSize() + ")");
    L22:
        bc.b(this.C, this.s);
        if (this.s != null) goto L25;
    L27:
        this.w.set(null);
        this.t = null;
        this.s = r7;
        if (this.s.A0() == false) goto L31;
        this.l = this.c.w().a(this);
        this.c.w().b(this.s.A(), this.l);
    L31:
        if (this.z == true) goto L36;
        if (zp.a(this.j) == false) goto L36;
        this.c.i().trackImpression(r7);
    L36:
        if (this.u == null) goto L38;
        c();
    L38:
        a(this.q);
        return;
    L25:
        if (this.s.isOpenMeasurementEnabled() == false) goto L27;
        this.s.getAdEventTracker().f();
        goto L27
    L39:
        com.applovin.impl.sdk.t.i("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
        return;
    L42:
        throw new IllegalArgumentException("No ad specified");
    }

    public void a(AppLovinAdClickListener r1) {
        this.E = r1;
    }

    public void a(AppLovinAdDisplayListener r1) {
        this.C = r1;
    }

    public void a(AppLovinAdLoadListener r1) {
        this.B = r1;
    }

    protected void a(AppLovinAdSize r5) {
    L14:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinAdView", "Failed to initialize AdWebView", th);
        this.c.B().a("AppLovinAdView", "initAdWebView", th);
        this.x.set(true);
        return;
    L4:
        if (((Boolean) this.c.a(oj.G1)).booleanValue() == false) goto L7;
        com.applovin.impl.adview.b r1 = (com.applovin.impl.adview.b) f().a(new s(this));     // Catch: Throwable -> L14
    L6:
        this.o = r1;     // Catch: Throwable -> L14
        this.o.a(this.m);     // Catch: Throwable -> L14
        this.o.setBackgroundColor(0);
        this.o.setWillNotCacheDrawing(false);
        this.b.setBackgroundColor(0);
        this.b.addView(this.o);
        b(this.o, r5);
        if (this.y == true) goto L12;
        a(this.r);
    L12:
        a(new t(this));
        this.y = true;
        return;
    L7:
        r1 = new com.applovin.impl.adview.b(this.c, this.a);     // Catch: Throwable -> L14
        goto L6
    }

    public void a(String r2, Object r3) {
        this.i.put(r2, r3);
    }

    public void b() {
        a(new z(this));
    }

    void b(final AppLovinAd r4) {
        if (r4 == null) goto L12;
        if (this.z == true) goto L7;
        c(r4);
    L10:
        a(new v(this, r4));
        return;
    L7:
        this.w.set(r4);
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.f.a("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
        goto L10
    L12:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.f.b("AppLovinAdView", "No provided when to the view controller");
    L14:
        b(-1);
    }

    public void c(WebView r2) {
        a(r2, null);
    }

    public void c(AppLovinAd r2) {
        a(r2, null);
    }

    public AppLovinAdViewEventListener e() {
        return this.D;
    }

    public com.applovin.impl.adview.b g() {
        return this.o;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return a.class.getSimpleName();
    }

    public com.applovin.impl.g0 h() {
        return this.F;
    }

    public com.applovin.impl.sdk.ad.b i() {
        return this.s;
    }

    public androidx.browser.customtabs.m j() {
        return this.l;
    }

    public AppLovinAdView k() {
        return (AppLovinAdView) this.b;
    }

    public com.applovin.impl.sdk.k l() {
        return this.c;
    }

    public AppLovinAdSize m() {
        return this.j;
    }

    public String n() {
        return this.k;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r2) {
        if ("crash_applovin_ad_webview".equals(r2.getTopic()) == false) goto L6;
        a(new a0(this));
        return;
    }

    public void v() {
        if (this.c != null) goto L5;
    L11:
        com.applovin.impl.sdk.t.i("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        return;
    L5:
        if (this.n == null) goto L11;
        if (this.a == null) goto L11;
        if (this.y == false) goto L11;
        this.d.loadNextAd(this.k, this.j, this.n);
    }

    public void x() {
        if ((this.a instanceof r6) == true) goto L5;
        return;
    L5:
        if (this.s != null) goto L7;
        return;
    L7:
        if (this.s.R() != com.applovin.impl.sdk.ad.b.EnumC0139b.b) goto L12;
        ((r6) this.a).dismiss();
        return;
    }

    public void y() {
        if (this.u == null) goto L5;
    L11:
        a();
        return;
    L5:
        if (this.v != null) goto L11;
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.f.a("AppLovinAdView", "Ad: " + this.s + " closed.");
    L10:
        a(this.r);
        bc.b(this.C, this.s);
        this.s = null;
    }

    public void z() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.f.a("AppLovinAdView", "AdView fully watched...");
    L5:
        b r0 = this.h;
        if (r0 == null) goto L9;
        r0.a(this);
        return;
    }
}
