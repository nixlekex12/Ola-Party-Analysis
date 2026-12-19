package com.applovin.impl;

import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.ads.MaxRewardedInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends ne implements AdControlButton.a, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, o0.a {
    private com.applovin.impl.sdk.k a;
    private z b;
    private kr c;
    private y d;
    private MaxAdView f;
    private MaxInterstitialAd g;
    private MaxAppOpenAd h;
    private MaxRewardedInterstitialAd i;
    private MaxRewardedAd j;
    private MaxNativeAdView k;
    private MaxNativeAdLoader l;
    private MaxAd m;
    private d0 n;
    private List o;
    private ListView p;
    private View q;
    private AdControlButton r;
    private TextView s;
    private o0 t;

    class a extends MaxNativeAdListener {
        final /* synthetic */ x a;

        a(x r1) {
            this.a = r1;
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd r2) {
            this.a.onAdClicked(r2);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String r2, MaxError r3) {
            this.a.onAdLoadFailed(r2, r3);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView r4, MaxAd r5) {
            if (x.a(this.a) == null) goto L5;
            x.b(this.a).destroy(x.a(this.a));
        L5:
            x.a(this.a, r5);
            if (r4 == null) goto L8;
            x.a(this.a, r4);
        L9:
            this.a.onAdLoaded(r5);
            return;
        L8:
            x r6 = this.a;
            x.d(this.a);
            x.a(r6, new MaxNativeAdView("medium_template_1", com.applovin.impl.sdk.k.k()));
            x.b(this.a).render(x.c(this.a), r5);
            goto L9
        }
    }

    public x() {
    }

    static /* synthetic */ MaxAd a(x r0) {
        return r0.m;
    }

    static /* synthetic */ MaxAd a(x r0, MaxAd r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ MaxNativeAdView a(x r0, MaxNativeAdView r1) {
        r0.k = r1;
        return r1;
    }

    private String a() {
        if (this.a.n0().c() == false) goto L7;
        return "Not supported while Test Mode is enabled";
    L7:
        if (this.d.j() == this.b.f()) goto L10;
        return "This waterfall is not targeted for the current device";
    L10:
        return "Tap to load an ad";
    }

    private /* synthetic */ void a(DialogInterface r1) {
        this.n = null;
    }

    private void a(ViewGroup r2, AppLovinSdkUtils.Size r3) {
        if (this.n == null) goto L5;
        return;
    L5:
        d0 r0 = new d0(r2, r3, this);
        this.n = r0;
        r0.setOnDismissListener(new k90(this));
        this.n.show();
    }

    private /* synthetic */ void a(final com.applovin.impl.sdk.k r2, final z r3, final a0 r4, hb r5, final yb r6) {
        if ((r6 instanceof y.b) == false) goto L6;
        r.a(this, MaxDebuggerAdUnitDetailActivity.class, r2.e(), new m90(r6, r3, r4, r2));
        return;
    }

    private static /* synthetic */ void a(yb r0, z r1, a0 r2, com.applovin.impl.sdk.k r3, MaxDebuggerAdUnitDetailActivity r4) {
        r4.initialize(r1, r2, ((y.b) r0).v(), r3);
    }

    private void a(MaxAdFormat r3) {
        if (this.c == null) goto L6;
        this.a.n0().a(this.c.b().b());
    L6:
        if (r3.isAdViewAd() == false) goto L9;
        this.f.setPlacement("[Mediation Debugger Live Ad]");
        this.f.loadAd();
        return;
    L9:
        if (MaxAdFormat.INTERSTITIAL != this.b.a()) goto L12;
        this.g.loadAd();
        return;
    L12:
        if (MaxAdFormat.APP_OPEN != this.b.a()) goto L15;
        this.h.loadAd();
        return;
    L15:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != this.b.a()) goto L18;
        this.i.loadAd();
        return;
    L18:
        if (MaxAdFormat.REWARDED != this.b.a()) goto L21;
        this.j.loadAd();
        return;
    L21:
        if (MaxAdFormat.NATIVE != this.b.a()) goto L23;
        this.l.setPlacement("[Mediation Debugger Live Ad]");
        this.l.loadAd();
        return;
    L23:
        zp.a("Live ads currently unavailable for ad format", this);
    }

    static /* synthetic */ MaxNativeAdLoader b(x r0) {
        return r0.l;
    }

    private void b() {
        String r0 = this.b.c();
        if (this.b.a().isAdViewAd() == false) goto L6;
        MaxAdView r1 = new MaxAdView(r0, this.b.a(), this.a.v0(), this);
        this.f = r1;
        r1.setExtraParameter("adaptive_banner", "false");
        this.f.setExtraParameter("disable_auto_retries", "true");
        this.f.setExtraParameter("disable_precache", "true");
        this.f.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        this.f.stopAutoRefresh();
        this.f.setListener(this);
        return;
    L6:
        if (MaxAdFormat.INTERSTITIAL != this.b.a()) goto L9;
        MaxInterstitialAd r2 = new MaxInterstitialAd(r0, this.a.v0(), this);
        this.g = r2;
        r2.setExtraParameter("disable_auto_retries", "true");
        this.g.setListener(this);
        return;
    L9:
        if (MaxAdFormat.APP_OPEN != this.b.a()) goto L12;
        MaxAppOpenAd r3 = new MaxAppOpenAd(r0, this.a.v0());
        this.h = r3;
        r3.setExtraParameter("disable_auto_retries", "true");
        this.h.setListener(this);
        return;
    L12:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != this.b.a()) goto L15;
        MaxRewardedInterstitialAd r4 = new MaxRewardedInterstitialAd(r0, this.a.v0(), this);
        this.i = r4;
        r4.setExtraParameter("disable_auto_retries", "true");
        this.i.setListener(this);
        return;
    L15:
        if (MaxAdFormat.REWARDED != this.b.a()) goto L18;
        MaxRewardedAd r5 = MaxRewardedAd.getInstance(r0, this.a.v0(), this);
        this.j = r5;
        r5.setExtraParameter("disable_auto_retries", "true");
        this.j.setListener(this);
        return;
    L18:
        if (MaxAdFormat.NATIVE != this.b.a()) goto L26;
        MaxNativeAdLoader r6 = new MaxNativeAdLoader(r0, this.a.v0(), this);
        this.l = r6;
        r6.setExtraParameter("disable_auto_retries", "true");
        this.l.setNativeAdListener(new a(this));
        this.l.setRevenueListener(this);
        return;
    }

    public static /* synthetic */ void b(yb r0, z r1, a0 r2, com.applovin.impl.sdk.k r3, MaxDebuggerAdUnitDetailActivity r4) {
        a(r0, r1, r2, r3, r4);
    }

    private void b(MaxAdFormat r3) {
        if (r3.isAdViewAd() == false) goto L6;
        a(this.f, r3.getSize());
        return;
    L6:
        if (MaxAdFormat.INTERSTITIAL != this.b.a()) goto L9;
        this.g.showAd("[Mediation Debugger Live Ad]");
        return;
    L9:
        if (MaxAdFormat.APP_OPEN != this.b.a()) goto L12;
        this.h.showAd("[Mediation Debugger Live Ad]");
        return;
    L12:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != this.b.a()) goto L15;
        this.i.showAd("[Mediation Debugger Live Ad]");
        return;
    L15:
        if (MaxAdFormat.REWARDED != this.b.a()) goto L18;
        this.j.showAd("[Mediation Debugger Live Ad]");
        return;
    L18:
        if (MaxAdFormat.NATIVE != this.b.a()) goto L26;
        a(this.k, MaxAdFormat.MREC.getSize());
        return;
    }

    static /* synthetic */ MaxNativeAdView c(x r0) {
        return r0.k;
    }

    public static /* synthetic */ void c(x r0, com.applovin.impl.sdk.k r1, z r2, a0 r3, hb r4, yb r5) {
        r0.a(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ com.applovin.impl.sdk.k d(x r0) {
        return r0.a;
    }

    public static /* synthetic */ void d(x r0, DialogInterface r1) {
        r0.a(r1);
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(final z r3, @Nullable final a0 r4, @Nullable kr r5, final com.applovin.impl.sdk.k r6) {
        this.a = r6;
        this.b = r3;
        this.c = r5;
        this.o = r6.n0().b();
        y r0 = new y(r3, r4, r5, this);
        this.d = r0;
        r0.a(new l90(this, r6, r3, r4));
        b();
        if (r3.f().f() == false) goto L13;
        if (r5 != null) goto L6;
    L7:
        List r7 = r6.P().a(r3.c());
        if (r7 != null) goto L10;
        return;
    L10:
        if (r7.isEmpty() == true) goto L16;
        this.t = new o0(r7, r3.a(), this);
        return;
    L16:
        return;
    L6:
        if (r5.b().d().A() == true) goto L7;
        return;
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(@NonNull MaxAd r2) {
        zp.a("onAdClicked", r2, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(@NonNull MaxAd r2) {
        zp.a("onAdCollapsed", r2, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd r4, MaxError r5) {
        this.r.setControlState(AdControlButton.b.a);
        this.s.setText("");
        zp.a("Failed to display " + r4.getFormat().getDisplayName(), "MAX Error\nCode: " + r5.getCode() + "\nMessage: " + r5.getMessage() + "\n\n" + r4.getNetworkName() + " Display Error\nCode: " + r5.getMediatedNetworkErrorCode() + "\nMessage: " + r5.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(@NonNull MaxAd r2) {
        zp.a("onAdDisplayed", r2, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(@NonNull MaxAd r2) {
        zp.a("onAdExpanded", r2, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(@NonNull MaxAd r2) {
        zp.a("onAdHidden", r2, this);
    }

    @Override // com.applovin.impl.o0.a
    public void onAdLoadFailed(AdError r3, MaxAdFormat r4) {
        if (r4.isAdViewAd() == false) goto L6;
        this.f.setLocalExtraParameter("amazon_ad_error", r3);
    L20:
        a(r4);
        return;
    L6:
        if (MaxAdFormat.INTERSTITIAL != r4) goto L9;
        this.g.setLocalExtraParameter("amazon_ad_error", r3);
        goto L20
    L9:
        if (MaxAdFormat.APP_OPEN != r4) goto L12;
        this.h.setLocalExtraParameter("amazon_ad_error", r3);
        goto L20
    L12:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r4) goto L15;
        this.i.setLocalExtraParameter("amazon_ad_error", r3);
        goto L20
    L15:
        if (MaxAdFormat.REWARDED != r4) goto L18;
        this.j.setLocalExtraParameter("amazon_ad_error", r3);
        goto L20
    L18:
        if (MaxAdFormat.NATIVE != r4) goto L20;
        this.l.setLocalExtraParameter("amazon_ad_error", r3);
        goto L20
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(@NonNull String r3, @NonNull MaxError r4) {
        this.r.setControlState(AdControlButton.b.a);
        this.s.setText("");
        if (204 != r4.getCode()) goto L5;
        zp.a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", this);
        return;
    L5:
        zp.a("", "Failed to load with error code: " + r4.getCode(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(@NonNull MaxAd r4) {
        this.s.setText(r4.getNetworkName() + " ad loaded");
        this.r.setControlState(AdControlButton.b.c);
        if (r4.getFormat().isAdViewAd() == false) goto L6;
        a(this.f, r4.getFormat().getSize());
        return;
    L6:
        if (MaxAdFormat.NATIVE != this.b.a()) goto L10;
        a(this.k, MaxAdFormat.MREC.getSize());
        return;
    }

    @Override // com.applovin.impl.o0.a
    public void onAdResponseLoaded(DTBAdResponse r3, MaxAdFormat r4) {
        if (r4.isAdViewAd() == false) goto L6;
        this.f.setLocalExtraParameter("amazon_ad_response", r3);
    L20:
        a(r4);
        return;
    L6:
        if (MaxAdFormat.INTERSTITIAL != r4) goto L9;
        this.g.setLocalExtraParameter("amazon_ad_response", r3);
        goto L20
    L9:
        if (MaxAdFormat.APP_OPEN != r4) goto L12;
        this.h.setLocalExtraParameter("amazon_ad_response", r3);
        goto L20
    L12:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r4) goto L15;
        this.i.setLocalExtraParameter("amazon_ad_response", r3);
        goto L20
    L15:
        if (MaxAdFormat.REWARDED != r4) goto L18;
        this.j.setLocalExtraParameter("amazon_ad_response", r3);
        goto L20
    L18:
        if (MaxAdFormat.NATIVE != r4) goto L20;
        this.l.setLocalExtraParameter("amazon_ad_response", r3);
        goto L20
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(@NonNull MaxAd r2) {
        zp.a("onAdRevenuePaid", r2, this);
    }

    @Override // com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton.a
    public void onClick(AdControlButton r5) {
        if (this.a.n0().c() == false) goto L8;
        String r6 = "Ad loads are not supported while Test Mode is enabled. Please restart the app.";
    L5:
        zp.a("Not Supported", r6, this);
        return;
    L8:
        if (this.d.j() == this.b.f()) goto L10;
        r6 = "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.";
        goto L5
    L10:
        MaxAdFormat r0 = this.b.a();
        AdControlButton.b r1 = AdControlButton.b.a;
        if (r1 != r5.getControlState()) goto L17;
        r5.setControlState(AdControlButton.b.b);
        o0 r7 = this.t;
        if (r7 == null) goto L15;
        r7.a();
        return;
    L15:
        a(r0);
        return;
    L17:
        if (AdControlButton.b.c == r5.getControlState()) goto L19;
        return;
    L19:
        if (r0.isAdViewAd() == false) goto L21;
    L23:
        b(r0);
        return;
    L21:
        if (r0 == MaxAdFormat.NATIVE) goto L23;
        r5.setControlState(r1);
        goto L23
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r9) {
        super.onCreate(r9);
        setContentView(R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.d.k());
        this.p = (ListView) findViewById(R.id.listView);
        this.q = findViewById(R.id.ad_presenter_view);
        this.r = (AdControlButton) findViewById(R.id.ad_control_button);
        this.s = (TextView) findViewById(R.id.status_textview);
        this.p.setAdapter(this.d);
        this.s.setText(a());
        this.s.setTypeface(Typeface.DEFAULT_BOLD);
        this.r.setOnClickListener(this);
        ShapeDrawable r10 = new ShapeDrawable();
        r10.setPadding(0, 10, 0, 0);
        r10.getPaint().setColor(-1);
        r10.getPaint().setShadowLayer(10, 0.0f, -10, 855638016);
        r10.setShape(new RectShape());
        LayerDrawable r1 = new LayerDrawable(new Drawable[]{r10});
        r1.setLayerInset(0, 0, 10, 0, 0);
        this.q.setBackground(r1);
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.c == null) goto L5;
        this.a.n0().a(this.o);
    L5:
        MaxAdView r0 = this.f;
        if (r0 == null) goto L8;
        r0.destroy();
    L8:
        MaxInterstitialAd r1 = this.g;
        if (r1 == null) goto L11;
        r1.destroy();
    L11:
        MaxAppOpenAd r2 = this.h;
        if (r2 == null) goto L14;
        r2.destroy();
    L14:
        MaxRewardedInterstitialAd r3 = this.i;
        if (r3 == null) goto L17;
        r3.destroy();
    L17:
        MaxRewardedAd r4 = this.j;
        if (r4 == null) goto L20;
        r4.destroy();
    L20:
        MaxNativeAdLoader r5 = this.l;
        if (r5 == null) goto L26;
        MaxAd r6 = this.m;
        if (r6 == null) goto L27;
        r5.destroy(r6);
        return;
    L27:
        return;
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoCompleted(@NonNull MaxAd r2) {
        zp.a("onRewardedVideoCompleted", r2, this);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoStarted(@NonNull MaxAd r2) {
        zp.a("onRewardedVideoStarted", r2, this);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(@NonNull MaxAd r1, @NonNull MaxReward r2) {
        zp.a("onUserRewarded", r1, this);
    }
}
