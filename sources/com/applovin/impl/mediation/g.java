package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.be;
import com.applovin.impl.de;
import com.applovin.impl.ke;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sm;
import com.applovin.impl.wj;
import com.applovin.impl.xl;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private final Handler a;
    private final com.applovin.impl.sdk.k b;
    private final com.applovin.impl.sdk.t c;
    private final String d;
    private final ke e;
    private final String f;
    private MaxAdapter g;
    private String h;
    private be i;
    private View j;
    private MaxNativeAd k;
    private MaxNativeAdView l;
    private ViewGroup m;
    private final c n;
    private MaxAdapterResponseParameters o;
    private final AtomicBoolean p;
    private final AtomicBoolean q;
    private final AtomicBoolean r;
    private final boolean s;

    class a implements MaxSignalCollectionListener {
        final /* synthetic */ e a;
        final /* synthetic */ g b;

        a(g r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollected(String r3) {
            g.a(this.b, r3, this.a);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollectionFailed(String r3) {
            g.a(this.b, new MaxErrorImpl(r3), this.a);
        }
    }

    public interface b {
        void a(MaxError r1);

        void onSignalCollected(String r1);
    }

    private class c implements MaxInterstitialAdapterListener, MaxAppOpenAdapterListener, MaxRewardedAdapterListener, MaxRewardedInterstitialAdapterListener, MaxAdViewAdapterListener, MaxNativeAdAdapterListener {
        private MediationServiceImpl.b a;
        final /* synthetic */ g b;

        private c(g r1) {
            this.b = r1;
        }

        /* synthetic */ c(g r1, a r2) {
            this(r1);
        }

        static /* synthetic */ MediationServiceImpl.b a(c r0) {
            return r0.a;
        }

        private /* synthetic */ void a() {
            this.a.onAdCollapsed(g.b(this.b));
        }

        private /* synthetic */ void a(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        private /* synthetic */ void a(de r2, MaxReward r3, Bundle r4) {
            this.a.a(r2, r3, r4);
        }

        private void a(MediationServiceImpl.b r2) {
            if (r2 == null) goto L6;
            this.a = r2;
            return;
        L6:
            throw new IllegalArgumentException("No listener specified");
        }

        static /* synthetic */ void a(c r0, MediationServiceImpl.b r1) {
            r0.a(r1);
        }

        static /* synthetic */ void a(c r0, String r1, MaxError r2) {
            r0.a(r1, r2);
        }

        static /* synthetic */ void a(c r0, String r1, MaxError r2, Bundle r3) {
            r0.a(r1, r2, r3);
        }

        private /* synthetic */ void a(MaxError r4) {
            if (g.a(this.b).compareAndSet(false, true) == false) goto L6;
            this.a.onAdLoadFailed(g.h(this.b), r4);
            return;
        }

        private /* synthetic */ void a(MaxError r3, Bundle r4) {
            this.a.a(g.b(this.b), r3, r4);
        }

        private /* synthetic */ void a(Runnable r3, MaxAdListener r4, String r5) {
            r3.run();     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            if (r4 == null) goto L7;
            String r6 = r4.getClass().getName();
        L8:
            com.applovin.impl.sdk.t.c("MediationAdapterWrapper", "Failed to forward call (" + r5 + ") to " + r6, th);
            g.j(this.b).B().a("MediationAdapterWrapper", r5, th, CollectionUtils.hashMap("adapter_class", g.g(this.b).b()));
            return;
        L7:
            r6 = null;
            goto L8
        }

        private void a(String r4, final Bundle r5) {
            if (g.b(this.b).v().get() == false) goto L10;
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            g.d(this.b).b("MediationAdapterWrapper", g.c(this.b) + ": blocking ad displayed callback for " + g.b(this.b) + " since onAdHidden() has been called");
        L7:
            g.j(this.b).o().a(g.b(this.b), r4);
            return;
        L10:
            if (g.b(this.b).t().compareAndSet(false, true) == false) goto L13;
            a(r4, this.a, new q0(this, r5));
            return;
        }

        private void a(final String r3, final MaxAdListener r4, final Runnable r5) {
            g.f(this.b).post(new y0(this, r5, r4, r3));
        }

        private void a(String r3, final MaxError r4) {
            if (g.b(this.b).v().get() == false) goto L9;
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            g.d(this.b).b("MediationAdapterWrapper", g.c(this.b) + ": blocking ad load failed callback for " + g.b(this.b) + " since onAdHidden() has been called");
        L7:
            g.j(this.b).o().a(g.b(this.b), r3);
            return;
        L9:
            a(r3, this.a, new o0(this, r4));
        }

        private void a(String r3, final MaxError r4, final Bundle r5) {
            if (g.b(this.b).v().get() == false) goto L9;
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            g.d(this.b).b("MediationAdapterWrapper", g.c(this.b) + ": blocking ad display failed callback for " + g.b(this.b) + " since onAdHidden() has been called");
        L7:
            g.j(this.b).o().a(g.b(this.b), r3);
            return;
        L9:
            a(r3, this.a, new j0(this, r4, r5));
        }

        private /* synthetic */ void b() {
            this.a.onRewardedVideoCompleted(g.b(this.b));
        }

        private /* synthetic */ void b(Bundle r3) {
            this.a.d(g.b(this.b), r3);
        }

        public static /* synthetic */ void b(c r0) {
            r0.a();
        }

        private void b(String r4, final Bundle r5) {
            if (g.b(this.b).v().compareAndSet(false, true) == false) goto L6;
            a(r4, this.a, new x0(this, r5));
            return;
        }

        private /* synthetic */ void c() {
            this.a.onRewardedVideoStarted(g.b(this.b));
        }

        private /* synthetic */ void c(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        public static /* synthetic */ void c(c r0, Bundle r1) {
            r0.a(r1);
        }

        private void c(String r3, final Bundle r4) {
            if (g.b(this.b).v().get() == false) goto L9;
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            g.d(this.b).b("MediationAdapterWrapper", g.c(this.b) + ": blocking ad loaded callback for " + g.b(this.b) + " since onAdHidden() has been called");
        L7:
            g.j(this.b).o().a(g.b(this.b), r3);
            return;
        L9:
            g.e(this.b).set(true);
            a(r3, this.a, new u0(this, r4));
        }

        private /* synthetic */ void d() {
            this.a.onRewardedVideoCompleted(g.b(this.b));
        }

        private /* synthetic */ void d(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        public static /* synthetic */ void d(c r0, Bundle r1) {
            r0.h(r1);
        }

        private /* synthetic */ void e() {
            this.a.onRewardedVideoStarted(g.b(this.b));
        }

        private /* synthetic */ void e(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        public static /* synthetic */ void e(c r0, Bundle r1) {
            r0.f(r1);
        }

        private /* synthetic */ void f(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        public static /* synthetic */ void f(c r0, Bundle r1) {
            r0.j(r1);
        }

        private /* synthetic */ void g(Bundle r3) {
            this.a.a(g.b(this.b), r3);
        }

        public static /* synthetic */ void g(c r0, de r1, MaxReward r2, Bundle r3) {
            r0.a(r1, r2, r3);
        }

        private /* synthetic */ void h(Bundle r3) {
            this.a.c(g.b(this.b), r3);
        }

        public static /* synthetic */ void h(c r0, MaxError r1) {
            r0.a(r1);
        }

        private /* synthetic */ void i(Bundle r3) {
            this.a.e(g.b(this.b), r3);
        }

        public static /* synthetic */ void i(c r0, Bundle r1) {
            r0.b(r1);
        }

        private /* synthetic */ void j(Bundle r4) {
            if (g.a(this.b).compareAndSet(false, true) == false) goto L6;
            this.a.f(g.b(this.b), r4);
            return;
        }

        public static /* synthetic */ void j(c r0) {
            r0.d();
        }

        public static /* synthetic */ void k(c r0, Bundle r1) {
            r0.e(r1);
        }

        public static /* synthetic */ void l(c r0, Runnable r1, MaxAdListener r2, String r3) {
            r0.a(r1, r2, r3);
        }

        public static /* synthetic */ void m(c r0, Bundle r1) {
            r0.g(r1);
        }

        public static /* synthetic */ void n(c r0) {
            r0.c();
        }

        public static /* synthetic */ void o(c r0, MaxError r1, Bundle r2) {
            r0.a(r1, r2);
        }

        public static /* synthetic */ void p(c r0, Bundle r1) {
            r0.i(r1);
        }

        public static /* synthetic */ void q(c r0) {
            r0.b();
        }

        public static /* synthetic */ void r(c r0) {
            r0.e();
        }

        public static /* synthetic */ void s(c r0, Bundle r1) {
            r0.d(r1);
        }

        public static /* synthetic */ void t(c r0, Bundle r1) {
            r0.c(r1);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked() {
            onAdViewAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad clicked with extra info: " + r4);
        L5:
            a("onAdViewAdClicked", this.a, new s0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed(Bundle r3) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad collapsed");
        L5:
            a("onAdViewAdCollapsed", this.a, new p0(this));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError r2) {
            onAdViewAdDisplayFailed(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": adview ad failed to display with error: " + r4);
        L5:
            a("onAdViewAdDisplayFailed", r4, r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed(Bundle r4) {
            if (g.b(this.b).X() == false) goto L5;
            return;
        L5:
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad displayed with extra info: " + r4);
        L8:
            a("onAdViewAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded() {
            onAdViewAdExpanded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad expanded");
        L5:
            a("onAdViewAdExpanded", this.a, new r0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden() {
            onAdViewAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad hidden with extra info: " + r4);
        L5:
            b("onAdViewAdHidden", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": adview ad ad failed to load with error: " + r4);
        L5:
            a("onAdViewAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View r2) {
            onAdViewAdLoaded(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": adview ad loaded with extra info: " + r5);
        L5:
            g.a(this.b, r4);
            c("onAdViewAdLoaded", r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked() {
            onAppOpenAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": app open ad clicked with extra info: " + r4);
        L5:
            a("onAppOpenAdClicked", this.a, new i0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError r2) {
            onAppOpenAdDisplayFailed(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": app open ad display failed with error: " + r4);
        L5:
            a("onAppOpenAdDisplayFailed", r4, r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": app open ad displayed with extra info: " + r4);
        L5:
            a("onAppOpenAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden() {
            onAppOpenAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": app open ad hidden with extra info: " + r4);
        L5:
            b("onAppOpenAdHidden", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": app open ad failed to load with error: " + r4);
        L5:
            a("onAppOpenAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded() {
            onAppOpenAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": app open ad loaded with extra info: " + r4);
        L5:
            c("onAppOpenAdLoaded", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked() {
            onInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad clicked with extra info: " + r4);
        L5:
            a("onInterstitialAdClicked", this.a, new w0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError r2) {
            onInterstitialAdDisplayFailed(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad failed to display with error " + r4);
        L5:
            a("onInterstitialAdDisplayFailed", r4, r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad displayed with extra info: " + r4);
        L5:
            a("onInterstitialAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden() {
            onInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad hidden with extra info " + r4);
        L5:
            b("onInterstitialAdHidden", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad failed to load with error " + r4);
        L5:
            a("onInterstitialAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded() {
            onInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": interstitial ad loaded with extra info: " + r4);
        L5:
            c("onInterstitialAdLoaded", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked() {
            onNativeAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": native ad clicked");
        L5:
            a("onNativeAdClicked", this.a, new t0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdDisplayed(Bundle r4) {
            if (g.b(this.b).X() == false) goto L5;
            return;
        L5:
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": native ad displayed with extra info: " + r4);
        L8:
            a("onNativeAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": native ad ad failed to load with error: " + r4);
        L5:
            a("onNativeAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoaded(MaxNativeAd r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": native ad loaded with extra info: " + r5);
        L5:
            g.a(this.b, r4);
            c("onNativeAdLoaded", r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked() {
            onRewardedAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad clicked with extra info: " + r4);
        L5:
            a("onRewardedAdClicked", this.a, new z0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError r2) {
            onRewardedAdDisplayFailed(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad display failed with error: " + r4);
        L5:
            a("onRewardedAdDisplayFailed", r4, r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad displayed with extra info: " + r4);
        L5:
            a("onRewardedAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden() {
            onRewardedAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad hidden with extra info: " + r4);
        L5:
            b("onRewardedAdHidden", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad failed to load with error: " + r4);
        L5:
            a("onRewardedAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded() {
            onRewardedAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad loaded with extra info: " + r4);
        L5:
            c("onRewardedAdLoaded", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdVideoCompleted() {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded video completed");
        L5:
            a("onRewardedAdVideoCompleted", this.a, new n0(this));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdVideoStarted() {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded video started");
        L5:
            a("onRewardedAdVideoStarted", this.a, new m0(this));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked() {
            onRewardedInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked(final Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial ad clicked with extra info: " + r4);
        L5:
            a("onRewardedInterstitialAdClicked", this.a, new v0(this, r4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError r2) {
            onRewardedInterstitialAdDisplayFailed(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError r4, Bundle r5) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial ad display failed with error: " + r4);
        L5:
            a("onRewardedInterstitialAdDisplayFailed", r4, r5);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed() {
            onRewardedInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial ad displayed with extra info: " + r4);
        L5:
            a("onRewardedInterstitialAdDisplayed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden() {
            onRewardedInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial ad hidden with extra info: " + r4);
        L5:
            b("onRewardedInterstitialAdHidden", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoadFailed(MaxAdapterError r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).k("MediationAdapterWrapper", g.c(this.b) + ": rewarded ad failed to load with error: " + r4);
        L5:
            a("onRewardedInterstitialAdLoadFailed", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded() {
            onRewardedInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded(Bundle r4) {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial ad loaded with extra info: " + r4);
        L5:
            c("onRewardedInterstitialAdLoaded", r4);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdVideoCompleted() {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial completed");
        L5:
            a("onRewardedInterstitialAdVideoCompleted", this.a, new k0(this));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdVideoStarted() {
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": rewarded interstitial started");
        L5:
            a("onRewardedInterstitialAdVideoStarted", this.a, new h0(this));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(MaxReward r2) {
            onUserRewarded(r2, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(final MaxReward r5, final Bundle r6) {
            if ((g.b(this.b) instanceof de) == true) goto L5;
            return;
        L5:
            final de r0 = (de) g.b(this.b);
            if (r0.m0().compareAndSet(false, true) == false) goto L12;
            g.d(this.b);
            if (com.applovin.impl.sdk.t.a() == false) goto L10;
            g.d(this.b).d("MediationAdapterWrapper", g.c(this.b) + ": user was rewarded: " + r5);
        L10:
            a("onUserRewarded", this.a, new l0(this, r0, r5, r6));
            return;
        }
    }

    private static class d implements MaxAdapter.OnCompletionListener {
        private final com.applovin.impl.sdk.k a;
        private final ke b;
        private final long c;
        private final Runnable d;

        public d(com.applovin.impl.sdk.k r1, ke r2, long r3, Runnable r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        public static /* synthetic */ void a(d r0, MaxAdapter.InitializationStatus r1, String r2) {
            r0.a(r1, r2);
        }

        private /* synthetic */ void a(MaxAdapter.InitializationStatus r11, String r12) {
            long r6 = SystemClock.elapsedRealtime() - this.c;
            this.a.N().a(this.b, r6, r11, r12);
            Runnable r13 = this.d;
            if (r13 == null) goto L6;
            r13.run();
            return;
        }

        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
        public void onCompletion(final MaxAdapter.InitializationStatus r2, final String r3) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new a1(this, r2, r3), this.b.h());
        }
    }

    private static class e {
        private final wj a;
        private final b b;
        private final AtomicBoolean c;

        e(wj r2, b r3) {
            this.c = new AtomicBoolean();
            this.a = r2;
            this.b = r3;
        }

        static /* synthetic */ wj a(e r0) {
            return r0.a;
        }

        static /* synthetic */ AtomicBoolean b(e r0) {
            return r0.c;
        }

        static /* synthetic */ b c(e r0) {
            return r0.b;
        }
    }

    private class f extends xl {
        private final WeakReference h;
        final /* synthetic */ g i;

        private f(g r3) {
            this.i = r3;
            super("TaskTimeoutMediatedAd", g.j(r3));
            this.h = new WeakReference(g.i(r3));
        }

        /* synthetic */ f(g r1, a r2) {
            this(r1);
        }

        private void b(be r2) {
            if (r2 == null) goto L5;
            this.a.U().a(r2);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.a(this.i).get() == false) goto L5;
            return;
        L5:
            if (g.b(this.i).Y() == false) goto L11;
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            this.c.a(this.b, g.c(this.i) + " is timing out, considering JS Tag ad loaded: " + g.b(this.i));
        L9:
            b(g.b(this.i));
            return;
        L11:
            if (com.applovin.impl.sdk.t.a() == false) goto L13;
            this.c.b(this.b, g.c(this.i) + " is timing out " + g.b(this.i) + "...");
        L13:
            b(g.b(this.i));
            MaxErrorImpl r0 = new MaxErrorImpl(-5101, "Adapter timed out");
            c r1 = (c) this.h.get();
            if (r1 == null) goto L19;
            c.a(r1, this.b, r0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$g, reason: collision with other inner class name */
    private class C0131g extends xl {
        private final e h;
        final /* synthetic */ g i;

        private C0131g(g r2, e r3) {
            this.i = r2;
            super("TaskTimeoutSignalCollection", g.j(r2));
            this.h = r3;
        }

        /* synthetic */ C0131g(g r1, e r2, a r3) {
            this(r1, r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.b(this.h).get() == false) goto L5;
            return;
        L5:
            if (com.applovin.impl.sdk.t.a() == false) goto L7;
            this.c.b(this.b, g.c(this.i) + " is timing out " + e.a(this.h) + "...");
        L7:
            g.a(this.i, new MaxErrorImpl(-5210, "The adapter (" + g.c(this.i) + ") timed out"), this.h);
        }
    }

    g(ke r3, MaxAdapter r4, boolean r5, com.applovin.impl.sdk.k r6) {
        this.a = new Handler(Looper.getMainLooper());
        this.n = new c(this, null);
        this.p = new AtomicBoolean(true);
        this.q = new AtomicBoolean(false);
        this.r = new AtomicBoolean(false);
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r6 == null) goto L9;
        this.d = r3.c();
        this.g = r4;
        this.b = r6;
        this.c = r6.L();
        this.e = r3;
        this.f = r4.getClass().getSimpleName();
        this.s = r5;
        return;
    L9:
        throw new IllegalArgumentException("No sdk specified");
    L11:
        throw new IllegalArgumentException("No adapter specified");
    L13:
        throw new IllegalArgumentException("No adapter name specified");
    }

    static /* synthetic */ View a(g r0, View r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ MaxNativeAd a(g r0, MaxNativeAd r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ AtomicBoolean a(g r0) {
        return r0.q;
    }

    private /* synthetic */ void a(Activity r4) {
        ((MaxAppOpenAdapter) this.g).showAppOpenAd(this.o, r4, this.n);
    }

    private /* synthetic */ void a(ViewGroup r8, Lifecycle r9, Activity r10) {
        ((MaxInterstitialAdViewAdapter) this.g).showInterstitialAd(this.o, r8, r9, r10, this.n);
    }

    private /* synthetic */ void a(be r3, Activity r4) {
        this.b.G().a((de) r3, r4, this.n);
    }

    private /* synthetic */ void a(be r4, Runnable r5) {
        a(this.e, r4);
        r5.run();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        String r6 = "Failed to start loading ad for " + this.d + " due to: " + th;
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", r6);
        c.a(this.n, "load_ad", new MaxErrorImpl(-1, r6));
        this.b.B().a("MediationAdapterWrapper", "load_ad", th, CollectionUtils.hashMap("adapter_class", this.e.b()));
        a("load_ad");
        this.b.O().a(this.e.b(), "load_ad", this.i);
    }

    private void a(ke r3, be r4) {
        a(new f(this, null), r3, r4);
    }

    private void a(ke r3, e r4) {
        a(new C0131g(this, r4, null), r3, null);
    }

    public static /* synthetic */ void a(g r0, Activity r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(g r0, MaxError r1, e r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(g r0, String r1, e r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(wj r4, e r5, MaxSignalProvider r6, MaxAdapterSignalCollectionParameters r7, Activity r8) {
        a(r4, r5);
        r6.collectSignal(r7, r8, new a(this, r5));     // Catch: Throwable -> L5
    L8:
        if (e.b(r5).get() == false) goto L11;
        return;
    L11:
        if (r4.m() == 0) goto L13;
        return;
    L13:
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        this.c.a("MediationAdapterWrapper", "Failing signal collection " + r4 + " since it has 0 timeout");
    L15:
        a(new MaxErrorImpl(-5210, "The adapter (" + this.f + ") has 0 timeout"), r5);
        return;
    L5:
        th = move-exception;
        MaxErrorImpl r9 = new MaxErrorImpl("Failed signal collection for " + this.d + " due to: " + th);
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", r9.getMessage());
        a(r9, r5);
        this.b.B().a("MediationAdapterWrapper", "collect_signal", th, CollectionUtils.hashMap("adapter_class", this.e.b()));
        a("collect_signal");
        this.b.O().a(this.e.b(), "collect_signal", this.i);
        goto L8
    }

    private void a(xl r7, ke r8, be r9) {
        long r0 = r8.m();
        if (r0 > 0) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        com.applovin.impl.sdk.t r10 = this.c;
        StringBuilder r1 = new StringBuilder();
        r1.append("Non-positive timeout set for ");
        if (r9 == null) goto L9;
        r8 = r9;
    L9:
        r1.append(r8);
        r1.append(", not scheduling a timeout");
        r10.a("MediationAdapterWrapper", r1.toString());
        return;
    L19:
        return;
    L12:
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        com.applovin.impl.sdk.t r3 = this.c;
        StringBuilder r4 = new StringBuilder();
        r4.append("Setting timeout ");
        r4.append(r0);
        r4.append("ms for ");
        if (r9 == null) goto L16;
        r8 = r9;
    L16:
        r4.append(r8);
        r3.a("MediationAdapterWrapper", r4.toString());
    L17:
        this.b.l0().a(r7, sm.b.d, r0);
    }

    private void a(MaxError r4, e r5) {
        if (e.b(r5).compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (e.c(r5) == null) goto L9;
        e.c(r5).a(r4);
        return;
    }

    private /* synthetic */ void a(MaxAdapterResponseParameters r3, Activity r4) {
        ((MaxInterstitialAdapter) this.g).loadInterstitialAd(r3, r4, this.n);
    }

    private /* synthetic */ void a(MaxAdapterResponseParameters r3, MaxAdFormat r4, Activity r5) {
        ((MaxAdViewAdapter) this.g).loadAdViewAd(r3, r4, r5, this.n);
    }

    private /* synthetic */ void a(Runnable r6) {
        r6.run();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        String r0 = "Failed to start displaying ad for " + this.d + " due to: " + th;
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", r0);
        c.a(this.n, "show_ad", new MaxErrorImpl(-1, r0), null);
        this.b.B().a("MediationAdapterWrapper", "show_ad", th, CollectionUtils.hashMap("adapter_class", this.e.b()));
        a("show_ad");
        this.b.O().a(this.e.b(), "show_ad", this.i);
    }

    private void a(final Runnable r2, be r3) {
        a("show_ad", r3.getFormat(), new t(this, r2));
    }

    private /* synthetic */ void a(Runnable r8, MaxAdapterInitializationParameters r9, Activity r10) {
        long r3 = SystemClock.elapsedRealtime();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a("MediationAdapterWrapper", "Initializing " + this.f + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.e.r());
    L5:
        this.g.initialize(r9, r10, new d(this.b, this.e, r3, r8));
    }

    private void a(String r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d("MediationAdapterWrapper", "Marking " + this.f + " as disabled due to: " + r4);
    L5:
        this.p.set(false);
    }

    private void a(String r4, e r5) {
        if (e.b(r5).compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (e.c(r5) == null) goto L9;
        e.c(r5).onSignalCollected(r4);
        return;
    }

    private void a(final String r3, MaxAdFormat r4, final Runnable r5) {
        Runnable r0 = new o(this, r3, r5);
        if (a(r3, r4) == false) goto L6;
        this.a.post(r0);
        return;
    L6:
        if (((Boolean) this.b.a(oj.a0)).booleanValue() == false) goto L8;
        this.b.l0().a(new kn(this.b, true, r3 + ":" + this.e.c(), r0), this.e);
        return;
    L8:
        r0.run();
    }

    private /* synthetic */ void a(String r5, Runnable r6) {
    L10:
        th = move-exception;
        com.applovin.impl.sdk.t.c("MediationAdapterWrapper", "Failed operation " + r5 + " for " + this.d, th);
        StringBuilder r1 = new StringBuilder();
        r1.append("fail_");
        r1.append(r5);
        a(r1.toString());
        if (r5.equals("destroy") == true) goto L18;
        this.b.O().a(this.e.b(), r5, this.i);
        HashMap<String, String> r2 = CollectionUtils.hashMap("is_wrapper", "true");
        CollectionUtils.putStringIfValid("adapter_class", this.e.b(), r2);
        this.b.B().a("MediationAdapterWrapper", r5, th, r2);
        return;
    L18:
        return;
    L4:
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a("MediationAdapterWrapper", this.f + ": running " + r5 + "...");     // Catch: Throwable -> L10
    L6:
        r6.run();     // Catch: Throwable -> L10
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.c.a("MediationAdapterWrapper", this.f + ": finished " + r5 + "");     // Catch: Throwable -> L10
        return;
    }

    private boolean a(String r3, MaxAdFormat r4) {
        MaxAdapter r0 = this.g;
        if (r0 != null) goto L7;
    L5:
        return this.e.r();
    L7:
        if ("initialize".equals(r3) == false) goto L13;
        Boolean r5 = r0.shouldInitializeOnUiThread();
        if (r5 == null) goto L5;
        return r5.booleanValue();
    L13:
        if ("collect_signal".equals(r3) == false) goto L19;
        Boolean r6 = r0.shouldCollectSignalsOnUiThread();
        if (r6 == null) goto L5;
        return r6.booleanValue();
    L19:
        if ("load_ad".equals(r3) == false) goto L26;
        if (r4 == null) goto L26;
        Boolean r7 = r0.shouldLoadAdsOnUiThread(r4);
        if (r7 == null) goto L5;
        return r7.booleanValue();
    L26:
        if ("show_ad".equals(r3) == false) goto L5;
        if (r4 == null) goto L5;
        Boolean r8 = r0.shouldShowAdsOnUiThread(r4);
        if (r8 == null) goto L5;
        return r8.booleanValue();
    }

    static /* synthetic */ be b(g r0) {
        return r0.i;
    }

    private /* synthetic */ void b(Activity r4) {
        ((MaxRewardedAdapter) this.g).showRewardedAd(this.o, r4, this.n);
    }

    private /* synthetic */ void b(ViewGroup r8, Lifecycle r9, Activity r10) {
        ((MaxRewardedAdViewAdapter) this.g).showRewardedAd(this.o, r8, r9, r10, this.n);
    }

    public static /* synthetic */ void b(g r0, Runnable r1) {
        r0.a(r1);
    }

    private /* synthetic */ void b(MaxAdapterResponseParameters r3, Activity r4) {
        ((MaxAppOpenAdapter) this.g).loadAppOpenAd(r3, r4, this.n);
    }

    private void b(String r2, Runnable r3) {
        a(r2, null, r3);
    }

    private boolean b(be r7, Activity r8) {
        if (r7 == null) goto L28;
        if (r7.z() != null) goto L9;
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", "Adapter has been garbage collected");
        MaxErrorImpl r9 = new MaxErrorImpl(-1, "Adapter has been garbage collected");
    L6:
        c.a(this.n, "ad_show", r9, null);
        return false;
    L9:
        if (r7.z() != this) goto L26;
        if (r8 != null) goto L17;
        if (MaxAdFormat.APP_OPEN == r7.getFormat()) goto L17;
        throw new IllegalArgumentException("No activity specified");
    L17:
        if (this.p.get() == true) goto L20;
        String r10 = "Mediation adapter '" + this.f + "' is disabled. Showing ads with this adapter is disabled.";
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", r10);
        r9 = new MaxErrorImpl(-1, r10);
        goto L6
    L20:
        if (j() == false) goto L24;
        return true;
    L24:
        throw new IllegalStateException("Mediation adapter '" + this.f + "' does not have an ad loaded. Please load an ad first");
    L26:
        throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
    L28:
        throw new IllegalArgumentException("No mediated ad specified");
    }

    static /* synthetic */ String c(g r0) {
        return r0.f;
    }

    private /* synthetic */ void c(Activity r4) {
        ((MaxRewardedInterstitialAdapter) this.g).showRewardedInterstitialAd(this.o, r4, this.n);
    }

    public static /* synthetic */ void c(g r0, MaxAdapterResponseParameters r1, Activity r2) {
        r0.d(r1, r2);
    }

    private /* synthetic */ void c(MaxAdapterResponseParameters r3, Activity r4) {
        ((MaxRewardedAdapter) this.g).loadRewardedAd(r3, r4, this.n);
    }

    static /* synthetic */ com.applovin.impl.sdk.t d(g r0) {
        return r0.c;
    }

    private /* synthetic */ void d(Activity r4) {
        ((MaxInterstitialAdapter) this.g).showInterstitialAd(this.o, r4, this.n);
    }

    public static /* synthetic */ void d(g r0, MaxAdapterResponseParameters r1, MaxAdFormat r2, Activity r3) {
        r0.a(r1, r2, r3);
    }

    private /* synthetic */ void d(MaxAdapterResponseParameters r3, Activity r4) {
        ((MaxRewardedInterstitialAdapter) this.g).loadRewardedInterstitialAd(r3, r4, this.n);
    }

    static /* synthetic */ AtomicBoolean e(g r0) {
        return r0.r;
    }

    public static /* synthetic */ void e(g r0, MaxAdapterResponseParameters r1, Activity r2) {
        r0.b(r1, r2);
    }

    private /* synthetic */ void e(MaxAdapterResponseParameters r3, Activity r4) {
        ((MediationAdapterBase) this.g).loadNativeAd(r3, r4, this.n);
    }

    static /* synthetic */ Handler f(g r0) {
        return r0.a;
    }

    public static /* synthetic */ void f(g r0, String r1, Runnable r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ ke g(g r0) {
        return r0.e;
    }

    public static /* synthetic */ void g(g r0, be r1, Runnable r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ String h(g r0) {
        return r0.h;
    }

    public static /* synthetic */ void h(g r0, wj r1, e r2, MaxSignalProvider r3, MaxAdapterSignalCollectionParameters r4, Activity r5) {
        r0.a(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ c i(g r0) {
        return r0.n;
    }

    static /* synthetic */ com.applovin.impl.sdk.k j(g r0) {
        return r0.b;
    }

    public static /* synthetic */ void k(g r0) {
        r0.l();
    }

    private /* synthetic */ void l() {
        a("destroy");
        this.g.onDestroy();
        this.g = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
    }

    public static /* synthetic */ void l(g r0, Runnable r1, MaxAdapterInitializationParameters r2, Activity r3) {
        r0.a(r1, r2, r3);
    }

    public static /* synthetic */ void m(g r0, ViewGroup r1, Lifecycle r2, Activity r3) {
        r0.a(r1, r2, r3);
    }

    public static /* synthetic */ void n(g r0, be r1, Activity r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void o(g r0, Activity r1) {
        r0.d(r1);
    }

    public static /* synthetic */ void p(g r0, MaxAdapterResponseParameters r1, Activity r2) {
        r0.c(r1, r2);
    }

    public static /* synthetic */ void q(g r0, ViewGroup r1, Lifecycle r2, Activity r3) {
        r0.b(r1, r2, r3);
    }

    public static /* synthetic */ void r(g r0, MaxAdapterResponseParameters r1, Activity r2) {
        r0.e(r1, r2);
    }

    public static /* synthetic */ void s(g r0, MaxAdapterResponseParameters r1, Activity r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void t(g r0, Activity r1) {
        r0.c(r1);
    }

    public static /* synthetic */ void u(g r0, Activity r1) {
        r0.a(r1);
    }

    void a() {
        if (this.s == false) goto L5;
        return;
    L5:
        b("destroy", new u(this));
    }

    public void a(ViewGroup r1) {
        this.m = r1;
    }

    public void a(be r3, final ViewGroup r4, final Lifecycle r5, final Activity r6) {
        if (b(r3, r6) == true) goto L5;
        return;
    L5:
        if (r3.getFormat() != MaxAdFormat.INTERSTITIAL) goto L8;
        Runnable r0 = new v(this, r4, r5, r6);
    L10:
        a(r0, r3);
        return;
    L8:
        if (r3.getFormat() != MaxAdFormat.REWARDED) goto L12;
        r0 = new w(this, r4, r5, r6);
        goto L10
    L12:
        throw new IllegalStateException("Failed to show " + r3 + ": " + r3.getFormat() + " is not a supported ad format");
    }

    void a(final MaxAdapterInitializationParameters r2, final Activity r3, final Runnable r4) {
        b("initialize", new s(this, r4, r2, r3));
    }

    void a(final MaxAdapterSignalCollectionParameters r8, final wj r9, final Activity r10, b r11) {
        if (r11 == null) goto L13;
        if (this.p.get() == true) goto L7;
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", "Mediation adapter '" + this.f + "' is disabled. Signal collection ads with this adapter is disabled.");
        r11.a(new MaxErrorImpl("The adapter (" + this.f + ") is disabled"));
        return;
    L7:
        final e r3 = new e(r9, r11);
        MaxAdapter r12 = this.g;
        if ((r12 instanceof MaxSignalProvider) == false) goto L10;
        final MaxSignalProvider r4 = (MaxSignalProvider) r12;
        b("collect_signal", new x(this, r9, r3, r4, r8, r10));
        return;
    L10:
        a(new MaxErrorImpl(-5211, "The adapter (" + this.f + ") does not support signal collection"), r3);
        return;
    L13:
        throw new IllegalArgumentException("No callback specified");
    }

    public void a(MaxNativeAdView r1) {
        this.l = r1;
    }

    void a(String r1, be r2) {
        this.h = r1;
        this.i = r2;
    }

    public void a(String r2, final MaxAdapterResponseParameters r3, final be r4, final Activity r5, MediationServiceImpl.b r6) {
        if (r4 == null) goto L34;
        if (this.p.get() == true) goto L7;
        String r7 = "Mediation adapter '" + this.f + "' was disabled due to earlier failures. Loading ads with this adapter is disabled.";
        com.applovin.impl.sdk.t.h("MediationAdapterWrapper", r7);
        r6.onAdLoadFailed(r2, new MaxErrorImpl(-1, r7));
        return;
    L7:
        this.o = r3;
        c.a(this.n, r6);
        if (r4.X() == false) goto L10;
        final MaxAdFormat r8 = r4.H();
    L12:
        if (r8 != MaxAdFormat.INTERSTITIAL) goto L15;
        final Runnable r9 = new y(this, r3, r5);
    L29:
        a("load_ad", r8, new e0(this, r4, r9));
        return;
    L15:
        if (r8 != MaxAdFormat.APP_OPEN) goto L18;
        r9 = new z(this, r3, r5);
        goto L29
    L18:
        if (r8 != MaxAdFormat.REWARDED) goto L21;
        r9 = new a0(this, r3, r5);
        goto L29
    L21:
        if (r8 != MaxAdFormat.REWARDED_INTERSTITIAL) goto L24;
        r9 = new b0(this, r3, r5);
        goto L29
    L24:
        if (r8 != MaxAdFormat.NATIVE) goto L27;
        r9 = new c0(this, r3, r5);
        goto L29
    L27:
        if (r8.isAdViewAd() == false) goto L32;
        r9 = new d0(this, r3, r8, r5);
        goto L29
    L32:
        throw new IllegalStateException("Failed to load " + r4 + ": " + r4.getFormat() + " (" + r4.H() + ") is not a supported ad format");
    L10:
        r8 = r4.getFormat();
        goto L12
    L34:
        throw new IllegalArgumentException("No mediated ad specified");
    }

    public String b() {
        MaxAdapter r0 = this.g;
        if (r0 == null) goto L12;
        return r0.getAdapterVersion();
    L6:
        th = move-exception;
        com.applovin.impl.sdk.t.c("MediationAdapterWrapper", "Failed to get adapter version for " + this.d, th);
        this.b.B().a("MediationAdapterWrapper", "adapter_version", th, CollectionUtils.hashMap("adapter_class", this.e.b()));
        a("adapter_version");
        this.b.O().a(this.e.b(), "adapter_version", this.i);
        return null;
    L12:
        return null;
    }

    public MediationServiceImpl.b c() {
        return c.a(this.n);
    }

    public void c(final be r3, final Activity r4) {
        if (b(r3, r4) == true) goto L5;
        return;
    L5:
        if (r3.X() == false) goto L8;
        Runnable r0 = new f0(this, r3, r4);
    L19:
        a(r0, r3);
        return;
    L8:
        if (r3.getFormat() != MaxAdFormat.INTERSTITIAL) goto L11;
        r0 = new g0(this, r4);
        goto L19
    L11:
        if (r3.getFormat() != MaxAdFormat.APP_OPEN) goto L14;
        r0 = new p(this, r4);
        goto L19
    L14:
        if (r3.getFormat() != MaxAdFormat.REWARDED) goto L17;
        r0 = new q(this, r4);
        goto L19
    L17:
        if (r3.getFormat() != MaxAdFormat.REWARDED_INTERSTITIAL) goto L21;
        r0 = new r(this, r4);
        goto L19
    L21:
        throw new IllegalStateException("Failed to show " + r3 + ": " + r3.getFormat() + " is not a supported ad format");
    }

    public View d() {
        return this.j;
    }

    public MaxNativeAd e() {
        return this.k;
    }

    public MaxNativeAdView f() {
        return this.l;
    }

    public String g() {
        return this.d;
    }

    public ViewGroup h() {
        return this.m;
    }

    public String i() {
        MaxAdapter r0 = this.g;
        if (r0 == null) goto L12;
        return r0.getSdkVersion();
    L6:
        th = move-exception;
        com.applovin.impl.sdk.t.c("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.d, th);
        this.b.B().a("MediationAdapterWrapper", HianalyticsBaseData.SDK_VERSION, th, CollectionUtils.hashMap("adapter_class", this.e.b()));
        a(HianalyticsBaseData.SDK_VERSION);
        this.b.O().a(this.e.b(), HianalyticsBaseData.SDK_VERSION, this.i);
        return null;
    L12:
        return null;
    }

    public boolean j() {
        if (this.q.get() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.r.get() == false) goto L7;
        return true;
    }

    public boolean k() {
        return this.p.get();
    }

    public String toString() {
        return "MediationAdapterWrapper{adapterTag='" + this.f + "'}";
    }
}
