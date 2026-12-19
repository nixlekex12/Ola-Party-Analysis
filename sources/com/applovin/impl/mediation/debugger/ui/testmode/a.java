package com.applovin.impl.mediation.debugger.ui.testmode;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.fe;
import com.applovin.impl.ne;
import com.applovin.impl.o0;
import com.applovin.impl.p0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.xn;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ne implements MaxRewardedAdListener, MaxAdViewAdListener, AdControlButton.a, MaxAdRevenueListener, o0.a {
    private Map A;
    private fe a;
    private k b;
    private MaxAdView c;
    private MaxAdView d;
    private MaxInterstitialAd f;
    private MaxAppOpenAd g;
    private MaxRewardedInterstitialAd h;
    private MaxRewardedAd i;
    private MaxAd j;
    private MaxNativeAdLoader k;
    private List l;
    private String m;
    private AdControlButton n;
    private AdControlButton o;
    private AdControlButton p;
    private AdControlButton q;
    private AdControlButton r;
    private AdControlButton s;
    private AdControlButton t;
    private Button u;
    private Button v;
    private FrameLayout w;
    private FrameLayout x;
    private Switch y;
    private Switch z;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a$a, reason: collision with other inner class name */
    class C0130a extends MaxNativeAdListener {
        final /* synthetic */ a a;

        C0130a(a r1) {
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
        public void onNativeAdLoaded(MaxNativeAdView r3, MaxAd r4) {
            if (a.a(this.a) == null) goto L5;
            a.b(this.a).destroy(a.a(this.a));
        L5:
            a.a(this.a, r4);
            a.c(this.a).removeAllViews();
            a.c(this.a).addView(r3);
            this.a.onAdLoaded(r4);
        }
    }

    public a() {
    }

    private AdControlButton a(String r4) {
        if (r4.equals("test_mode_banner") == true) goto L34;
        if (r4.equals("test_mode_leader") == true) goto L34;
        if (r4.equals("test_mode_mrec") == false) goto L12;
        return this.o;
    L12:
        if (r4.equals("test_mode_interstitial") == false) goto L16;
        return this.p;
    L16:
        if (r4.equals("test_mode_app_open") == false) goto L20;
        return this.q;
    L20:
        if (r4.equals("test_mode_rewarded_interstitial") == false) goto L24;
        return this.r;
    L24:
        if (r4.equals(this.m) == false) goto L28;
        return this.s;
    L28:
        if (r4.equals("test_mode_native") == false) goto L32;
        return this.t;
    L32:
        throw new IllegalArgumentException("Invalid test mode ad unit identifier provided " + r4);
    L34:
        return this.n;
    }

    static /* synthetic */ MaxAd a(a r0) {
        return r0.j;
    }

    static /* synthetic */ MaxAd a(a r0, MaxAd r1) {
        r0.j = r1;
        return r1;
    }

    private void a() {
        boolean r0 = AppLovinSdkUtils.isTablet(this);
        FrameLayout r1 = (FrameLayout) findViewById(R.id.banner_ad_view_container);
        if (r0 == false) goto L5;
        MaxAdFormat r2 = MaxAdFormat.LEADER;
        ((TextView) findViewById(R.id.banner_label)).setText("Leader");
        String r3 = "test_mode_leader";
    L7:
        if (this.a.r().contains(r2) == false) goto L9;
        MaxAdView r4 = new MaxAdView(r3, r2, this.b.v0(), this);
        this.c = r4;
        r4.setExtraParameter("adaptive_banner", "false");
        this.c.setExtraParameter("disable_auto_retries", "true");
        this.c.setExtraParameter("disable_precache", "true");
        this.c.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        this.c.stopAutoRefresh();
        this.c.setListener(this);
        int r5 = AppLovinSdkUtils.dpToPx(this, r2.getSize().getWidth());
        int r6 = AppLovinSdkUtils.dpToPx(this, r2.getSize().getHeight());
        r1.addView(this.c, new FrameLayout.LayoutParams(r5, r6));
        AdControlButton r7 = (AdControlButton) findViewById(R.id.banner_control_button);
        this.n = r7;
        r7.setOnClickListener(this);
        this.n.setFormat(r2);
        return;
    L9:
        findViewById(R.id.banner_control_view).setVisibility(8);
        r1.setVisibility(8);
        return;
    L5:
        r2 = MaxAdFormat.BANNER;
        r3 = "test_mode_banner";
        goto L7
    }

    private /* synthetic */ void a(View r2) {
        this.w.setVisibility(0);
        this.x.setVisibility(8);
        this.u.setBackgroundColor(-1);
        this.v.setBackgroundColor(-3355444);
    }

    public static /* synthetic */ void a(a r0, View r1) {
        r0.c(r1);
    }

    private void a(MaxAdFormat r7) {
        MaxAdFormat r0 = MaxAdFormat.BANNER;
        boolean r1 = true;
        if (r0 == r7) goto L7;
        if (MaxAdFormat.LEADER == r7) goto L7;
    L9:
        boolean r3 = false;
    L10:
        MaxAdFormat r4 = MaxAdFormat.MREC;
        if (r4 == r7) goto L13;
    L15:
        r1 = false;
    L16:
        if (r3 == true) goto L20;
        if (r1 == true) goto L20;
        xn r2 = this.b.n0();
        String r5 = getTestModeNetwork(r7);
    L21:
        r2.a(r5);
        if (r0 != r7) goto L24;
    L44:
        this.c.loadAd();
        return;
    L24:
        if (MaxAdFormat.LEADER == r7) goto L44;
        if (r4 != r7) goto L30;
        this.d.loadAd();
        Button r8 = this.u;
    L28:
        r8.callOnClick();
        return;
    L30:
        if (MaxAdFormat.INTERSTITIAL != r7) goto L33;
        this.f.loadAd();
        return;
    L33:
        if (MaxAdFormat.APP_OPEN != r7) goto L36;
        this.g.loadAd();
        return;
    L36:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r7) goto L39;
        this.h.loadAd();
        return;
    L39:
        if (MaxAdFormat.REWARDED != r7) goto L42;
        this.i.loadAd();
        return;
    L42:
        if (MaxAdFormat.NATIVE != r7) goto L51;
        this.k.loadAd();
        r8 = this.v;
        goto L28
    L51:
        return;
    L20:
        r2 = this.b.n0();
        r5 = this.a.v();
        goto L21
    L13:
        if (this.z.isChecked() == false) goto L15;
    L7:
        if (this.y.isChecked() == false) goto L9;
        r3 = true;
        goto L10
    }

    static /* synthetic */ MaxNativeAdLoader b(a r0) {
        return r0.k;
    }

    private void b() {
        List r0 = this.a.r();
        MaxAdFormat r1 = MaxAdFormat.INTERSTITIAL;
        if (r0.contains(r1) == false) goto L5;
        MaxInterstitialAd r2 = new MaxInterstitialAd("test_mode_interstitial", this.b.v0(), this);
        this.f = r2;
        r2.setExtraParameter("disable_auto_retries", "true");
        this.f.setListener(this);
        AdControlButton r3 = (AdControlButton) findViewById(R.id.interstitial_control_button);
        this.p = r3;
        r3.setOnClickListener(this);
        this.p.setFormat(r1);
        return;
    L5:
        findViewById(R.id.interstitial_control_view).setVisibility(8);
    }

    private /* synthetic */ void b(View r2) {
        this.x.setVisibility(0);
        this.w.setVisibility(8);
        this.v.setBackgroundColor(-1);
        this.u.setBackgroundColor(-3355444);
    }

    public static /* synthetic */ void b(a r0, View r1) {
        r0.a(r1);
    }

    private void b(MaxAdFormat r2) {
        if (MaxAdFormat.INTERSTITIAL != r2) goto L6;
        this.f.showAd();
        return;
    L6:
        if (MaxAdFormat.APP_OPEN != r2) goto L9;
        this.g.showAd();
        return;
    L9:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r2) goto L12;
        this.h.showAd();
        return;
    L12:
        if (MaxAdFormat.REWARDED != r2) goto L18;
        this.i.showAd();
        return;
    }

    static /* synthetic */ FrameLayout c(a r0) {
        return r0.x;
    }

    private void c() {
        this.w = (FrameLayout) findViewById(R.id.mrec_ad_view_container);
        List r0 = this.a.r();
        MaxAdFormat r1 = MaxAdFormat.MREC;
        if (r0.contains(r1) == false) goto L5;
        MaxAdView r2 = new MaxAdView("test_mode_mrec", r1, this.b.v0(), this);
        this.d = r2;
        r2.setExtraParameter("disable_auto_retries", "true");
        this.d.setExtraParameter("disable_precache", "true");
        this.d.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        this.d.stopAutoRefresh();
        this.d.setListener(this);
        this.w.addView(this.d, new FrameLayout.LayoutParams(-1, -1));
        AdControlButton r3 = (AdControlButton) findViewById(R.id.mrec_control_button);
        this.o = r3;
        r3.setOnClickListener(this);
        this.o.setFormat(r1);
        return;
    L5:
        findViewById(R.id.mrec_control_view).setVisibility(8);
        this.w.setVisibility(8);
    }

    private /* synthetic */ void c(View r2) {
        this.c.removeAllViews();
        this.n.setControlState(AdControlButton.b.a);
    }

    public static /* synthetic */ void c(a r0, View r1) {
        r0.b(r1);
    }

    private void d() {
        this.x = (FrameLayout) findViewById(R.id.native_ad_view_container);
        if (this.a.G() == false) goto L5;
        MaxNativeAdLoader r0 = new MaxNativeAdLoader("test_mode_native", this.b.v0(), this);
        this.k = r0;
        r0.setExtraParameter("disable_auto_retries", "true");
        this.k.setNativeAdListener(new C0130a(this));
        this.k.setRevenueListener(this);
        AdControlButton r1 = (AdControlButton) findViewById(R.id.native_control_button);
        this.t = r1;
        r1.setOnClickListener(this);
        this.t.setFormat(MaxAdFormat.NATIVE);
        return;
    L5:
        findViewById(R.id.native_control_view).setVisibility(8);
        this.x.setVisibility(8);
    }

    private /* synthetic */ void d(View r2) {
        this.d.removeAllViews();
        this.o.setControlState(AdControlButton.b.a);
    }

    public static /* synthetic */ void d(a r0, View r1) {
        r0.d(r1);
    }

    private void e() {
        List r0 = this.a.r();
        MaxAdFormat r1 = MaxAdFormat.REWARDED;
        if (r0.contains(r1) == false) goto L5;
        String r2 = "test_mode_rewarded_" + this.a.m();
        this.m = r2;
        MaxRewardedAd r3 = MaxRewardedAd.getInstance(r2, this.b.v0(), this);
        this.i = r3;
        r3.setExtraParameter("disable_auto_retries", "true");
        this.i.setListener(this);
        AdControlButton r4 = (AdControlButton) findViewById(R.id.rewarded_control_button);
        this.s = r4;
        r4.setOnClickListener(this);
        this.s.setFormat(r1);
        return;
    L5:
        findViewById(R.id.rewarded_control_view).setVisibility(8);
    }

    @Override // com.applovin.impl.ne
    protected k getSdk() {
        return this.b;
    }

    public String getTestModeNetwork(MaxAdFormat r2) {
        if (this.a.w() == null) goto L9;
        if (this.a.w().containsKey(r2) == false) goto L9;
        return (String) this.a.w().get(r2);
    L9:
        return this.a.m();
    }

    public void initialize(fe r1) {
        this.a = r1;
        this.b = r1.o();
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
    public void onAdDisplayFailed(@NonNull MaxAd r4, @NonNull MaxError r5) {
        a(r4.getAdUnitId()).setControlState(AdControlButton.b.a);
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
        if (MaxAdFormat.BANNER != r4) goto L5;
    L25:
        MaxAdView r0 = this.c;
    L26:
        r0.setLocalExtraParameter("amazon_ad_error", r3);
    L27:
        a(r4);
        return;
    L5:
        if (MaxAdFormat.LEADER == r4) goto L25;
        if (MaxAdFormat.MREC != r4) goto L11;
        r0 = this.d;
        goto L26
    L11:
        if (MaxAdFormat.INTERSTITIAL != r4) goto L14;
        this.f.setLocalExtraParameter("amazon_ad_error", r3);
        goto L27
    L14:
        if (MaxAdFormat.APP_OPEN != r4) goto L17;
        this.g.setLocalExtraParameter("amazon_ad_error", r3);
        goto L27
    L17:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r4) goto L20;
        this.h.setLocalExtraParameter("amazon_ad_error", r3);
        goto L27
    L20:
        if (MaxAdFormat.REWARDED != r4) goto L23;
        this.i.setLocalExtraParameter("amazon_ad_error", r3);
        goto L27
    L23:
        if (MaxAdFormat.NATIVE != r4) goto L27;
        this.k.setLocalExtraParameter("amazon_ad_error", r3);
        goto L27
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(@NonNull String r2, @NonNull MaxError r3) {
        AdControlButton r4 = a(r2);
        r4.setControlState(AdControlButton.b.a);
        zp.a(r3, r4.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(@NonNull MaxAd r3) {
        AdControlButton r0 = a(r3.getAdUnitId());
        if (r3.getFormat().isAdViewAd() == false) goto L5;
    L8:
        AdControlButton.b r4 = AdControlButton.b.a;
    L9:
        r0.setControlState(r4);
        return;
    L5:
        if (r3.getFormat().equals(MaxAdFormat.NATIVE) == true) goto L8;
        r4 = AdControlButton.b.c;
        goto L9
    }

    @Override // com.applovin.impl.o0.a
    public void onAdResponseLoaded(DTBAdResponse r3, MaxAdFormat r4) {
        if (MaxAdFormat.BANNER != r4) goto L5;
    L25:
        MaxAdView r0 = this.c;
    L26:
        r0.setLocalExtraParameter("amazon_ad_response", r3);
    L27:
        a(r4);
        return;
    L5:
        if (MaxAdFormat.LEADER == r4) goto L25;
        if (MaxAdFormat.MREC != r4) goto L11;
        r0 = this.d;
        goto L26
    L11:
        if (MaxAdFormat.INTERSTITIAL != r4) goto L14;
        this.f.setLocalExtraParameter("amazon_ad_response", r3);
        goto L27
    L14:
        if (MaxAdFormat.APP_OPEN != r4) goto L17;
        this.g.setLocalExtraParameter("amazon_ad_response", r3);
        goto L27
    L17:
        if (MaxAdFormat.REWARDED_INTERSTITIAL != r4) goto L20;
        this.h.setLocalExtraParameter("amazon_ad_response", r3);
        goto L27
    L20:
        if (MaxAdFormat.REWARDED != r4) goto L23;
        this.i.setLocalExtraParameter("amazon_ad_response", r3);
        goto L27
    L23:
        if (MaxAdFormat.NATIVE != r4) goto L27;
        this.k.setLocalExtraParameter("amazon_ad_response", r3);
        goto L27
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(@NonNull MaxAd r2) {
        zp.a("onAdRevenuePaid", r2, this);
    }

    @Override // com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton.a
    public void onClick(AdControlButton r5) {
        MaxAdFormat r0 = r5.getFormat();
        AdControlButton.b r1 = AdControlButton.b.a;
        if (r1 != r5.getControlState()) goto L11;
        r5.setControlState(AdControlButton.b.b);
        Map r6 = this.A;
        if (r6 != null) goto L7;
    L9:
        a(r0);
        return;
    L7:
        if (r6.get(r0) == null) goto L9;
        ((o0) this.A.get(r0)).a();
        return;
    L11:
        if (AdControlButton.b.c != r5.getControlState()) goto L16;
        r5.setControlState(r1);
        b(r0);
        return;
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r5) {
        super.onCreate(r5);
        if (this.a != null) goto L6;
        t.h("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
        return;
    L6:
        setContentView(R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.a.g() + " Test Ads");
        this.l = this.b.n0().b();
        a();
        c();
        b();
        e();
        d();
        findViewById(R.id.rewarded_interstitial_control_view).setVisibility(8);
        findViewById(R.id.app_open_ad_control_view).setVisibility(8);
        this.u = (Button) findViewById(R.id.show_mrec_button);
        this.v = (Button) findViewById(R.id.show_native_button);
        if (this.a.G() == true) goto L9;
    L12:
        this.u.setVisibility(8);
        this.v.setVisibility(8);
    L13:
        this.y = (Switch) findViewById(R.id.native_banner_switch);
        this.z = (Switch) findViewById(R.id.native_mrec_switch);
        if (this.a.H() == false) goto L16;
        this.y.setOnClickListener(new d(this));
        this.z.setOnClickListener(new e(this));
    L18:
        if (StringUtils.isValidString(this.a.e()) == false) goto L34;
        if (this.a.d() == null) goto L34;
        if (this.a.d().size() <= 0) goto L34;
        AdRegistration.getInstance(this.a.e(), this);
        AdRegistration.enableTesting(true);
        AdRegistration.enableLogging(true);
        HashMap r6 = new HashMap(this.a.d().size());
        Iterator r0 = this.a.d().keySet().iterator();
    L25:
        if (r0.hasNext() == false) goto L27;
        MaxAdFormat r1 = (MaxAdFormat) r0.next();
        r6.put(r1, new o0((p0) this.a.d().get(r1), r1, this));
        goto L25
    L27:
        this.A = r6;
    L34:
        setRequestedOrientation(7);     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        t.c("AppLovinSdk", "Failed to set portrait orientation", th);
        return;
    L16:
        this.y.setVisibility(8);
        this.z.setVisibility(8);
        goto L18
    L9:
        if (this.a.r().contains(MaxAdFormat.MREC) == false) goto L12;
        this.x.setVisibility(8);
        this.u.setBackgroundColor(-1);
        this.v.setBackgroundColor(-3355444);
        this.u.setOnClickListener(new b(this));
        this.v.setOnClickListener(new c(this));
        goto L13
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.b.n0().a(this.l);
        MaxAdView r0 = this.c;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        MaxAdView r1 = this.d;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        MaxInterstitialAd r2 = this.f;
        if (r2 == null) goto L11;
        r2.destroy();
    L11:
        MaxRewardedAd r3 = this.i;
        if (r3 == null) goto L14;
        r3.destroy();
    L14:
        MaxNativeAdLoader r4 = this.k;
        if (r4 == null) goto L20;
        MaxAd r5 = this.j;
        if (r5 == null) goto L21;
        r4.destroy(r5);
        return;
    L21:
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
