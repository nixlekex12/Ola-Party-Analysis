package com.applovin.impl.mediation.ads;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.bc;
import com.applovin.impl.ee;
import com.applovin.impl.h8;
import com.applovin.impl.kn;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.qe;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.v;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdLoaderImpl extends com.applovin.impl.mediation.ads.a implements com.applovin.impl.sdk.a.InterfaceC0138a, v.b {
    private final c a;
    private String b;
    private String c;
    private com.applovin.impl.mediation.d.b d;
    private final Object e;
    private MaxNativeAdListener f;
    private final Map g;
    private final Set h;

    class a implements Runnable {
        final /* synthetic */ MaxNativeAd a;
        final /* synthetic */ List b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ MaxNativeAdLoaderImpl d;

        a(MaxNativeAdLoaderImpl r1, MaxNativeAd r2, List r3, ViewGroup r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.prepareForInteraction(this.b, this.c) == true) goto L6;
            t.h(this.d.tag, "Failed to prepare native ad for interaction...");
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ MaxNativeAdView a;
        final /* synthetic */ ee b;
        final /* synthetic */ MaxNativeAd c;
        final /* synthetic */ MaxNativeAdLoaderImpl d;

        b(MaxNativeAdLoaderImpl r1, MaxNativeAdView r2, ee r3, MaxNativeAd r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            t r0 = this.d.logger;
            if (t.a() == false) goto L5;
            MaxNativeAdLoaderImpl r1 = this.d;
            r1.logger.a(r1.tag, "Rendering native ad view: " + this.a);
        L5:
            this.a.render(this.b, MaxNativeAdLoaderImpl.a(this.d), this.d.sdk);
            this.c.setNativeAdView(this.a);
            if (this.c.prepareForInteraction(this.a.getClickableViews(), this.a) == true) goto L9;
            this.c.prepareViewForInteraction(this.a);
            return;
        }
    }

    private class c implements com.applovin.impl.mediation.ads.a.InterfaceC0128a {
        final /* synthetic */ MaxNativeAdLoaderImpl a;

        private c(MaxNativeAdLoaderImpl r1) {
            this.a = r1;
        }

        /* synthetic */ c(MaxNativeAdLoaderImpl r1, a r2) {
            this(r1);
        }

        public static /* synthetic */ void a(c r0, MaxAd r1) {
            r0.a(r1);
        }

        private /* synthetic */ void a(MaxAd r8) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxNativeAdLoaderImpl r1 = this.a;
            r1.logger.a(r1.tag, "Native ad loaded");
        L5:
            ee r2 = (ee) r8;
            r2.g(MaxNativeAdLoaderImpl.c(this.a));
            r2.f(MaxNativeAdLoaderImpl.d(this.a));
            this.a.sdk.v().d(r2);
            Object r3 = MaxNativeAdLoaderImpl.e(this.a);
            monitor-enter(r3);
            MaxNativeAdLoaderImpl.f(this.a).add(r2);     // Catch: Throwable -> L35
            monitor-exit(r3);     // Catch: Throwable -> L35
            MaxNativeAdView r4 = MaxNativeAdLoaderImpl.a(this.a, r2.L());
            if (r4 != null) goto L21;
            t r5 = this.a.logger;
            if (t.a() == false) goto L14;
            MaxNativeAdLoaderImpl r6 = this.a;
            r6.logger.a(r6.tag, "No custom view provided, checking template");
        L14:
            String r7 = r2.o0();
            if (StringUtils.isValidString(r7) == false) goto L21;
            t r9 = this.a.logger;
            if (t.a() == false) goto L19;
            MaxNativeAdLoaderImpl r10 = this.a;
            r10.logger.a(r10.tag, "Using template: " + r7 + "...");
        L19:
            r4 = new MaxNativeAdView(r7, com.applovin.impl.sdk.k.k());
        L21:
            if (r4 != null) goto L30;
            t r11 = this.a.logger;
            if (t.a() == false) goto L25;
            MaxNativeAdLoaderImpl r12 = this.a;
            r12.logger.a(r12.tag, "No native ad view to render. Returning the native ad to be rendered later.");
        L25:
            t r13 = this.a.logger;
            if (t.a() == false) goto L28;
            MaxNativeAdLoaderImpl r14 = this.a;
            r14.logger.a(r14.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=" + r8 + "), listener=" + MaxNativeAdLoaderImpl.b(this.a));
        L28:
            bc.a(MaxNativeAdLoaderImpl.b(this.a), null, r8, true);
            MaxNativeAdLoaderImpl.a(this.a, r2);
            return;
        L30:
            a(r4);
            MaxNativeAdLoaderImpl.a(this.a, r4, r2, r2.getNativeAd());
            t r15 = this.a.logger;
            if (t.a() == false) goto L33;
            MaxNativeAdLoaderImpl r16 = this.a;
            r16.logger.a(r16.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=" + r4 + ", nativeAd=" + r8 + "), listener=" + MaxNativeAdLoaderImpl.b(this.a));
        L33:
            bc.a(MaxNativeAdLoaderImpl.b(this.a), r4, r8, true);
            MaxNativeAdLoaderImpl.a(this.a, r2);
            MaxNativeAdLoaderImpl.a(this.a, r4);
            return;
        L35:
            th = move-exception;
            throw th;
        }

        private void a(MaxNativeAdView r4) {
            com.applovin.impl.mediation.ads.b r5 = r4.getAdViewTracker();
            if (r5 != null) goto L5;
            return;
        L5:
            ee r6 = r5.b();
            if (r6 == null) goto L12;
            t r0 = this.a.logger;
            if (t.a() == false) goto L10;
            MaxNativeAdLoaderImpl r1 = this.a;
            r1.logger.a(r1.tag, "Destroying previous ad");
        L10:
            this.a.destroy(r6);
            return;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxNativeAdLoaderImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxNativeAdListener.onNativeAdClicked(nativeAd=" + r5 + "), listener=" + MaxNativeAdLoaderImpl.b(this.a));
        L5:
            bc.a(MaxNativeAdLoaderImpl.b(this.a), r5, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd r1, MaxError r2) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd r1) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd r1) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String r5, MaxError r6) {
            MaxNativeAdLoaderImpl.a(this.a, ((MaxErrorImpl) r6).getLoadTag());
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxNativeAdLoaderImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=" + r5 + ", error=" + r6 + "), listener=" + MaxNativeAdLoaderImpl.b(this.a));
        L5:
            bc.a(MaxNativeAdLoaderImpl.b(this.a), r5, r6, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(final MaxAd r2) {
            AppLovinSdkUtils.runOnUiThread(new s(this, r2));
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String r1) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L5;
            MaxNativeAdLoaderImpl r1 = this.a;
            r1.logger.a(r1.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + r5 + "), listener=" + this.a.revenueListener);
        L5:
            bc.a(this.a.revenueListener, r5, true);
        }
    }

    public MaxNativeAdLoaderImpl(String r3, com.applovin.impl.sdk.k r4) {
        super(r3, MaxAdFormat.NATIVE, "MaxNativeAdLoader", r4);
        this.a = new c(this, null);
        this.d = com.applovin.impl.mediation.d.b.b;
        this.e = new Object();
        this.g = new HashMap();
        this.h = new HashSet();
        r4.h().a(this);
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, "Created new MaxNativeAdLoader (" + this + ")");
        return;
    }

    static /* synthetic */ c a(MaxNativeAdLoaderImpl r0) {
        return r0.a;
    }

    static /* synthetic */ MaxNativeAdView a(MaxNativeAdLoaderImpl r0, String r1) {
        return r0.a(r1);
    }

    private MaxNativeAdView a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        Object r0 = this.e;
        monitor-enter(r0);
        MaxNativeAdView r4 = (MaxNativeAdView) this.g.remove(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    }

    private void a(ee r2) {
        if (r2.n0().get() == true) goto L6;
        this.sdk.f().a(r2, this);
        return;
    }

    static /* synthetic */ void a(MaxNativeAdLoaderImpl r0, ee r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(MaxNativeAdLoaderImpl r0, MaxNativeAdView r1) {
        r0.a(r1);
    }

    static /* synthetic */ void a(MaxNativeAdLoaderImpl r0, MaxNativeAdView r1, ee r2, MaxNativeAd r3) {
        r0.a(r1, r2, r3);
    }

    private void a(MaxNativeAdView r3) {
        com.applovin.impl.mediation.ads.b r0 = r3.getAdViewTracker();
        if (r0 != null) goto L5;
        return;
    L5:
        if (x3.e() == false) goto L10;
        if (r3.isAttachedToWindow() == false) goto L14;
    L11:
        r0.c();
        return;
    L14:
        return;
    L10:
        if (r3.getParent() != null) goto L11;
    }

    private void a(MaxNativeAdView r3, ee r4, MaxNativeAd r5) {
        r4.a(r3);
        a(r4);
        b r0 = new b(this, r3, r4, r5);
        if (r5.shouldPrepareViewForInteractionOnMainThread() == false) goto L5;
        AppLovinSdkUtils.runOnUiThread(r0);
        return;
    L5:
        this.sdk.l0().a(new kn(this.sdk, "renderMaxNativeAd", r0), sm.b.c);
    }

    private void a(String r3, MaxNativeAdView r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        Object r0 = this.e;
        monitor-enter(r0);
        this.g.put(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ MaxNativeAdListener b(MaxNativeAdLoaderImpl r0) {
        return r0.f;
    }

    static /* synthetic */ String c(MaxNativeAdLoaderImpl r0) {
        return r0.b;
    }

    static /* synthetic */ String d(MaxNativeAdLoaderImpl r0) {
        return r0.c;
    }

    static /* synthetic */ Object e(MaxNativeAdLoaderImpl r0) {
        return r0.e;
    }

    static /* synthetic */ Set f(MaxNativeAdLoaderImpl r0) {
        return r0.h;
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void destroy() {
        this.f = null;
        this.sdk.h().b(this);
        Object r0 = this.e;
        monitor-enter(r0);
        this.g.clear();     // Catch: Throwable -> L8
        this.h.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        super.destroy();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void destroy(MaxAd r5) {
        if ((r5 instanceof ee) == false) goto L31;
        ee r0 = (ee) r5;
        if (r0.r0() == true) goto L7;
        Object r1 = this.e;
        monitor-enter(r1);
        this.h.remove(r0);     // Catch: Throwable -> L27
        monitor-exit(r1);     // Catch: Throwable -> L27
        MaxNativeAdView r2 = r0.l0();
        if (r2 == null) goto L21;
        com.applovin.impl.mediation.ads.b r3 = r2.getAdViewTracker();
        if (r3 == null) goto L21;
        if (r5.equals(r3.b()) == false) goto L21;
        r2.recycle();
    L21:
        MaxNativeAd r6 = r0.getNativeAd();
        if (r6 != null) goto L24;
    L26:
        this.sdk.f().a(r0);
        this.sdk.S().destroyAd(r0);
        this.sdk.M().c(this.adUnitId, r0.L());
        return;
    L24:
        if (r6.getAdViewTracker() == null) goto L26;
        r6.getAdViewTracker().a();
    L27:
        th = move-exception;
        throw th;
    L7:
        if (t.a() == false) goto L36;
        this.logger.a(this.tag, "Native ad (" + r0 + ") has already been destroyed");
        return;
    L36:
        return;
    L31:
        if (t.a() == false) goto L38;
        this.logger.a(this.tag, "Destroy failed on non-native ad(" + r5 + ")");
        return;
    }

    public String getPlacement() {
        return this.b;
    }

    public void handleNativeAdViewRendered(MaxAd r3) {
        MaxNativeAd r4 = ((ee) r3).getNativeAd();
        if (r4 == null) goto L5;
        com.applovin.impl.mediation.ads.b r5 = r4.getAdViewTracker();
        if (r5 == null) goto L11;
        r5.c();
        return;
    L11:
        if (t.a() == false) goto L17;
        this.logger.b(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
        return;
    L17:
        return;
    L5:
        if (t.a() == false) goto L16;
        this.logger.b(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
        return;
    }

    public void loadAd(@Nullable MaxNativeAdView r12) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Loading native ad for '" + this.adUnitId + "' into '" + r12 + "' and notifying " + this.a + "...");
    L5:
        Map<String, Object> r0 = this.extraParameters;
        if (r12 == null) goto L8;
        String r1 = "custom_ad_view";
    L9:
        r0.put("integration_type", r1);
        String r4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
        a(r4, r12);
        this.sdk.S().loadAd(this.adUnitId, r4, MaxAdFormat.NATIVE, this.d, this.localExtraParameters, this.extraParameters, com.applovin.impl.sdk.k.k(), this.a);
        return;
    L8:
        r1 = "no_ad_view";
        goto L9
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0138a
    public void onAdExpired(h8 r5) {
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, "Ad expired for ad unit id " + getAdUnitId());
    L6:
        if (t.a() == false) goto L8;
        this.logger.a(this.tag, "MaxNativeAdListener.onNativeAdExpired(nativeAd=" + r5 + "), listener=" + this.f);
    L8:
        bc.b(this.f, (ee) r5, true);
    }

    @Override // com.applovin.impl.v.b
    public void onCreativeIdGenerated(String r4, String r5) {
        Iterator r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        ee r1 = (ee) r0.next();
        if (r1.Q().equalsIgnoreCase(r4) == false) goto L4;
    L9:
        if (r1 == null) goto L18;
        r1.h(r5);
        bc.b(this.adReviewListener, r5, r1);
        Object r6 = this.e;
        monitor-enter(r6);
        this.h.remove(r1);     // Catch: Throwable -> L15
        monitor-exit(r6);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public void registerClickableViews(List<View> r5, ViewGroup r6, MaxAd r7) {
        ee r8 = (ee) r7;
        MaxNativeAd r0 = r8.getNativeAd();
        if (r0 == null) goto L5;
        r8.a(r6);
        this.sdk.v().d(r8);
        a(r8);
        r0.setClickableViews(r5);
        r0.setAdViewTracker(new com.applovin.impl.mediation.ads.b(r8, r6, this.a, this.sdk));
        a r9 = new a(this, r0, r5, r6);
        if (r0.shouldPrepareViewForInteractionOnMainThread() == false) goto L11;
        AppLovinSdkUtils.runOnUiThread(r9);
        return;
    L11:
        this.sdk.l0().a(new kn(this.sdk, "renderMaxNativeAd", r9), sm.b.c);
        return;
    L5:
        if (t.a() == false) goto L13;
        this.logger.b(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
        return;
    }

    public boolean render(MaxNativeAdView r5, MaxAd r6) {
        if ((r6 instanceof ee) == true) goto L7;
        String r7 = this.tag;
        String r8 = "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.";
    L5:
        t.h(r7, r8);
        return false;
    L7:
        if (r5 != null) goto L9;
        r7 = this.tag;
        r8 = "Failed to render native ad. `adView` to render cannot be null.";
        goto L5
    L9:
        ee r9 = (ee) r6;
        MaxNativeAd r0 = r9.getNativeAd();
        if (r0 != null) goto L16;
        if (t.a() == false) goto L14;
        this.logger.b(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
    L14:
        return false;
    L16:
        if (r0.isExpired() == true) goto L18;
    L20:
        a(r5, r9, r0);
        a(r5);
        return true;
    L18:
        if (((Boolean) this.sdk.a(qe.m7)).booleanValue() == true) goto L20;
        r7 = this.tag;
        r8 = "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`";
        goto L5
    }

    public void setCustomData(String r2) {
        zp.b(r2, this.tag);
        this.c = r2;
    }

    @Override // com.applovin.impl.mediation.ads.a
    public void setLocalExtraParameter(String r2, Object r3) {
        super.setLocalExtraParameter(r2, r3);
        if ("ad_request_type".equalsIgnoreCase(r2) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof com.applovin.impl.mediation.d.b) == false) goto L9;
        this.d = (com.applovin.impl.mediation.d.b) r3;
        return;
    }

    public void setNativeAdListener(MaxNativeAdListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting native ad listener: " + r5);
    L5:
        this.f = r5;
    }

    public void setPlacement(String r1) {
        this.b = r1;
    }

    @NonNull
    public String toString() {
        return "MaxNativeAdLoader{adUnitId='" + this.adUnitId + "', nativeAdListener=" + this.f + ", revenueListener=" + this.revenueListener + '}';
    }
}
