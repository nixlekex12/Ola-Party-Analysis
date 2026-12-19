package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.bc;
import com.applovin.impl.be;
import com.applovin.impl.de;
import com.applovin.impl.gf;
import com.applovin.impl.h8;
import com.applovin.impl.kn;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.qe;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.v;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class MaxFullscreenAdImpl extends com.applovin.impl.mediation.ads.a implements com.applovin.impl.sdk.a.InterfaceC0138a, v.b {
    private final b a;
    private final WeakReference b;
    private final com.applovin.impl.mediation.b c;
    private final Object d;
    private de e;
    private d f;
    private de g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private boolean j;
    private boolean k;
    private WeakReference l;
    protected final c listenerWrapper;
    private WeakReference m;
    private WeakReference n;

    class a implements e {
        final /* synthetic */ Activity a;
        final /* synthetic */ Context b;
        final /* synthetic */ com.applovin.impl.mediation.d.b c;
        final /* synthetic */ MaxFullscreenAdImpl d;

        a(MaxFullscreenAdImpl r1, Activity r2, Context r3, com.applovin.impl.mediation.d.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.e
        public void a() {
            Context r0 = this.a;
            if (r0 == null) goto L5;
        L4:
            Context r8 = r0;
            MediationServiceImpl r1 = this.d.sdk.S();
            MaxFullscreenAdImpl r2 = this.d;
            r1.loadAd(r2.adUnitId, null, r2.adFormat, this.c, r2.localExtraParameters, r2.extraParameters, r8, r2.listenerWrapper);
            return;
        L5:
            r0 = this.b;
            if (r0 != null) goto L4;
            if (this.d.sdk.p0() == null) goto L11;
            r0 = this.d.sdk.p0();
            goto L4
        L11:
            r0 = com.applovin.impl.sdk.k.k();
            goto L4
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.e
        public void a(MaxError r5) {
            if (((Boolean) this.d.sdk.a(qe.L7)).booleanValue() == false) goto L9;
            t r0 = this.d.logger;
            if (t.a() == false) goto L7;
            MaxFullscreenAdImpl r1 = this.d;
            r1.logger.a(r1.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + this.d.adUnitId + ", error=" + r5 + "), listener=" + this.d.adListener);
        L7:
            MaxFullscreenAdImpl r2 = this.d;
            bc.a(r2.adListener, r2.adUnitId, r5, true);
            return;
        }
    }

    public interface b {
        Activity getActivity();
    }

    private class c implements MaxAdListener, MaxRewardedAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.InterfaceC0128a {
        final /* synthetic */ MaxFullscreenAdImpl a;

        private c(MaxFullscreenAdImpl r1) {
            this.a = r1;
        }

        /* synthetic */ c(MaxFullscreenAdImpl r1, a r2) {
            this(r1);
        }

        private /* synthetic */ void a() {
            MaxFullscreenAdImpl.a(this.a, true);
            this.a.loadAd();
        }

        public static /* synthetic */ void a(c r0, MaxAd r1) {
            r0.b(r1);
        }

        private /* synthetic */ void a(MaxAd r5) {
            MaxFullscreenAdImpl.a(this.a, r5);
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdListener.onAdHidden(ad=" + r5 + "), listener=" + this.a.adListener);
        L5:
            bc.e(this.a.adListener, r5, true);
        }

        private /* synthetic */ void a(MaxAd r4, boolean r5, de r6, MaxError r7) {
            MaxFullscreenAdImpl.a(this.a, r4);
            if (r5 == false) goto L5;
        L9:
            t r8 = this.a.logger;
            if (t.a() == false) goto L12;
            MaxFullscreenAdImpl r9 = this.a;
            r9.logger.a(r9.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r4 + ", error=" + r7 + "), listener=" + this.a.adListener);
        L12:
            bc.a(this.a.adListener, r4, r7, true);
            return;
        L5:
            if (r6.r0() == false) goto L9;
            if (this.a.sdk.M().d(this.a.adUnitId) == false) goto L9;
            AppLovinSdkUtils.runOnUiThread(true, new q(this));
        }

        private /* synthetic */ void a(String r5, MaxError r6) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + r5 + ", error=" + r6 + "), listener=" + this.a.adListener);
        L5:
            bc.a(this.a.adListener, r5, r6, true);
        }

        public static /* synthetic */ void b(c r0, MaxAd r1, boolean r2, de r3, MaxError r4) {
            r0.a(r1, r2, r3, r4);
        }

        private /* synthetic */ void b(MaxAd r5) {
            if (MaxFullscreenAdImpl.b(this.a) == false) goto L5;
            MaxFullscreenAdImpl.g(this.a);
            return;
        L5:
            t r0 = this.a.logger;
            if (t.a() == false) goto L8;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdListener.onAdLoaded(ad=" + r5 + "), listener=" + this.a.adListener);
        L8:
            bc.f(this.a.adListener, r5, true);
        }

        public static /* synthetic */ void c(c r0) {
            r0.a();
        }

        public static /* synthetic */ void d(c r0, MaxAd r1) {
            r0.a(r1);
        }

        public static /* synthetic */ void e(c r0, String r1, MaxError r2) {
            r0.a(r1, r2);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdListener.onAdClicked(ad=" + r5 + "), listener=" + this.a.adListener);
        L5:
            bc.a(this.a.adListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(final MaxAd r10, final MaxError r11) {
            final boolean r4 = MaxFullscreenAdImpl.b(this.a);
            MaxFullscreenAdImpl.a(this.a, false);
            final de r5 = (de) r10;
            MaxFullscreenAdImpl.a(this.a, d.a, new m(this, r10, r4, r5, r11));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd r5) {
            de r1 = (de) r5;
            MaxFullscreenAdImpl.b(this.a, r1);
            MaxFullscreenAdImpl.a(this.a, false);
            this.a.sdk.f().a(r1);
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r2 = this.a;
            r2.logger.a(r2.tag, "MaxAdListener.onAdDisplayed(ad=" + r5 + "), listener=" + this.a.adListener);
        L5:
            bc.c(this.a.adListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(final MaxAd r4) {
            MaxFullscreenAdImpl.a(this.a, false);
            MaxFullscreenAdImpl.a(this.a, d.a, new n(this, r4));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String r4, final MaxError r5) {
            MaxFullscreenAdImpl.h(this.a);
            MaxFullscreenAdImpl.a(this.a, d.a, new p(this, r4, r5));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(final MaxAd r7) {
            Object r0 = MaxFullscreenAdImpl.a(this.a);
            monitor-enter(r0);
            de r1 = MaxFullscreenAdImpl.d(this.a);     // Catch: Throwable -> L18
            monitor-exit(r0);     // Catch: Throwable -> L18
            this.a.sdk.E().a(this.a.adUnitId);
            MaxFullscreenAdImpl.a(this.a, (de) r7);
            if (MaxFullscreenAdImpl.e(this.a).compareAndSet(true, false) == false) goto L16;
            this.a.extraParameters.remove("expired_ad_ad_unit_id");
            if (MaxFullscreenAdImpl.f(this.a).compareAndSet(true, false) == false) goto L11;
            MaxFullscreenAdImpl.g(this.a);
        L11:
            t r2 = this.a.logger;
            if (t.a() == false) goto L14;
            MaxFullscreenAdImpl r3 = this.a;
            r3.logger.a(r3.tag, "MaxAdListener.onExpiredAdReloaded(expiredAd=" + r1 + ", newAd=" + r7 + "), listener=" + this.a.expirationListener);
        L14:
            bc.a(this.a.expirationListener, r1, r7, true);
            return;
        L16:
            MaxFullscreenAdImpl.a(this.a, d.c, new o(this, r7));
            return;
        L18:
            th = move-exception;
            throw th;
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + r5 + "), listener=" + this.a.requestListener);
        L5:
            bc.a(this.a.requestListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + r5 + "), listener=" + this.a.revenueListener);
        L5:
            bc.a(this.a.revenueListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoCompleted(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxRewardedAdListener.onRewardedVideoCompleted(ad=" + r5 + "), listener=" + this.a.adListener);
        L5:
            bc.g(this.a.adListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoStarted(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxRewardedAdListener.onRewardedVideoStarted(ad=" + r5 + "), listener=" + this.a.adListener);
        L5:
            bc.h(this.a.adListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd r5, MaxReward r6) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxFullscreenAdImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxRewardedAdListener.onUserRewarded(ad=" + r5 + ", reward=" + r6 + "), listener=" + this.a.adListener);
        L5:
            bc.a(this.a.adListener, r5, r6, true);
        }
    }

    public static final enum d extends Enum {
        public static final d a = null;
        public static final d b = null;
        public static final d c = null;
        public static final d d = null;
        public static final d f = null;
        private static final /* synthetic */ d[] g = null;

        static {
            a = new d("IDLE", 0);
            b = new d("LOADING", 1);
            c = new d("READY", 2);
            d = new d("SHOWING", 3);
            f = new d("DESTROYED", 4);
            g = a();
        }

        private d(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b, c, d, f};
        }

        public static d valueOf(String r1) {
            return (d) Enum.valueOf(d.class, r1);
        }

        public static d[] values() {
            return (d[]) g.clone();
        }
    }

    private interface e {
        void a();

        void a(MaxError r1);
    }

    public MaxFullscreenAdImpl(String r1, MaxAdFormat r2, b r3, String r4, com.applovin.impl.sdk.k r5, Context r6) {
        super(r1, r2, r4, r5);
        this.d = new Object();
        this.e = null;
        this.f = d.a;
        this.g = null;
        this.h = new AtomicBoolean();
        this.i = new AtomicBoolean();
        this.l = new WeakReference(null);
        this.m = new WeakReference(null);
        this.n = new WeakReference(null);
        this.a = r3;
        this.listenerWrapper = new c(this, null);
        this.c = new com.applovin.impl.mediation.b(r5);
        this.b = new WeakReference(r6);
        r5.h().a(this);
        t.g(r4, "Created new " + r4 + " (" + this + ")");
    }

    static /* synthetic */ Object a(MaxFullscreenAdImpl r0) {
        return r0.d;
    }

    private void a() {
        Object r0 = this.d;
        monitor-enter(r0);
        de r1 = this.e;     // Catch: Throwable -> L8
        this.e = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.sdk.S().destroyAd(r1);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void a(de r5) {
        if (this.sdk.f().a(r5, this) == false) goto L9;
        if (t.a() == false) goto L7;
        this.logger.a(this.tag, "Handle ad loaded for regular ad: " + r5);
    L7:
        this.e = r5;
        return;
    L9:
        if (t.a() == false) goto L11;
        this.logger.a(this.tag, "Loaded an expired ad, running expire logic...");
    L11:
        onAdExpired(r5);
    }

    private void a(d r8, e r9) {
        MaxErrorImpl r0 = new MaxErrorImpl(-1);
        d r1 = this.f;
        Object r2 = this.d;
        monitor-enter(r2);
        d r3 = d.a;     // Catch: Throwable -> L95
        if (r1 == r3) goto L7;
        d r4 = d.b;     // Catch: Throwable -> L95
        if (r1 != r4) goto L38;
        if (r8 == r3) goto L71;
        if (r8 != r4) goto L27;
        r0 = new MaxErrorImpl(-26, "An ad is already loading");     // Catch: Throwable -> L95
        String r5 = this.tag;     // Catch: Throwable -> L95
        String r6 = r0.getMessage();     // Catch: Throwable -> L95
    L15:
        t.h(r5, r6);     // Catch: Throwable -> L95
    L81:
        boolean r7 = false;
    L82:
        if (r7 == false) goto L88;
        if (t.a() == false) goto L86;
        this.logger.a(this.tag, "Transitioning from " + this.f + " to " + r8 + "...");     // Catch: Throwable -> L95
    L86:
        this.f = r8;     // Catch: Throwable -> L95
    L90:
        monitor-exit(r2);     // Catch: Throwable -> L95
        if (r7 == false) goto L93;
        r9.a();
        return;
    L93:
        r9.a(r0);
        return;
    L88:
        if (t.a() == false) goto L90;
        this.logger.k(this.tag, "Not allowed to transition from " + this.f + " to " + r8);     // Catch: Throwable -> L95
        goto L90
    L27:
        if (r8 == d.c) goto L71;
        if (r8 != d.d) goto L33;
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = "An ad is not ready to be shown yet";
        goto L15
    L33:
        if (r8 == d.f) goto L71;
        if (t.a() == false) goto L81;
        t r10 = this.logger;     // Catch: Throwable -> L95
        String r11 = this.tag;     // Catch: Throwable -> L95
        String r12 = "Unable to transition to: " + r8;     // Catch: Throwable -> L95
    L19:
        r10.b(r11, r12);     // Catch: Throwable -> L95
    L71:
        r7 = true;
        goto L82
    L38:
        d r13 = d.c;     // Catch: Throwable -> L95
        if (r1 != r13) goto L57;
        if (r8 == r3) goto L71;
        if (r8 != r4) goto L44;
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = "An ad is already loaded";
        goto L15
    L44:
        if (r8 != r13) goto L49;
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "An ad is already marked as ready";
        goto L19
    L49:
        if (r8 == d.d) goto L71;
        if (r8 == d.f) goto L71;
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "Unable to transition to: " + r8;     // Catch: Throwable -> L95
        goto L19
    L57:
        d r14 = d.d;     // Catch: Throwable -> L95
        if (r1 != r14) goto L76;
        if (r8 == r3) goto L71;
        if (r8 != r4) goto L63;
        r0 = new MaxErrorImpl(-27, "Can not load another ad while the ad is showing");     // Catch: Throwable -> L95
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = r0.getMessage();     // Catch: Throwable -> L95
        goto L15
    L63:
        if (r8 == r13) goto L65;
        if (r8 != r14) goto L70;
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = "The ad is already showing, not showing another one";
        goto L15
    L70:
        if (r8 == d.f) goto L71;
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "Unable to transition to: " + r8;     // Catch: Throwable -> L95
        goto L19
    L65:
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "An ad is already showing, ignoring";
        goto L19
    L76:
        if (r1 != d.f) goto L79;
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = "No operations are allowed on a destroyed instance";
        goto L15
    L79:
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "Unknown state: " + this.f;     // Catch: Throwable -> L95
        goto L19
    L7:
        if (r8 == d.b) goto L71;
        if (r8 == d.f) goto L71;
        if (r8 != d.d) goto L17;
        r5 = this.tag;     // Catch: Throwable -> L95
        r6 = "No ad is loading or loaded";
        goto L15
    L17:
        if (t.a() == false) goto L81;
        r10 = this.logger;     // Catch: Throwable -> L95
        r11 = this.tag;     // Catch: Throwable -> L95
        r12 = "Unable to transition to: " + r8;     // Catch: Throwable -> L95
    L95:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void a(MaxFullscreenAdImpl r0, de r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(MaxFullscreenAdImpl r0, d r1, e r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(MaxFullscreenAdImpl r0, MaxAd r1) {
        r0.a(r1);
    }

    private void a(MaxAd r3) {
        this.sdk.f().a((de) r3);
        this.c.a();
        a();
        this.sdk.V().a((be) r3);
    }

    private /* synthetic */ void a(String r6) {
        de r0 = this.e;
        a(r0);
        MaxErrorImpl r1 = new MaxErrorImpl(-4205, r6);
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r0 + ", error=" + r1 + "), listener=" + this.adListener);
    L5:
        bc.a(this.adListener, r0, r1, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r1, r0);
    }

    private void a(String r3, String r4) {
        this.c.e(this.e);
        this.e.g(r3);
        this.e.f(r4);
        this.sdk.v().d(this.e);
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Showing ad for '" + this.adUnitId + "'; loaded ad: " + this.e + "...");
    L5:
        a(this.e);
    }

    private /* synthetic */ void a(String r2, String r3, Activity r4) {
        a(r2, r3);
        this.j = false;
        this.l = new WeakReference(r4);
        this.sdk.S().showFullscreenAd(this.e, r4, this.listenerWrapper);
    }

    private /* synthetic */ void a(String r7, String r8, Activity r9, ViewGroup r10, Lifecycle r11) {
        a(r7, r8);
        this.j = true;
        this.l = new WeakReference(r9);
        this.m = new WeakReference(r10);
        this.n = new WeakReference(r11);
        this.sdk.S().showFullscreenAd(this.e, r10, r11, r9, this.listenerWrapper);
    }

    private boolean a(Activity r13, String r14) {
        if (r13 != null) goto L9;
        if (MaxAdFormat.APP_OPEN == this.adFormat) goto L9;
        throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
    L9:
        if (this.f != d.f) goto L16;
        boolean r0 = zp.c(this.sdk);
        this.sdk.B().a(com.applovin.impl.sdk.o.b.l, "attemptingToShowDestroyedAd", CollectionUtils.hashMap("details", "debug=" + r0));
        if (r0 == false) goto L16;
        throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + this.adUnitId);
    L16:
        if (isReady() == true) goto L24;
        String r15 = "Attempting to show ad before it is ready - please check ad readiness using " + this.tag + "#isReady()";
        t.h(this.tag, r15);
        MaxErrorImpl r1 = new MaxErrorImpl(-24, r15);
        gf r16 = new gf(this.adUnitId, this.adFormat, r14);
        if (t.a() == false) goto L20;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r16 + ", error=" + r1 + "), listener=" + this.adListener);
    L20:
        bc.a(this.adListener, r16, r1, true);
        if (this.e == null) goto L23;
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r1, this.e);
    L23:
        return false;
    L24:
        Long r17 = (Long) this.sdk.a(qe.o7);
        Long r2 = (Long) this.sdk.a(qe.h7);
        if (r17.longValue() <= 0) goto L33;
        if (this.e.getTimeToLiveMillis() >= r2.longValue()) goto L29;
    L30:
        this.i.set(true);
        this.sdk.l0().a(new kn(this.sdk, "handleShowOnLoadTimeoutError", new j(this)), sm.b.d, r17.longValue());
        return false;
    L29:
        if (this.h.get() == true) goto L30;
    L33:
        if (zp.a(com.applovin.impl.sdk.k.k()) == 0) goto L48;
        if (this.sdk.g0().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() == false) goto L48;
        if (zp.c(this.sdk) == true) goto L46;
        if (((Boolean) this.sdk.a(qe.A7)).booleanValue() == false) goto L48;
        t.h(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
        MaxErrorImpl r18 = new MaxErrorImpl(MaxErrorCodes.DONT_KEEP_ACTIVITIES_ENABLED, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
        if (t.a() == false) goto L43;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.e + ", error=" + r18 + "), listener=" + this.adListener);
    L43:
        bc.a(this.adListener, this.e, r18, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r18, this.e);
        return false;
    L46:
        throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
    L48:
        if (this.sdk.E().d() == false) goto L50;
    L68:
        t.h(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
        if (((Boolean) this.sdk.a(qe.K7)).booleanValue() == true) goto L71;
    L76:
        MaxErrorImpl r19 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
        if (t.a() == false) goto L79;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.e + ", error=" + r19 + "), listener=" + this.adListener);
    L79:
        bc.a(this.adListener, this.e, r19, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r19, this.e);
        return false;
    L71:
        if (this.g == null) goto L74;
        HashMap<String, String> r9 = CollectionUtils.hashMap("source", this.tag);
        r9.put("adapter_version", this.g.y());
        r9.put("error_message", "Attempting to show ad when another fullscreen ad is already showing");
        this.sdk.B().a(com.applovin.impl.sdk.o.b.i, this.g, r9, 0);
        goto L76
    L74:
        if (t.a() == false) goto L76;
        this.logger.a(this.tag, "Unable to submit error report for previously displayed ad because it doesn't exist");
        goto L76
    L50:
        if (this.sdk.E().c() == true) goto L68;
        String r110 = this.sdk.g0().getExtraParameters().get("fullscreen_ads_block_showing_if_activity_is_finishing");
        if (StringUtils.isValidString(r110) == false) goto L58;
        if (Boolean.valueOf(r110).booleanValue() == false) goto L58;
    L59:
        if (r13 != null) goto L61;
    L67:
        return true;
    L61:
        if (r13.isFinishing() == false) goto L67;
        t.h(this.tag, "Attempting to show ad when activity is finishing");
        MaxErrorImpl r111 = new MaxErrorImpl(MaxErrorCodes.NO_ACTIVITY, "Attempting to show ad when activity is finishing");
        if (t.a() == false) goto L65;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.e + ", error=" + r111 + "), listener=" + this.adListener);
    L65:
        bc.a(this.adListener, this.e, r111, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r111, this.e);
        return false;
    L58:
        if (((Boolean) this.sdk.a(qe.g7)).booleanValue() == false) goto L67;
        goto L59
    }

    static /* synthetic */ boolean a(MaxFullscreenAdImpl r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ de b(MaxFullscreenAdImpl r0, de r1) {
        r0.g = r1;
        return r1;
    }

    private /* synthetic */ void b() {
        Object r0 = this.d;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.e != null) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.sdk.h().b(this);
        this.c.a();
        c(this);
        return;
    L7:
        if (t.a() == false) goto L9;
        this.logger.a(this.tag, "Destroying ad for '" + this.adUnitId + "'; current ad: " + this.e + "...");     // Catch: Throwable -> L13
    L9:
        this.sdk.S().destroyAd(this.e);     // Catch: Throwable -> L13
        goto L10
    }

    private /* synthetic */ void b(String r6) {
        de r0 = this.e;
        a(r0);
        MaxErrorImpl r1 = new MaxErrorImpl(-4205, r6);
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r0 + ", error=" + r1 + "), listener=" + this.adListener);
    L5:
        bc.a(this.adListener, r0, r1, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r1, r0);
    }

    static /* synthetic */ boolean b(MaxFullscreenAdImpl r0) {
        return r0.k;
    }

    private /* synthetic */ void c() {
        if (this.i.compareAndSet(true, false) == false) goto L11;
        t.h(this.tag, "Failed to show an ad. Failed to load an ad in time to show.");
        this.sdk.E().c(this.adUnitId);
        MaxErrorImpl r0 = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
        gf r2 = new gf(this.adUnitId, this.adFormat, this.e.getPlacement());
        if (t.a() == false) goto L7;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r2 + ", error=" + r0 + "), listener=" + this.adListener);
    L7:
        bc.a(this.adListener, r2, r0, true);
        if (this.e == null) goto L12;
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r0, this.e);
        return;
    L12:
        return;
    }

    static /* synthetic */ void c(MaxFullscreenAdImpl r0) {
        super.destroy();
    }

    static /* synthetic */ de d(MaxFullscreenAdImpl r0) {
        return r0.e;
    }

    private void d() {
        if (this.h.compareAndSet(true, false) == false) goto L12;
        Object r0 = this.d;
        monitor-enter(r0);
        de r1 = this.e;     // Catch: Throwable -> L9
        this.e = null;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        this.sdk.S().destroyAd(r1);
        this.extraParameters.remove("expired_ad_ad_unit_id");
        return;
    L9:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ AtomicBoolean e(MaxFullscreenAdImpl r0) {
        return r0.h;
    }

    private void e() {
        Activity r0 = (Activity) this.l.get();
        if (r0 != null) goto L6;
        r0 = this.sdk.p0();
    L6:
        Activity r6 = r0;
        if (this.j == false) goto L9;
        showAd(this.e.getPlacement(), this.e.e(), (ViewGroup) this.m.get(), (Lifecycle) this.n.get(), r6);
        return;
    L9:
        showAd(this.e.getPlacement(), this.e.e(), r6);
    }

    static /* synthetic */ AtomicBoolean f(MaxFullscreenAdImpl r0) {
        return r0.i;
    }

    static /* synthetic */ void g(MaxFullscreenAdImpl r0) {
        r0.e();
    }

    static /* synthetic */ void h(MaxFullscreenAdImpl r0) {
        r0.d();
    }

    public static /* synthetic */ void i(MaxFullscreenAdImpl r0) {
        r0.b();
    }

    public static /* synthetic */ void j(MaxFullscreenAdImpl r0, String r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void k(MaxFullscreenAdImpl r0, String r1, String r2, Activity r3, ViewGroup r4, Lifecycle r5) {
        r0.a(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void l(MaxFullscreenAdImpl r0) {
        r0.c();
    }

    public static /* synthetic */ void m(MaxFullscreenAdImpl r0, String r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void n(MaxFullscreenAdImpl r0, String r1, String r2, Activity r3) {
        r0.a(r1, r2, r3);
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void destroy() {
        a(d.f, new g(this));
    }

    public boolean isReady() {
        Object r0 = this.d;
        monitor-enter(r0);
        de r1 = this.e;     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
    L11:
        boolean r2 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
        if (r2 == true) goto L15;
        this.sdk.E().c(this.adUnitId);
    L15:
        return r2;
    L7:
        if (r1.Z() == false) goto L11;
        if (this.f != d.c) goto L11;
        r2 = true;
    L16:
        th = move-exception;
        throw th;
    }

    public void loadAd() {
        loadAd(com.applovin.impl.mediation.d.b.b);
    }

    public void loadAd(com.applovin.impl.mediation.d.b r6) {
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, "Loading ad for '" + this.adUnitId + "'...");
    L6:
        if (this.f != d.f) goto L13;
        boolean r0 = zp.c(this.sdk);
        this.sdk.B().a(com.applovin.impl.sdk.o.b.l, "attemptingToLoadDestroyedAd", CollectionUtils.hashMap("details", "debug=" + r0));
        if (r0 == false) goto L13;
        throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
    L13:
        if (isReady() == true) goto L15;
        b r1 = this.a;
        if (r1 == null) goto L24;
        Activity r2 = r1.getActivity();
    L25:
        a(d.b, new a(this, r2, (Context) this.b.get(), r6));
        return;
    L24:
        r2 = null;
        goto L25
    L15:
        if (t.a() == false) goto L18;
        this.logger.a(this.tag, "An ad is already loaded for '" + this.adUnitId + "'");
    L18:
        if (t.a() == false) goto L20;
        this.logger.a(this.tag, "MaxAdListener.onAdLoaded(ad=" + this.e + "), listener=" + this.adListener);
    L20:
        bc.f(this.adListener, this.e, true);
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0138a
    public void onAdExpired(h8 r12) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Ad expired " + getAdUnitId());
    L5:
        this.h.set(true);
        b r13 = this.a;
        if (r13 == null) goto L8;
        Activity r14 = r13.getActivity();
    L9:
        if (r14 != null) goto L14;
        r14 = this.sdk.e().b();
        if (r14 != null) goto L14;
        d();
        this.listenerWrapper.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
        return;
    L14:
        this.extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
        this.sdk.S().loadAd(this.adUnitId, null, this.adFormat, com.applovin.impl.mediation.d.b.g, this.localExtraParameters, this.extraParameters, r14, this.listenerWrapper);
        return;
    L8:
        r14 = null;
        goto L9
    }

    @Override // com.applovin.impl.v.b
    public void onCreativeIdGenerated(String r2, String r3) {
        de r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.Q().equalsIgnoreCase(r2) == false) goto L9;
        this.e.h(r3);
        bc.b(this.adReviewListener, r3, this.e);
        return;
    }

    public void showAd(final String r3, final String r4, final Activity r5) {
        List r0 = this.sdk.n0().b();
        if (this.sdk.n0().d() == false) goto L9;
        if (r0 == null) goto L9;
        if (r0.contains(this.e.c()) == true) goto L9;
        final String r6 = "Attempting to show ad from <" + this.e.c() + "> which is not in the list of selected ad networks " + r0;
        t.h(this.tag, r6);
        a(d.a, new k(this, r6));
        return;
    L9:
        if (r5 != null) goto L13;
        r5 = this.sdk.p0();
    L13:
        if (a(r5, r3) == true) goto L15;
        return;
    L15:
        a(d.d, new l(this, r3, r4, r5));
    }

    public void showAd(final String r9, final String r10, final ViewGroup r11, final Lifecycle r12, Activity r13) {
        if (r11 == null) goto L27;
        if (r12 == null) goto L27;
        if (r11.isShown() == false) goto L9;
    L12:
        List r0 = this.sdk.n0().b();
        if (this.sdk.n0().d() == false) goto L19;
        if (r0 == null) goto L19;
        if (r0.contains(this.e.c()) == true) goto L19;
        final String r14 = "Attempting to show ad from <" + this.e.c() + "> which is not in the list of selected ad networks " + r0;
        t.h(this.tag, r14);
        a(d.a, new h(this, r14));
        return;
    L19:
        if (r13 != null) goto L22;
        r13 = this.sdk.p0();
    L22:
        final Activity r4 = r13;
        if (a(r4, r9) == true) goto L25;
        return;
    L25:
        a(d.d, new i(this, r9, r10, r4, r11, r12));
        return;
    L9:
        if (((Boolean) this.sdk.a(qe.B7)).booleanValue() == false) goto L12;
        t.h(this.tag, "Attempting to show ad when containerView and/or its ancestors are not visible");
        MaxErrorImpl r15 = new MaxErrorImpl(-1, "Attempting to show ad when containerView and/or its ancestors are not visible");
        bc.a(this.adListener, this.e, r15, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r15, this.e);
        return;
    L27:
        t.h(this.tag, "Attempting to show ad with null containerView or lifecycle.");
        MaxErrorImpl r16 = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
        if (t.a() == false) goto L30;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.e + ", error=" + r16 + "), listener=" + this.adListener);
    L30:
        bc.a(this.adListener, this.e, r16, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r16, this.e);
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.tag);
        r0.append("{adUnitId='");
        r0.append(this.adUnitId);
        r0.append('\'');
        r0.append(", adListener=");
        Object r1 = this.adListener;
        if (r1 != this.a) goto L5;
        r1 = "this";
    L5:
        r0.append(r1);
        r0.append(", revenueListener=");
        r0.append(this.revenueListener);
        r0.append(", requestListener");
        r0.append(this.requestListener);
        r0.append(", adReviewListener");
        r0.append(this.adReviewListener);
        r0.append(", isReady=");
        r0.append(isReady());
        r0.append('}');
        return r0.toString();
    }
}
