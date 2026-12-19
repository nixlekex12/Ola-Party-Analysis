package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.ar;
import com.applovin.impl.bc;
import com.applovin.impl.br;
import com.applovin.impl.ce;
import com.applovin.impl.cr;
import com.applovin.impl.e0;
import com.applovin.impl.kn;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.qe;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.v;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdViewImpl extends com.applovin.impl.mediation.ads.a implements com.applovin.impl.sdk.d.a, cr.a, v.b {
    private final Context a;
    private final MaxAdView b;
    private final String c;
    private final View d;
    private long e;
    private ce f;
    private String g;
    private String h;
    private final b i;
    private final d j;
    private final com.applovin.impl.sdk.d k;
    private final br l;
    private final cr m;
    private final Object n;
    private ce o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    static /* synthetic */ class a {
    }

    private class b extends c {
        final /* synthetic */ MaxAdViewImpl c;

        private b(MaxAdViewImpl r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ b(MaxAdViewImpl r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String r5, MaxError r6) {
            t r0 = this.c.logger;
            if (t.a() == false) goto L5;
            MaxAdViewImpl r1 = this.c;
            r1.logger.a(r1.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + r5 + ", error=" + r6 + "), listener=" + this.c.adListener);
        L5:
            bc.a(this.c.adListener, r5, r6, true);
            MaxAdViewImpl.a(this.c, r6);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd r8) {
            if (MaxAdViewImpl.e(this.c) == false) goto L9;
            t r0 = this.c.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.c;
            r1.logger.a(r1.tag, "Precache ad with ad unit ID '" + this.c.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
        L7:
            this.c.sdk.S().destroyAd(r8);
            return;
        L9:
            ce r2 = (ce) r8;
            r2.g(MaxAdViewImpl.f(this.c));
            r2.f(MaxAdViewImpl.g(this.c));
            if (r2.x() != null) goto L12;
            this.c.sdk.S().destroyAd(r2);
            onAdLoadFailed(r2.getAdUnitId(), new MaxErrorImpl(MaxErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, "Ad view not fully loaded"));
            return;
        L12:
            if (r2.p0() == false) goto L24;
            long r3 = r2.k0();
            this.c.sdk.L();
            if (t.a() == false) goto L16;
            this.c.sdk.L().a(this.c.tag, "Scheduling banner ad refresh " + r3 + " milliseconds from now for '" + this.c.adUnitId + "'...");
        L16:
            MaxAdViewImpl.d(this.c).a(r3);
            if (MaxAdViewImpl.d(this.c).g() == false) goto L19;
        L20:
            t r4 = this.c.logger;
            if (t.a() == false) goto L23;
            MaxAdViewImpl r5 = this.c;
            r5.logger.a(r5.tag, "Pausing ad refresh for publisher");
        L23:
            MaxAdViewImpl.d(this.c).j();
            goto L24
        L19:
            if (MaxAdViewImpl.h(this.c) == true) goto L20;
        L24:
            t r6 = this.c.logger;
            if (t.a() == false) goto L27;
            MaxAdViewImpl r7 = this.c;
            r7.logger.a(r7.tag, "MaxAdListener.onAdLoaded(ad=" + r8 + "), listener=" + this.c.adListener);
        L27:
            bc.f(this.c.adListener, r8, true);
            MaxAdViewImpl.a(this.c, r2);
        }
    }

    private abstract class c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.InterfaceC0128a {
        private boolean a;
        final /* synthetic */ MaxAdViewImpl b;

        private c(MaxAdViewImpl r1) {
            this.b = r1;
        }

        /* synthetic */ c(MaxAdViewImpl r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd r5) {
            if (r5.equals(MaxAdViewImpl.b(this.b)) == false) goto L9;
            t r0 = this.b.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdListener.onAdClicked(ad=" + r5 + "), listener=" + this.b.adListener);
        L7:
            bc.a(this.b.adListener, r5, true);
            return;
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd r5) {
            if (r5.equals(MaxAdViewImpl.b(this.b)) == true) goto L5;
            return;
        L5:
            if (MaxAdViewImpl.b(this.b).q0() == true) goto L9;
            if (MaxAdViewImpl.c(this.b) == true) goto L9;
        L11:
            t r0 = this.b.logger;
            if (t.a() == false) goto L14;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdViewAdListener.onAdCollapsed(ad=" + r5 + "), listener=" + this.b.adListener);
        L14:
            bc.b(this.b.adListener, r5, true);
            return;
        L9:
            if (this.a == false) goto L11;
            this.a = false;
            this.b.startAutoRefresh();
            goto L11
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd r5, MaxError r6) {
            if (r5.equals(MaxAdViewImpl.b(this.b)) == false) goto L9;
            t r0 = this.b.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r5 + ", error=" + r6 + "), listener=" + this.b.adListener);
        L7:
            bc.a(this.b.adListener, r5, r6, true);
            return;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd r5) {
            if (r5.equals(MaxAdViewImpl.b(this.b)) == false) goto L9;
            t r0 = this.b.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdListener.onAdDisplayed(ad=" + r5 + "), listener=" + this.b.adListener);
        L7:
            bc.c(this.b.adListener, r5, true);
            return;
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd r6) {
            if (r6.equals(MaxAdViewImpl.b(this.b)) == true) goto L5;
            return;
        L5:
            if (MaxAdViewImpl.b(this.b).q0() == true) goto L9;
            if (MaxAdViewImpl.c(this.b) == true) goto L9;
        L11:
            t r0 = this.b.logger;
            if (t.a() == false) goto L14;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdViewAdListener.onAdExpanded(ad=" + r6 + "), listener=" + this.b.adListener);
        L14:
            bc.d(this.b.adListener, r6, true);
            return;
        L9:
            if (MaxAdViewImpl.d(this.b).g() == true) goto L11;
            this.a = true;
            this.b.stopAutoRefresh();
            goto L11
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd r5) {
            if (r5.equals(MaxAdViewImpl.b(this.b)) == false) goto L9;
            t r0 = this.b.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdListener.onAdHidden(ad=" + r5 + "), listener=" + this.b.adListener);
        L7:
            bc.e(this.b.adListener, r5, true);
            return;
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String r5) {
            t r0 = this.b.logger;
            if (t.a() == false) goto L5;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + r5 + "), listener=" + this.b.requestListener);
        L5:
            bc.a(this.b.requestListener, r5, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd r5) {
            t r0 = this.b.logger;
            if (t.a() == false) goto L5;
            MaxAdViewImpl r1 = this.b;
            r1.logger.a(r1.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + r5 + "), listener=" + this.b.revenueListener);
        L5:
            bc.a(this.b.revenueListener, r5, true);
        }
    }

    private class d extends c {
        final /* synthetic */ MaxAdViewImpl c;

        private d(MaxAdViewImpl r2) {
            this.c = r2;
            super(r2, null);
        }

        /* synthetic */ d(MaxAdViewImpl r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String r4, MaxError r5) {
            t r6 = this.c.logger;
            if (t.a() == false) goto L5;
            MaxAdViewImpl r7 = this.c;
            r7.logger.a(r7.tag, "Failed to precache ad for refresh with error code: " + r5.getCode());
        L5:
            MaxAdViewImpl.a(this.c, r5);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd r5) {
            if (MaxAdViewImpl.a(this.c) == false) goto L9;
            t r0 = this.c.logger;
            if (t.a() == false) goto L7;
            MaxAdViewImpl r1 = this.c;
            r1.logger.a(r1.tag, "Ad with ad unit ID '" + this.c.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
        L7:
            this.c.sdk.S().destroyAd(r5);
            return;
        L9:
            t r2 = this.c.logger;
            if (t.a() == false) goto L12;
            MaxAdViewImpl r3 = this.c;
            r3.logger.a(r3.tag, "Successfully pre-cached ad for refresh");
        L12:
            MaxAdViewImpl.a(this.c, r5);
        }
    }

    public MaxAdViewImpl(String r2, MaxAdFormat r3, MaxAdView r4, View r5, com.applovin.impl.sdk.k r6, Context r7) {
        super(r2, r3, "MaxAdView", r6);
        this.c = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.e = Long.MAX_VALUE;
        this.n = new Object();
        a r8 = null;
        this.o = null;
        this.t = false;
        if (r7 == null) goto L9;
        this.a = r7.getApplicationContext();
        this.b = r4;
        this.d = r5;
        this.i = new b(this, r8);
        this.j = new d(this, r8);
        this.k = new com.applovin.impl.sdk.d(r6, this);
        this.l = new br(r4, r6);
        this.m = new cr(r4, r6, this);
        r6.h().a(this);
        if (t.a() == false) goto L10;
        this.logger.a(this.tag, "Created new MaxAdView (" + this + ")");
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException("No context specified");
    }

    private void a(long r5) {
        if (zp.a(r5, ((Long) this.sdk.a(qe.e7)).longValue()) == false) goto L14;
        if (this.y == true) goto L14;
        if (t.a() == false) goto L10;
        this.logger.a(this.tag, "Undesired flags matched - current: " + Long.toBinaryString(r5) + ", undesired: " + Long.toBinaryString(r5));
    L10:
        if (t.a() == false) goto L12;
        this.logger.a(this.tag, "Waiting for refresh timer to manually fire request");
    L12:
        this.p = true;
        return;
    L14:
        if (t.a() == false) goto L16;
        this.logger.a(this.tag, "No undesired viewability flags matched or forcing pre-cache - scheduling viewability");
    L16:
        this.p = false;
        d();
    }

    private void a(View r7, ce r8) {
        int r0 = r8.o0();
        int r9 = r8.m0();
        int r1 = -1;
        if (r0 != (-1)) goto L5;
        int r2 = -1;
    L6:
        if (r9 == (-1)) goto L9;
        r1 = AppLovinSdkUtils.dpToPx(r7.getContext(), r9);
    L9:
        ViewGroup.LayoutParams r10 = r7.getLayoutParams();
        if (r10 != null) goto L12;
        r10 = new RelativeLayout.LayoutParams(r2, r1);
    L14:
        if ((r10 instanceof RelativeLayout.LayoutParams) == true) goto L16;
    L21:
        r7.setLayoutParams(r10);
        return;
    L16:
        if (t.a() == false) goto L18;
        this.logger.a(this.tag, "Pinning ad view to MAX ad view with width: " + r2 + " and height: " + r1 + ".");
    L18:
        int[] r3 = ar.a(this.b.getGravity(), 10, 14);
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r10;
        int r5 = r3.length;
        int r6 = 0;
    L19:
        if (r6 >= r5) goto L21;
        r4.addRule(r3[r6]);
        r6 = r6 + 1;
        goto L19
    L12:
        r10.width = r2;
        r10.height = r1;
        goto L14
    L5:
        r2 = AppLovinSdkUtils.dpToPx(r7.getContext(), r0);
        goto L6
    }

    private /* synthetic */ void a(ce r4) {
        long r0 = this.l.a(r4);
        if (r4.j0() == true) goto L5;
        a(r4, r0);
    L5:
        a(r0);
    }

    private void a(ce r4, long r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Scheduling viewability impression for ad...");
    L5:
        this.sdk.S().processViewabilityAdImpressionPostback(r4, r5, this.i);
    }

    static /* synthetic */ void a(MaxAdViewImpl r0, ce r1) {
        r0.d(r1);
    }

    static /* synthetic */ void a(MaxAdViewImpl r0, MaxAd r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(MaxAdViewImpl r0, MaxError r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(com.applovin.impl.mediation.ads.a.InterfaceC0128a r11, com.applovin.impl.mediation.d.b r12) {
        ce r0 = this.o;
        if (r0 == null) goto L5;
        long r3 = this.l.a(r0);
        this.extraParameters.put("visible_ad_ad_unit_id", this.o.getAdUnitId());
        this.extraParameters.put("viewability_flags", Long.valueOf(r3));
    L6:
        int r1 = AppLovinSdkUtils.pxToDp(this.b.getContext(), this.b.getWidth());
        int r2 = AppLovinSdkUtils.pxToDp(this.b.getContext(), this.b.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(r1));
        this.extraParameters.put("viewport_height", Integer.valueOf(r2));
        Map<String, Object> r4 = this.extraParameters;
        if (this.k.g() == false) goto L9;
    L12:
        boolean r5 = true;
    L13:
        r4.put("auto_refresh_stopped", Boolean.valueOf(r5));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.v));
        if (t.a() == false) goto L16;
        this.logger.a(this.tag, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + r11 + "...");
    L16:
        this.sdk.S().loadAd(this.adUnitId, this.c, this.adFormat, r12, this.localExtraParameters, this.extraParameters, this.a, r11);
        return;
    L9:
        if (this.q == true) goto L12;
        r5 = false;
        goto L13
    L5:
        this.extraParameters.remove("visible_ad_ad_unit_id");
        this.extraParameters.remove("viewability_flags");
        goto L6
    }

    private void a(final com.applovin.impl.mediation.d.b r4, final com.applovin.impl.mediation.ads.a.InterfaceC0128a r5) {
        if (a() == false) goto L10;
        boolean r6 = zp.c(this.sdk);
        this.sdk.B().a(com.applovin.impl.sdk.o.b.l, "attemptingToLoadDestroyedAdView", CollectionUtils.hashMap("details", "debug=" + r6));
        if (r6 == true) goto L9;
        t.h(this.tag, "Failed to load new ad - this instance is already destroyed");
        return;
    L9:
        throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
    L10:
        AppLovinSdkUtils.runOnUiThread(true, new e(this, r5, r4));
    }

    private void a(MaxAd r5) {
        this.s = false;
        if (this.r == false) goto L9;
        this.r = false;
        if (t.a() == false) goto L7;
        this.logger.a(this.tag, "Rendering precache request ad: " + r5.getAdUnitId() + "...");
    L7:
        this.i.onAdLoaded(r5);
        return;
    L9:
        if (t.a() == false) goto L11;
        this.logger.a(this.tag, "Saving pre-cache ad...");
    L11:
        ce r6 = (ce) r5;
        this.f = r6;
        r6.g(this.g);
        this.f.f(this.h);
    }

    private void a(MaxError r6) {
        if (a() == false) goto L9;
        if (t.a() == false) goto L39;
        this.logger.a(this.tag, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
        return;
    L39:
        return;
    L9:
        if (this.sdk.c(qe.U6).contains(String.valueOf(r6.getCode())) == false) goto L15;
        this.sdk.L();
        if (t.a() == false) goto L40;
        this.sdk.L().a(this.tag, "Ignoring banner ad refresh for error code " + r6.getCode());
        return;
    L40:
        return;
    L15:
        if (this.q == true) goto L27;
        if (this.k.g() == true) goto L27;
        this.p = true;
        this.s = false;
        long r0 = ((Long) this.sdk.a(qe.T6)).longValue();
        if (r0 < 0) goto L41;
        this.sdk.L();
        if (t.a() == false) goto L24;
        this.sdk.L().a(this.tag, "Scheduling failed banner ad refresh " + r0 + " milliseconds from now for '" + this.adUnitId + "'...");
    L24:
        this.k.a(r0);
        return;
    L41:
        return;
    L27:
        if (this.s == false) goto L33;
        if (t.a() == false) goto L31;
        this.logger.a(this.tag, "Refresh pre-cache failed when auto-refresh is stopped");
    L31:
        this.s = false;
    L33:
        if (this.r == true) goto L35;
        return;
    L35:
        if (t.a() == false) goto L37;
        this.logger.a(this.tag, "Refresh pre-cache failed - MaxAdListener.onAdLoadFailed(adUnitId=" + this.adUnitId + ", error=" + r6 + "), listener=" + this.adListener);
    L37:
        bc.a(this.adListener, this.adUnitId, r6, true);
    }

    private void a(String r5, String r6) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(r5) == false) goto L9;
        if (t.a() == false) goto L7;
        this.logger.a(this.tag, "Updated allow immediate auto-refresh pause and ad load to: " + r6);
    L7:
        this.u = Boolean.parseBoolean(r6);
        return;
    L9:
        if ("disable_auto_retries".equalsIgnoreCase(r5) == false) goto L15;
        if (t.a() == false) goto L13;
        this.logger.a(this.tag, "Updated disable auto-retries to: " + r6);
    L13:
        this.v = Boolean.parseBoolean(r6);
        return;
    L15:
        if ("disable_precache".equalsIgnoreCase(r5) == false) goto L21;
        if (t.a() == false) goto L19;
        this.logger.a(this.tag, "Updated precached disabled to: " + r6);
    L19:
        this.w = Boolean.parseBoolean(r6);
        return;
    L21:
        if ("should_stop_auto_refresh_on_ad_expand".equals(r5) == false) goto L27;
        if (t.a() == false) goto L25;
        this.logger.a(this.tag, "Updated should stop auto-refresh on ad expand to: " + r6);
    L25:
        this.x = Boolean.parseBoolean(r6);
        return;
    L27:
        if ("force_precache".equals(r5) == false) goto L33;
        if (t.a() == false) goto L31;
        this.logger.a(this.tag, "Updated force precache to: " + r6);
    L31:
        this.y = Boolean.parseBoolean(r6);
        return;
    L33:
        if ("adaptive_banner".equalsIgnoreCase(r5) == true) goto L35;
        return;
    L35:
        if (t.a() == false) goto L37;
        this.logger.a(this.tag, "Updated is adaptive banner to: " + r6);
    L37:
        this.z = Boolean.parseBoolean(r6);
        setLocalExtraParameter(r5, r6);
    }

    private boolean a() {
        Object r0 = this.n;
        monitor-enter(r0);
        boolean r1 = this.t;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean a(MaxAdViewImpl r0) {
        return r0.t;
    }

    static /* synthetic */ ce b(MaxAdViewImpl r0) {
        return r0.o;
    }

    private /* synthetic */ void b(final ce r9) {
        View r0 = r9.x();
        if (r0 != null) goto L5;
        String r1 = "MaxAdView does not have a loaded ad view";
    L6:
        MaxAdView r2 = this.b;
        if (r2 != null) goto L10;
        r1 = "MaxAdView does not have a parent view";
    L10:
        if (r1 != null) goto L12;
        e();
        a(r9);
        if (r9.j0() == false) goto L22;
        this.m.a(r9);
    L22:
        r2.setDescendantFocusability(393216);
        if (r9.l0() == Long.MAX_VALUE) goto L26;
        View r3 = this.d;
        long r4 = r9.l0();
    L25:
        r3.setBackgroundColor((int) r4);
    L30:
        r2.addView(r0);
        a(r0, r9);
        this.sdk.v().d(r9);
        c(r9);
        Object r5 = this.n;
        monitor-enter(r5);
        this.o = r9;     // Catch: Throwable -> L42
        monitor-exit(r5);     // Catch: Throwable -> L42
        if (t.a() == false) goto L37;
        this.logger.a(this.tag, "Scheduling impression for ad manually...");
    L37:
        this.sdk.S().processRawAdImpression(r9, this.i);
        if (StringUtils.isValidString(this.o.getAdReviewCreativeId()) == false) goto L40;
        bc.a(this.adReviewListener, this.o.getAdReviewCreativeId(), this.o, true);
    L40:
        AppLovinSdkUtils.runOnUiThreadDelayed(new com.applovin.impl.mediation.ads.c(this, r9), r9.n0());
        return;
    L42:
        th = move-exception;
        throw th;
    L26:
        r4 = this.e;
        if (r4 == Long.MAX_VALUE) goto L29;
        r3 = this.d;
        goto L25
    L29:
        this.d.setBackgroundColor(0);
        goto L30
    L12:
        if (t.a() == false) goto L14;
        this.logger.b(this.tag, r1);
    L14:
        MaxErrorImpl r6 = new MaxErrorImpl(-1, r1);
        if (t.a() == false) goto L17;
        this.logger.a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + r9 + ", error=" + r6 + "), listener=" + this.adListener);
    L17:
        bc.a(this.adListener, r9, r6, true);
        this.sdk.S().processAdDisplayErrorPostbackForUserError(r6, r9);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private boolean b() {
        if (this.w == false) goto L7;
        return false;
    L7:
        return ((Boolean) this.sdk.a(qe.f7)).booleanValue();
    }

    private /* synthetic */ void c() {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Loading ad for pre-cache request...");
    L5:
        a(com.applovin.impl.mediation.d.b.c, this.j);
    }

    private void c(ce r6) {
        int r0 = this.b.getHeight();
        int r1 = this.b.getWidth();
        if (r0 > 0) goto L6;
        if (r1 > 0) goto L6;
        return;
    L6:
        int r2 = AppLovinSdkUtils.pxToDp(this.a, r0);
        int r3 = AppLovinSdkUtils.pxToDp(this.a, r1);
        MaxAdFormat r7 = r6.getFormat();
        if (this.z == false) goto L9;
        AppLovinSdkUtils.Size r4 = r7.getAdaptiveSize(r3, this.b.getContext());
    L10:
        int r5 = r4.getHeight();
        int r8 = Math.min(r7.getSize().getWidth(), x3.b(this.a).x);
        if (r2 < r5) goto L13;
        if (r3 < r8) goto L13;
        return;
    L13:
        StringBuilder r9 = new StringBuilder();
        r9.append("\n**************************************************\n`MaxAdView` size ");
        r9.append(r3);
        r9.append("x");
        r9.append(r2);
        r9.append(" dp smaller than required ");
        if (this.z == false) goto L16;
        String r10 = "adaptive ";
    L17:
        r9.append(r10);
        r9.append("size: ");
        r9.append(r8);
        r9.append("x");
        r9.append(r5);
        r9.append(" dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
        String r11 = r9.toString();
        if (t.a() == false) goto L22;
        this.logger.b("AppLovinSdk", r11);
        return;
    L22:
        return;
    L16:
        r10 = "";
        goto L17
    L9:
        r4 = r7.getSize();
        goto L10
    }

    static /* synthetic */ boolean c(MaxAdViewImpl r0) {
        return r0.x;
    }

    static /* synthetic */ com.applovin.impl.sdk.d d(MaxAdViewImpl r0) {
        return r0.k;
    }

    private void d() {
        if (b() == true) goto L6;
        return;
    L6:
        if (t.a() == false) goto L8;
        this.logger.a(this.tag, "Scheduling refresh precache request now");
    L8:
        this.s = true;
        kn r0 = new kn(this.sdk, "loadMaxAdForPrecacheRequest", new f(this));
        this.sdk.l0().a(r0, sm.b.c);
    }

    private void d(final ce r2) {
        AppLovinSdkUtils.runOnUiThread(new com.applovin.impl.mediation.ads.d(this, r2));
    }

    private void e() {
        Boolean r0 = (Boolean) this.sdk.a(qe.P7);
        if (r0.booleanValue() == false) goto L7;
        MaxAdView r1 = this.b;
        if (r1 == null) goto L7;
        e0.a(r1, this.d);
    L7:
        this.m.b();
        Object r2 = this.n;
        monitor-enter(r2);
        ce r3 = this.o;     // Catch: Throwable -> L19
        monitor-exit(r2);     // Catch: Throwable -> L19
        if (r3 == null) goto L14;
        this.sdk.S().destroyAd(r3);
    L14:
        if (r0.booleanValue() == true) goto L24;
        MaxAdView r4 = this.b;
        if (r4 == null) goto L25;
        e0.a(r4, this.d);
        return;
    L25:
        return;
    L24:
        return;
    L19:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean e(MaxAdViewImpl r0) {
        return r0.a();
    }

    static /* synthetic */ String f(MaxAdViewImpl r0) {
        return r0.g;
    }

    private void f() {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Rendering for cached ad: " + this.f + "...");
    L5:
        this.i.onAdLoaded(this.f);
        this.f = null;
    }

    static /* synthetic */ String g(MaxAdViewImpl r0) {
        return r0.h;
    }

    static /* synthetic */ boolean h(MaxAdViewImpl r0) {
        return r0.q;
    }

    public static /* synthetic */ void i(MaxAdViewImpl r0) {
        r0.c();
    }

    public static /* synthetic */ void j(MaxAdViewImpl r0, ce r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void k(MaxAdViewImpl r0, com.applovin.impl.mediation.ads.a.InterfaceC0128a r1, com.applovin.impl.mediation.d.b r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void l(MaxAdViewImpl r0, ce r1) {
        r0.a(r1);
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void destroy() {
        e();
        if (this.f == null) goto L5;
        this.sdk.S().destroyAd(this.f);
    L5:
        Object r0 = this.n;
        monitor-enter(r0);
        this.t = true;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        this.k.a();
        this.sdk.h().b(this);
        this.sdk.M().c(this.adUnitId, this.c);
        super.destroy();
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.g;
    }

    public void loadAd() {
        loadAd(com.applovin.impl.mediation.d.b.b);
    }

    public void loadAd(com.applovin.impl.mediation.d.b r5) {
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, "" + this + " Loading ad for " + this.adUnitId + "...");
    L6:
        if (this.u == false) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == false) goto L20;
        if (this.k.g() == true) goto L20;
        if (this.k.h() == false) goto L20;
        t.h(this.tag, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.k.b()) + " seconds.");
        return;
    L20:
        if (r0 == false) goto L37;
        if (this.f == null) goto L28;
        if (t.a() == false) goto L26;
        this.logger.a(this.tag, "Rendering cached ad");
    L26:
        f();
        return;
    L28:
        if (this.s == false) goto L34;
        if (t.a() == false) goto L32;
        this.logger.a(this.tag, "Waiting for precache ad to load to render");
    L32:
        this.r = true;
        return;
    L34:
        if (t.a() == true) goto L38;
    L39:
        a(r5, this.i);
        return;
    L38:
        this.logger.a(this.tag, "Loading ad...");
        goto L39
    L37:
        if (t.a() == false) goto L39;
    L8:
        if (((Boolean) this.sdk.a(qe.a7)).booleanValue() == true) goto L11;
        r0 = false;
        goto L12
    }

    @Override // com.applovin.impl.sdk.d.a
    public void onAdRefresh() {
        this.r = false;
        if (this.f == null) goto L6;
        f();
        return;
    L6:
        if (b() == false) goto L17;
        if (this.p == false) goto L13;
        if (t.a() == false) goto L20;
        t r0 = this.logger;
        String r1 = this.tag;
        String r2 = "Refreshing ad from network due to viewability requirements not met for refresh request...";
    L19:
        r0.a(r1, r2);
    L20:
        loadAd(com.applovin.impl.mediation.d.b.d);
        return;
    L13:
        if (t.a() == false) goto L15;
        this.logger.b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
    L15:
        this.r = true;
        return;
    L17:
        if (t.a() == false) goto L20;
        r0 = this.logger;
        r1 = this.tag;
        r2 = "Refreshing ad from network...";
        goto L19
    }

    @Override // com.applovin.impl.v.b
    public void onCreativeIdGenerated(String r2, String r3) {
        ce r0 = this.o;
        if (r0 != null) goto L5;
    L7:
        ce r1 = this.f;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.Q().equalsIgnoreCase(r2) == false) goto L15;
        this.f.h(r3);
        return;
    L15:
        return;
    L5:
        if (r0.Q().equalsIgnoreCase(r2) == false) goto L7;
        this.o.h(r3);
        bc.b(this.adReviewListener, r3, this.o);
    }

    @Override // com.applovin.impl.cr.a
    public void onLogVisibilityImpression() {
        long r0 = this.l.a(this.o);
        a(this.o, r0);
    }

    public void onWindowVisibilityChanged(int r3) {
        if (((Boolean) this.sdk.a(qe.Y6)).booleanValue() == true) goto L5;
        return;
    L5:
        if (this.k.h() == true) goto L8;
        return;
    L8:
        if (ar.b(r3) == false) goto L14;
        if (t.a() == false) goto L12;
        this.logger.a(this.tag, "Ad view visible");
    L12:
        this.k.d();
        return;
    L14:
        if (t.a() == false) goto L16;
        this.logger.a(this.tag, "Ad view hidden");
    L16:
        this.k.c();
    }

    public void setCustomData(String r5) {
        if (this.o != null) goto L5;
    L7:
        zp.b(r5, this.tag);
        this.h = r5;
        return;
    L5:
        if (t.a() == false) goto L7;
        this.logger.k(this.tag, "Setting custom data (" + r5 + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
        goto L7
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void setExtraParameter(String r1, String r2) {
        super.setExtraParameter(r1, r2);
        a(r1, r2);
    }

    public void setPlacement(String r5) {
        if (this.o != null) goto L5;
    L7:
        this.g = r5;
        return;
    L5:
        if (t.a() == false) goto L7;
        this.logger.k(this.tag, "Setting placement (" + r5 + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
        goto L7
    }

    public void setPublisherBackgroundColor(int r3) {
        this.e = r3;
    }

    public void startAutoRefresh() {
        this.q = false;
        if (this.k.g() == false) goto L8;
        this.k.m();
        if (t.a() == false) goto L12;
        t r0 = this.logger;
        String r1 = this.tag;
        String r2 = "Resumed auto-refresh with remaining time: " + this.k.b() + "ms";
    L10:
        r0.a(r1, r2);
        return;
    L12:
        return;
    L8:
        if (t.a() == false) goto L13;
        r0 = this.logger;
        r1 = this.tag;
        r2 = "Ignoring call to startAutoRefresh() - ad refresh is not paused";
        goto L10
    }

    public void stopAutoRefresh() {
        if (this.o == null) goto L9;
        if (t.a() == false) goto L7;
        this.logger.a(this.tag, "Pausing auto-refresh with remaining time: " + this.k.b() + "ms");
    L7:
        this.k.j();
        return;
    L9:
        if (this.u == false) goto L11;
    L14:
        this.q = true;
        return;
    L11:
        if (((Boolean) this.sdk.a(qe.a7)).booleanValue() == true) goto L14;
        t.j(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("MaxAdView{adUnitId='");
        r0.append(this.adUnitId);
        r0.append('\'');
        r0.append(", adListener=");
        Object r1 = this.adListener;
        if (r1 != this.b) goto L5;
        r1 = "this";
    L5:
        r0.append(r1);
        r0.append(", isDestroyed=");
        r0.append(a());
        r0.append('}');
        return r0.toString();
    }
}
