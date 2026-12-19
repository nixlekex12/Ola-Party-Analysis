package com.applovin.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ApplovinAdapter extends AppLovinMediationAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, OnContextChangedListener {
    private static final HashMap<String, WeakReference<ApplovinAdapter>> appLovinInterstitialAds = null;
    private AppLovinAdView adView;
    private AppLovinAd appLovinInterstitialAd;
    private Context context;
    private boolean enableMultipleAdLoading;
    private MediationInterstitialListener mediationInterstitialListener;
    private Bundle networkExtras;
    private AppLovinSdk sdk;
    private String zoneId;

    /* JADX INFO: renamed from: com.applovin.mediation.ApplovinAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements AppLovinInitializer.b {
        final /* synthetic */ ApplovinAdapter this$0;
        final /* synthetic */ Context val$context;
        final /* synthetic */ MediationInterstitialListener val$interstitialListener;
        final /* synthetic */ Bundle val$networkExtras;
        final /* synthetic */ Bundle val$serverParameters;

        AnonymousClass1(ApplovinAdapter r1, Bundle r2, MediationInterstitialListener r3, Context r4, Bundle r5) {
            this.this$0 = r1;
            this.val$serverParameters = r2;
            this.val$interstitialListener = r3;
            this.val$context = r4;
            this.val$networkExtras = r5;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.b
        public void onInitializeSuccess(@NonNull String r4) {
            ApplovinAdapter.access$002(this.this$0, AppLovinUtils.retrieveZoneId(this.val$serverParameters));
            if (ApplovinAdapter.access$100().containsKey(ApplovinAdapter.access$000(this.this$0)) == true) goto L5;
        L8:
            ApplovinAdapter.access$100().put(ApplovinAdapter.access$000(this.this$0), new WeakReference(this.this$0));
            ApplovinAdapter.access$202(this.this$0, AppLovinInitializer.c().e(this.val$serverParameters, this.val$context));
            ApplovinAdapter.access$302(this.this$0, this.val$context);
            ApplovinAdapter.access$402(this.this$0, this.val$networkExtras);
            ApplovinAdapter.access$502(this.this$0, this.val$interstitialListener);
            ApplovinAdapter.log(3, "Requesting interstitial for zone: " + ApplovinAdapter.access$000(this.this$0));
            AppLovinAdLoadListener r5 = new C01521(this);
            if (TextUtils.isEmpty(ApplovinAdapter.access$000(this.this$0)) == true) goto L11;
            ApplovinAdapter.access$200(this.this$0).getAdService().loadNextAdForZoneId(ApplovinAdapter.access$000(this.this$0), r5);
            return;
        L11:
            ApplovinAdapter.access$200(this.this$0).getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, r5);
            return;
        L5:
            if (((WeakReference) ApplovinAdapter.access$100().get(ApplovinAdapter.access$000(this.this$0))).get() == null) goto L8;
            AdError r6 = new AdError(LocationRequest.PRIORITY_NO_POWER, " Cannot load multiple interstitial ads with the same Zone ID. Display one ad before attempting to load another. ", "com.google.ads.mediation.applovin");
            ApplovinAdapter.log(6, r6.getMessage());
            this.val$interstitialListener.onAdFailedToLoad(this.this$0, r6);
        }
    }

    static {
        appLovinInterstitialAds = new HashMap();
    }

    public ApplovinAdapter() {
    }

    static /* synthetic */ String access$000(ApplovinAdapter r0) {
        return r0.zoneId;
    }

    static /* synthetic */ String access$002(ApplovinAdapter r0, String r1) {
        r0.zoneId = r1;
        return r1;
    }

    static /* synthetic */ HashMap access$100() {
        return appLovinInterstitialAds;
    }

    static /* synthetic */ AppLovinSdk access$200(ApplovinAdapter r0) {
        return r0.sdk;
    }

    static /* synthetic */ AppLovinSdk access$202(ApplovinAdapter r0, AppLovinSdk r1) {
        r0.sdk = r1;
        return r1;
    }

    static /* synthetic */ Context access$302(ApplovinAdapter r0, Context r1) {
        r0.context = r1;
        return r1;
    }

    static /* synthetic */ Bundle access$402(ApplovinAdapter r0, Bundle r1) {
        r0.networkExtras = r1;
        return r1;
    }

    static /* synthetic */ MediationInterstitialListener access$500(ApplovinAdapter r0) {
        return r0.mediationInterstitialListener;
    }

    static /* synthetic */ MediationInterstitialListener access$502(ApplovinAdapter r0, MediationInterstitialListener r1) {
        r0.mediationInterstitialListener = r1;
        return r1;
    }

    static /* synthetic */ AppLovinAd access$602(ApplovinAdapter r0, AppLovinAd r1) {
        r0.appLovinInterstitialAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$700(ApplovinAdapter r0) {
        return r0.enableMultipleAdLoading;
    }

    static /* synthetic */ AppLovinAdView access$800(ApplovinAdapter r0) {
        return r0.adView;
    }

    static /* synthetic */ AppLovinAdView access$802(ApplovinAdapter r0, AppLovinAdView r1) {
        r0.adView = r1;
        return r1;
    }

    public static void log(int r0, String r1) {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.adView;
    }

    @Override // com.google.android.gms.ads.mediation.OnContextChangedListener
    public void onContextChanged(@NonNull Context r3) {
        log(3, "Context changed: " + r3);
        this.context = r3;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull final Context r8, @NonNull final MediationBannerListener r9, @NonNull final Bundle r10, @NonNull AdSize r11, @NonNull MediationAdRequest r12, @Nullable Bundle r13) {
        String r14 = r10.getString("sdkKey");
        if (TextUtils.isEmpty(r14) == false) goto L6;
        AdError r15 = new AdError(110, "Missing or invalid SDK Key.", "com.google.ads.mediation.applovin");
        log(6, r15.getMessage());
        r9.onAdFailedToLoad(this, r15);
        return;
    L6:
        final AppLovinAdSize r5 = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(r8, r11);
        if (r5 != null) goto L10;
        AdError r16 = new AdError(101, "Failed to request banner with unsupported size.", "com.google.ads.mediation.applovin");
        log(6, r16.getMessage());
        r9.onAdFailedToLoad(this, r16);
        return;
    L10:
        AppLovinInitializer.c().d(r8, r14, new AnonymousClass2(this, r10, r8, r5, r9));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@NonNull Context r9, @NonNull MediationInterstitialListener r10, @NonNull Bundle r11, @NonNull MediationAdRequest r12, @Nullable Bundle r13) {
        String r14 = r11.getString("sdkKey");
        if (TextUtils.isEmpty(r14) == false) goto L7;
        AdError r15 = new AdError(110, "Missing or invalid SDK Key.", "com.google.ads.mediation.applovin");
        log(6, r15.getMessage());
        r10.onAdFailedToLoad(this, r15);
        return;
    L7:
        if (AppLovinUtils.isMultiAdsEnabled(r11) == false) goto L9;
        this.enableMultipleAdLoading = true;
    L9:
        AppLovinInitializer.c().d(r9, r14, new AnonymousClass1(this, r11, r10, r9, r13));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        this.sdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        AppLovinInterstitialAdDialog r0 = AppLovinInterstitialAd.create(this.sdk, this.context);
        AppLovinInterstitialAdListener r1 = new AppLovinInterstitialAdListener(this, this.mediationInterstitialListener);
        r0.setAdDisplayListener(r1);
        r0.setAdClickListener(r1);
        r0.setAdVideoPlaybackListener(r1);
        if (this.appLovinInterstitialAd != null) goto L9;
        log(3, "Attempting to show interstitial before one was loaded.");
        if (TextUtils.isEmpty(this.zoneId) == false) goto L7;
        log(3, "Showing interstitial preloaded by SDK.");
        r0.show();
        return;
    L7:
        this.mediationInterstitialListener.onAdOpened(this);
        this.mediationInterstitialListener.onAdClosed(this);
        return;
    L9:
        log(3, "Showing interstitial for zone: " + this.zoneId);
        r0.showAndRender(this.appLovinInterstitialAd);
    }

    void unregister() {
        if (TextUtils.isEmpty(this.zoneId) == true) goto L10;
        HashMap<String, WeakReference<ApplovinAdapter>> r0 = appLovinInterstitialAds;
        if (r0.containsKey(this.zoneId) == true) goto L7;
        return;
    L7:
        if (equals(r0.get(this.zoneId).get()) == false) goto L12;
        r0.remove(this.zoneId);
        return;
    L12:
        return;
    }
}
