package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.ee;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.uc;
import com.applovin.impl.zc;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdPlacer implements zc.a {
    private AppLovinSdkUtils.Size a;
    private MaxNativeAdViewBinder b;
    private final uc c;
    private final zc d;
    private Listener e;
    protected final t logger;
    protected final k sdk;

    public interface Listener {
        void onAdClicked(MaxAd r1);

        void onAdLoaded(int r1);

        void onAdRemoved(int r1);

        void onAdRevenuePaid(MaxAd r1);
    }

    public MaxAdPlacer(MaxAdPlacerSettings r2, Context r3) {
        this(r2, AppLovinSdk.getInstance(r3), r3);
    }

    public MaxAdPlacer(MaxAdPlacerSettings r2, AppLovinSdk r3, Context r4) {
        this.a = AppLovinSdkUtils.Size.ZERO;
        k r5 = r3.a();
        this.sdk = r5;
        t r6 = r5.L();
        this.logger = r6;
        this.c = new uc(r2);
        this.d = new zc(r2, r4, this);
        if (t.a() == false) goto L6;
        r6.a("MaxAdPlacer", "Initializing ad placer with settings: " + r2);
        return;
    }

    private void a() {
    L3:
        if (this.d.d() == false) goto L12;
        int r0 = this.c.c();
        if (r0 == (-1)) goto L19;
        if (t.a() == false) goto L9;
        this.logger.a("MaxAdPlacer", "Placing ad at position: " + r0);
    L9:
        this.c.a(this.d.b(), r0);
        Listener r1 = this.e;
        if (r1 == null) goto L3;
        r1.onAdLoaded(r0);
        goto L3
    L19:
        return;
    }

    private /* synthetic */ void a(int r4) {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Removing item at position: " + r4);
    L5:
        this.c.i(r4);
    }

    private /* synthetic */ void a(int r4, Collection r5) {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Clearing trailing ads after position " + r4);
    L5:
        this.c.a(r5);
    }

    public static /* synthetic */ void a(MaxAdPlacer r0, int r1) {
        r0.a(r1);
    }

    private void a(Collection r4, Runnable r5) {
        Iterator r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        this.d.a(this.c.a(((Integer) r0.next()).intValue()));
        goto L4
    L6:
        r5.run();
        if (r4.isEmpty() == false) goto L9;
        return;
    L9:
        if (t.a() == false) goto L12;
        this.logger.a("MaxAdPlacer", "Removed " + r4.size() + " ads from stream: " + r4);
    L12:
        if (this.e == null) goto L20;
        Iterator r6 = r4.iterator();
    L15:
        if (r6.hasNext() == false) goto L21;
        this.e.onAdRemoved(((Integer) r6.next()).intValue());
        goto L15
    L21:
        return;
    }

    private /* synthetic */ void b() {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Clearing all cached ads");
    L5:
        this.c.a();
        this.d.a();
    }

    public static /* synthetic */ void b(MaxAdPlacer r0) {
        r0.b();
    }

    public static /* synthetic */ void c(MaxAdPlacer r0, int r1, Collection r2) {
        r0.a(r1, r2);
    }

    public void clearAds() {
        a(this.c.b(), new c(this));
    }

    public Collection<Integer> clearTrailingAds(final int r3) {
        final Collection<Integer> r0 = this.c.e(r3);
        if (r0.isEmpty() == true) goto L5;
        a(r0, new a(this, r3, r0));
    L5:
        return r0;
    }

    public void destroy() {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Destroying ad placer");
    L5:
        clearAds();
        this.d.c();
    }

    public long getAdItemId(int r3) {
        if (isFilledPosition(r3) == true) goto L5;
        return 0;
    L5:
        return -System.identityHashCode(this.c.a(r3));
    }

    public AppLovinSdkUtils.Size getAdSize(int r5, int r6) {
        if (isFilledPosition(r5) == false) goto L33;
        AppLovinSdkUtils.Size r0 = this.a;
        if (r0 == AppLovinSdkUtils.Size.ZERO) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L10;
        int r2 = r0.getWidth();
    L11:
        int r7 = Math.min(r2, r6);
        ee r8 = (ee) this.c.a(r5);
        if ("small_template_1".equalsIgnoreCase(r8.o0()) == false) goto L19;
        if (r1 == false) goto L15;
        int r9 = this.a.getHeight();
    L17:
        return new AppLovinSdkUtils.Size(r7, r9);
    L15:
        r9 = 120;
        goto L17
    L19:
        if ("medium_template_1".equalsIgnoreCase(r8.o0()) == false) goto L25;
        if (r1 == false) goto L22;
        double r3 = ((double) this.a.getWidth()) / ((double) this.a.getHeight());
    L24:
        return new AppLovinSdkUtils.Size(r7, (int) (((double) r7) / r3));
    L22:
        r3 = 1.2d;
        goto L24
    L25:
        if (r1 == false) goto L29;
        return this.a;
    L29:
        if (r8.l0() == null) goto L33;
        View r10 = r8.l0().getMainView();
        return new AppLovinSdkUtils.Size(r10.getMeasuredWidth(), r10.getMeasuredHeight());
    L10:
        r2 = 360;
        goto L11
    L7:
        r1 = false;
    L33:
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int r2) {
        return this.c.b(r2);
    }

    public int getAdjustedPosition(int r2) {
        return this.c.c(r2);
    }

    public int getOriginalPosition(int r2) {
        return this.c.d(r2);
    }

    public void insertItem(int r4) {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Inserting item at position: " + r4);
    L5:
        this.c.f(r4);
    }

    public boolean isAdPosition(int r2) {
        return this.c.g(r2);
    }

    public boolean isFilledPosition(int r2) {
        return this.c.h(r2);
    }

    public void loadAds() {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Loading ads");
    L5:
        this.d.e();
    }

    public void moveItem(int r2, int r3) {
        this.c.b(r2, r3);
    }

    @Override // com.applovin.impl.zc.a
    public void onAdRevenuePaid(MaxAd r2) {
        Listener r0 = this.e;
        if (r0 == null) goto L6;
        r0.onAdRevenuePaid(r2);
        return;
    }

    @Override // com.applovin.impl.zc.a
    public void onNativeAdClicked(MaxAd r2) {
        Listener r0 = this.e;
        if (r0 == null) goto L6;
        r0.onAdClicked(r2);
        return;
    }

    @Override // com.applovin.impl.zc.a
    public void onNativeAdLoadFailed(String r3, MaxError r4) {
        if (t.a() == false) goto L6;
        this.logger.b("MaxAdPlacer", "Native ad failed to load: " + r4);
        return;
    }

    @Override // com.applovin.impl.zc.a
    public void onNativeAdLoaded() {
        if (t.a() == false) goto L5;
        this.logger.a("MaxAdPlacer", "Native ad enqueued");
    L5:
        a();
    }

    public void removeItem(final int r3) {
        if (isFilledPosition(r3) == false) goto L5;
        List r0 = Collections.singletonList(Integer.valueOf(r3));
    L6:
        a(r0, new b(this, r3));
        return;
    L5:
        r0 = Collections.emptyList();
        goto L6
    }

    public void renderAd(int r7, ViewGroup r8) {
        MaxAd r0 = this.c.a(r7);
        if (r0 == null) goto L5;
        MaxNativeAdView r2 = ((ee) r0).l0();
        if (r2 == null) goto L15;
        if (t.a() == false) goto L24;
        t r1 = this.logger;
        StringBuilder r3 = new StringBuilder();
        String r4 = "Using pre-rendered ad at position: ";
    L13:
        r3.append(r4);
        r3.append(r7);
        r1.a("MaxAdPlacer", r3.toString());
    L24:
        int r9 = r8.getChildCount();
    L25:
        if (r9 < 0) goto L31;
        if ((r8.getChildAt(r9) instanceof MaxNativeAdView) == false) goto L29;
        r8.removeViewAt(r9);
    L29:
        r9 = r9 - 1;
        goto L25
    L31:
        if (r2.getParent() == null) goto L33;
        ((ViewGroup) r2.getParent()).removeView(r2);
    L33:
        r8.addView(r2, -1, -1);
        return;
    L15:
        if (this.b == null) goto L36;
        r2 = new MaxNativeAdView(this.b, r8.getContext());
        if (this.d.a(r2, r0) == false) goto L22;
        if (t.a() == false) goto L24;
        r1 = this.logger;
        r3 = new StringBuilder();
        r4 = "Rendered ad at position: ";
        goto L13
    L22:
        if (t.a() == false) goto L24;
        this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + r7);
        goto L24
    L36:
        if (t.a() == false) goto L43;
        this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + r7 + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
        return;
    L43:
        return;
    L5:
        if (t.a() == false) goto L42;
        this.logger.a("MaxAdPlacer", "An ad is not available for position: " + r7);
        return;
    }

    public void setAdSize(int r2, int r3) {
        this.a = new AppLovinSdkUtils.Size(r2, r3);
    }

    public void setListener(Listener r1) {
        this.e = r1;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder r1) {
        this.b = r1;
    }

    public void updateFillablePositions(int r2, int r3) {
        this.c.c(r2, r3);
        if (r2 == (-1)) goto L7;
        if (r3 == (-1)) goto L8;
        a();
        return;
    L8:
        return;
    }
}
