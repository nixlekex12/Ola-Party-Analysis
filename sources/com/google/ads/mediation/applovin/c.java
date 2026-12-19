package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class c implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
    private static final String k = "c";
    private b a;
    private AppLovinSdk b;
    private Context c;
    private String d;
    private final AppLovinInitializer f;
    private final com.google.ads.mediation.applovin.a g;
    private final MediationBannerAdConfiguration h;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> i;
    private MediationBannerAdCallback j;

    class a implements AppLovinInitializer.b {
        final /* synthetic */ Bundle a;
        final /* synthetic */ AppLovinAdSize b;
        final /* synthetic */ c c;

        a(c r1, Bundle r2, AppLovinAdSize r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.b
        public void onInitializeSuccess(@NonNull String r5) {
            c r6 = this.c;
            c.b(r6, c.d(r6).e(this.a, c.c(this.c)));
            c.f(this.c, AppLovinUtils.retrieveZoneId(this.a));
            c r7 = this.c;
            c.h(r7, c.i(r7).a(c.a(this.c), this.b, c.c(this.c)));
            c.g(this.c).e(this.c);
            c.g(this.c).d(this.c);
            c.g(this.c).f(this.c);
            if (TextUtils.isEmpty(c.e(this.c)) == true) goto L5;
            c.a(this.c).getAdService().loadNextAdForZoneId(c.e(this.c), this.c);
            return;
        L5:
            c.a(this.c).getAdService().loadNextAd(this.b, this.c);
        }
    }

    static {
    }

    private c(@NonNull MediationBannerAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull com.google.ads.mediation.applovin.a r4) {
        this.h = r1;
        this.i = r2;
        this.f = r3;
        this.g = r4;
    }

    static /* synthetic */ AppLovinSdk a(c r0) {
        return r0.b;
    }

    static /* synthetic */ AppLovinSdk b(c r0, AppLovinSdk r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ Context c(c r0) {
        return r0.c;
    }

    static /* synthetic */ AppLovinInitializer d(c r0) {
        return r0.f;
    }

    static /* synthetic */ String e(c r0) {
        return r0.d;
    }

    static /* synthetic */ String f(c r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ b g(c r0) {
        return r0.a;
    }

    static /* synthetic */ b h(c r0, b r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.applovin.a i(c r0) {
        return r0.g;
    }

    public static c k(@NonNull MediationBannerAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull com.google.ads.mediation.applovin.a r4) {
        return new c(r1, r2, r3, r4);
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd r1) {
        MediationBannerAdCallback r2 = this.j;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adClosedFullscreen(AppLovinAd r1, AppLovinAdView r2) {
        MediationBannerAdCallback r3 = this.j;
        if (r3 == null) goto L6;
        r3.onAdClosed();
        return;
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd r1) {
        MediationBannerAdCallback r2 = this.j;
        if (r2 == null) goto L6;
        r2.onAdOpened();
        return;
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adFailedToDisplay(AppLovinAd r2, AppLovinAdView r3, AppLovinAdViewDisplayErrorCode r4) {
        Log.w(k, "Banner failed to display: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd r1) {
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adLeftApplication(AppLovinAd r1, AppLovinAdView r2) {
        MediationBannerAdCallback r3 = this.j;
        if (r3 == null) goto L6;
        r3.onAdLeftApplication();
        return;
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adOpenedFullscreen(AppLovinAd r1, AppLovinAdView r2) {
        MediationBannerAdCallback r3 = this.j;
        if (r3 == null) goto L6;
        r3.onAdOpened();
        return;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r2) {
        this.a.c(r2);
        this.j = this.i.onSuccess(this);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r5) {
        AdError r0 = AppLovinUtils.getAdError(r5);
        Log.w(k, "Failed to load banner ad with error: " + r5);
        this.i.onFailure(r0);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    @NonNull
    public View getView() {
        return this.a.a();
    }

    public void j() {
        this.c = this.h.getContext();
        Bundle r0 = this.h.getServerParameters();
        AdSize r1 = this.h.getAdSize();
        String r2 = r0.getString("sdkKey");
        if (TextUtils.isEmpty(r2) == false) goto L6;
        AdError r3 = new AdError(110, "Missing or invalid SDK Key.", "com.google.ads.mediation.applovin");
        Log.e(k, r3.getMessage());
        this.i.onFailure(r3);
        return;
    L6:
        AppLovinAdSize r4 = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(this.c, r1);
        if (r4 != null) goto L10;
        AdError r5 = new AdError(101, "Failed to request banner with unsupported size.", "com.google.ads.mediation.applovin");
        Log.e(k, r5.getMessage());
        this.i.onFailure(r5);
        return;
    L10:
        this.f.d(this.c, r2, new a(this, r0, r4));
    }
}
