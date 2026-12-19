package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.adview.AppLovinAppOpenAd;
import com.applovin.impl.adview.AppLovinRewardedInterstitialAd;
import com.applovin.impl.mb;
import com.applovin.impl.qe;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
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
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxRewardedInterstitialAdapter, MaxAdViewAdapter {
    protected AppLovinAdView loadedAdView;
    protected AppLovinAd loadedAppOpenAd;
    protected AppLovinAd loadedInterstitialAd;
    protected AppLovinNativeAd loadedNativeAd;
    protected AppLovinAd loadedRewardedAd;
    protected AppLovinAd loadedRewardedInterstitialAd;

    public AppLovinMediationAdapter(AppLovinSdk r1) {
        super(r1);
    }

    protected static Bundle getExtraInfo(AppLovinAd r2) {
        Bundle r0 = new Bundle(1);
        r0.putBundle("ad_values", ((AppLovinAdImpl) r2).getMAXAdValues());
        return r0;
    }

    private void loadFullscreenAd(String r4, MaxAdapterResponseParameters r5, MaxAdFormat r6, Object r7) {
        if (StringUtils.isValidString(r5.getBidResponse()) == false) goto L6;
        log("Loading bidding " + r6.getLabel() + " ad...");
        getWrappingSdk().getAdService().loadNextAdForAdToken(r5.getBidResponse(), (mb) r7);
        return;
    L6:
        if (StringUtils.isValidString(r5.getThirdPartyAdPlacementId()) == false) goto L8;
        r4 = r5.getThirdPartyAdPlacementId();
        StringBuilder r8 = new StringBuilder();
        r8.append("Loading mediated ");
        r8.append(r6.getLabel());
        r8.append(" ad: ");
        r8.append(r4);
        r8.append("...");
    L9:
        log(r8.toString());
        getWrappingSdk().getAdService().loadNextAdForZoneId(r4, (mb) r7);
        return;
    L8:
        r8 = new StringBuilder();
        r8.append("Loading mediated ");
        r8.append(r6.getLabel());
        r8.append(" ad...");
        goto L9
    }

    protected static MaxAdapterError toMaxError(AppLovinError r4) {
        if (r4.getCode() != (-1009)) goto L6;
        MaxAdapterError r0 = MaxAdapterError.NO_CONNECTION;
    L16:
        return new MaxAdapterError(r0.getCode(), r0.getErrorMessage(), r4.getCode(), r4.getMessage());
    L6:
        if (r4.getCode() != 204) goto L9;
        r0 = MaxAdapterError.NO_FILL;
        goto L16
    L9:
        if (r4.getCode() != (-1)) goto L12;
        r0 = MaxAdapterError.INTERNAL_ERROR;
        goto L16
    L12:
        if (r4.getCode() < 500) goto L14;
        r0 = MaxAdapterError.SERVER_ERROR;
        goto L16
    L14:
        r0 = MaxAdapterError.UNSPECIFIED;
        goto L16
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(MaxAdapterSignalCollectionParameters r1, Activity r2, final MaxSignalCollectionListener r3) {
        log("Collecting signal...");
        if (((Boolean) getWrappingSdk().a().a(qe.M7)).booleanValue() == false) goto L5;
        getWrappingSdk().getAdService().collectBidToken(new AnonymousClass1(this, r3));
        return;
    L5:
        r3.onSignalCollected(getWrappingSdk().getAdService().getBidToken());
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return getSdkVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return AppLovinSdk.VERSION;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters r1, Activity r2, MaxAdapter.OnCompletionListener r3) {
        r3.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters r3, MaxAdFormat r4, Activity r5, MaxAdViewAdapterListener r6) {
        AppLovinAdapterAdViewListener r7 = new AppLovinAdapterAdViewListener(this, r4, r6);
        if (StringUtils.isValidString(r3.getBidResponse()) == false) goto L6;
        log("Loading bidding " + r4.getLabel() + " ad...");
        getWrappingSdk().getAdService().loadNextAdForAdToken(r3.getBidResponse(), r7);
        return;
    L6:
        if (StringUtils.isValidString(r3.getThirdPartyAdPlacementId()) == false) goto L8;
        String r8 = r3.getThirdPartyAdPlacementId();
        log("Loading mediated " + r4.getLabel() + " ad: " + r8 + "...");
        getWrappingSdk().getAdService().loadNextAdForZoneId(r8, r7);
        return;
    L8:
        AppLovinAdSize r9 = null;
        if (r4 != MaxAdFormat.BANNER) goto L12;
        r9 = AppLovinAdSize.BANNER;
    L17:
        if (r9 == null) goto L19;
        log("Loading regular " + r4.getLabel() + " ad...");
        getWrappingSdk().getAdService().loadNextAd(r9, r7);
        return;
    L19:
        log("Failed to load ad for format: " + r4);
        r6.onAdViewAdLoadFailed(MaxAdapterError.INTERNAL_ERROR);
        return;
    L12:
        if (r4 != MaxAdFormat.MREC) goto L15;
        r9 = AppLovinAdSize.MREC;
        goto L17
    L15:
        if (r4 != MaxAdFormat.LEADER) goto L17;
        r9 = AppLovinAdSize.LEADER;
        goto L17
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxAppOpenAdapter
    public void loadAppOpenAd(@NonNull MaxAdapterResponseParameters r2, @Nullable Activity r3, @NonNull MaxAppOpenAdapterListener r4) {
        loadFullscreenAd("inter_appopen", r2, MaxAdFormat.APP_OPEN, new AppLovinAdapterAppOpenListener(this, r4));
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(MaxAdapterResponseParameters r2, Activity r3, MaxInterstitialAdapterListener r4) {
        loadFullscreenAd("inter_regular", r2, MaxAdFormat.INTERSTITIAL, new AppLovinAdapterInterstitialListener(this, r4));
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxNativeAdAdapter
    public void loadNativeAd(MaxAdapterResponseParameters r3, Activity r4, MaxNativeAdAdapterListener r5) {
        if (TextUtils.isEmpty(r3.getBidResponse()) == false) goto L6;
        r5.onNativeAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
        return;
    L6:
        d("Loading bidding native ad...");
        getWrappingSdk().a().W().loadNextAdForAdToken(r3.getBidResponse(), new AppLovinAdapterNativeListener(r3, this, r5));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(MaxAdapterResponseParameters r2, Activity r3, MaxRewardedAdapterListener r4) {
        AppLovinAdapterRewardedListener r5 = new AppLovinAdapterRewardedListener(this, r4);
        loadFullscreenAd("inter_videoa", r2, MaxAdFormat.REWARDED, r5);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter
    public void loadRewardedInterstitialAd(MaxAdapterResponseParameters r2, Activity r3, MaxRewardedInterstitialAdapterListener r4) {
        AppLovinAdapterRewardedInterstitialListener r5 = new AppLovinAdapterRewardedInterstitialListener(this, r4);
        loadFullscreenAd("inter_autorew", r2, MaxAdFormat.REWARDED_INTERSTITIAL, r5);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        this.loadedInterstitialAd = null;
        this.loadedAppOpenAd = null;
        this.loadedRewardedAd = null;
        this.loadedRewardedInterstitialAd = null;
        AppLovinAdView r1 = this.loadedAdView;
        if (r1 == null) goto L5;
        r1.destroy();
        this.loadedAdView = null;
    L5:
        AppLovinNativeAd r2 = this.loadedNativeAd;
        if ((r2 instanceof AppLovinNativeAdImpl) == false) goto L9;
        ((AppLovinNativeAdImpl) r2).destroy();
        this.loadedNativeAd = null;
        return;
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxAppOpenAdapter
    public void showAppOpenAd(@NonNull MaxAdapterResponseParameters r2, @Nullable Activity r3, @NonNull MaxAppOpenAdapterListener r4) {
        log("Showing app open ad: " + r2.getThirdPartyAdPlacementId() + "...");
        AppLovinAppOpenAd r5 = new AppLovinAppOpenAd(getWrappingSdk());
        AppLovinAdapterAppOpenListener r6 = new AppLovinAdapterAppOpenListener(this, r4);
        r5.setAdDisplayListener(r6);
        r5.setAdClickListener(r6);
        r5.show(this.loadedAppOpenAd);
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters r3, Activity r4, MaxInterstitialAdapterListener r5) {
        log("Showing interstitial: " + r3.getThirdPartyAdPlacementId() + "...");
        AppLovinInterstitialAdDialog r6 = AppLovinInterstitialAd.create(getWrappingSdk(), r4);
        AppLovinAdapterInterstitialListener r7 = new AppLovinAdapterInterstitialListener(this, r5);
        r6.setAdDisplayListener(r7);
        r6.setAdClickListener(r7);
        r6.showAndRender(this.loadedInterstitialAd);
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters r3, ViewGroup r4, Lifecycle r5, Activity r6, MaxInterstitialAdapterListener r7) {
        log("Showing interstitial ad view: " + r3.getThirdPartyAdPlacementId() + "...");
        AppLovinInterstitialAdDialog r8 = AppLovinInterstitialAd.create(getWrappingSdk(), r6);
        AppLovinAdapterInterstitialListener r9 = new AppLovinAdapterInterstitialListener(this, r7);
        r8.setAdDisplayListener(r9);
        r8.setAdClickListener(r9);
        r8.showAndRender(this.loadedInterstitialAd, r4, r5);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(MaxAdapterResponseParameters r8, Activity r9, MaxRewardedAdapterListener r10) {
        log("Showing rewarded ad: " + r8.getThirdPartyAdPlacementId() + "...");
        configureReward(r8);
        AppLovinIncentivizedInterstitial r0 = AppLovinIncentivizedInterstitial.create(getWrappingSdk());
        AppLovinAdapterRewardedListener r6 = new AppLovinAdapterRewardedListener(this, r10);
        r0.show(this.loadedRewardedAd, r9, r6, r6, r6, r6);
    }

    @Override // com.applovin.mediation.adapters.MediationAdapterBase, com.applovin.mediation.adapter.MaxRewardedAdViewAdapter
    public void showRewardedAd(MaxAdapterResponseParameters r10, ViewGroup r11, Lifecycle r12, Activity r13, MaxRewardedAdapterListener r14) {
        log("Showing rewarded ad view: " + r10.getThirdPartyAdPlacementId() + "...");
        configureReward(r10);
        AppLovinIncentivizedInterstitial r0 = AppLovinIncentivizedInterstitial.create(getWrappingSdk());
        AppLovinAdapterRewardedListener r8 = new AppLovinAdapterRewardedListener(this, r14);
        r0.show(this.loadedRewardedAd, r11, r12, r13, r8, r8, r8, r8);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter
    public void showRewardedInterstitialAd(MaxAdapterResponseParameters r3, Activity r4, MaxRewardedInterstitialAdapterListener r5) {
        log("Showing rewarded interstitial ad: " + r3.getThirdPartyAdPlacementId() + "...");
        AppLovinAdapterRewardedInterstitialListener r0 = new AppLovinAdapterRewardedInterstitialListener(this, r5);
        if (this.loadedRewardedInterstitialAd.getType() != AppLovinAdType.AUTO_INCENTIVIZED) goto L5;
        configureReward(r3);
        AppLovinRewardedInterstitialAd r6 = new AppLovinRewardedInterstitialAd(getWrappingSdk());
        r6.setAdDisplayListener(r0);
        r6.setAdClickListener(r0);
        r6.setAdVideoPlaybackListener(r0);
        r6.show(this.loadedRewardedInterstitialAd, r4, r0);
        return;
    L5:
        log("Rewarded interstitial is regular interstitial");
        AppLovinInterstitialAdDialog r7 = AppLovinInterstitialAd.create(getWrappingSdk(), r4);
        r7.setAdDisplayListener(r0);
        r7.setAdClickListener(r0);
        r7.setAdVideoPlaybackListener(r0);
        r7.showAndRender(this.loadedRewardedInterstitialAd);
    }
}
