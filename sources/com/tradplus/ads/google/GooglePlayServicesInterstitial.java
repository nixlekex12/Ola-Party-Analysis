package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.query.QueryInfo;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GooglePlayServicesInterstitial extends TPInterstitialAdapter {
    private String adUnitId;
    private boolean isBiddingAdToShow;
    private InterstitialAd mInterstitialAd;
    private final InterstitialAdLoadCallback mInterstitialAdLoadCallback;
    private Integer mVideoMute;
    private String name;
    private AdRequest request;

    /* JADX INFO: renamed from: com.tradplus.ads.google.GooglePlayServicesInterstitial$2, reason: invalid class name */
    class AnonymousClass2 extends InterstitialAdLoadCallback {
        final /* synthetic */ GooglePlayServicesInterstitial this$0;

        AnonymousClass2(GooglePlayServicesInterstitial r1) {
            this.this$0 = r1;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError r4) {
            Log.i("AdmobInterstitial", "onAdFailedToLoad: code :" + r4.getCode() + " , msg :" + r4.getMessage());
            TPLoadAdapterListener r0 = this.this$0.mLoadAdapterListener;
            if (r0 == null) goto L6;
            r0.loadAdapterLoadFailed(GoogleErrorUtil.getTradPlusErrorCode(new TPError("Third-party network failed to provide an ad."), r4));
            GooglePlayServicesInterstitial.access$202(this.this$0, null);
            return;
        }

        /* JADX INFO: renamed from: onAdLoaded, reason: avoid collision after fix types in other method */
        public void onAdLoaded2(InterstitialAd r3) {
            Log.i("AdmobInterstitial", "onAdLoaded: ");
            this.this$0.setFirstLoadedTime();
            GooglePlayServicesInterstitial.access$202(this.this$0, r3);
            GooglePlayServicesInterstitial.access$200(this.this$0).setOnPaidEventListener(new AnonymousClass1(this));
            GooglePlayServicesInterstitial r0 = this.this$0;
            if (r0.mLoadAdapterListener == null) goto L5;
            r0.setNetworkObjectAd(r3);
            this.this$0.mLoadAdapterListener.loadAdapterLoaded(null);
        L5:
            GooglePlayServicesInterstitial.access$200(this.this$0).setFullScreenContentCallback(new C06452(this));
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public /* bridge */ /* synthetic */ void onAdLoaded(InterstitialAd r1) {
            onAdLoaded2(r1);
        }
    }

    public GooglePlayServicesInterstitial() {
        this.mVideoMute = 0;
        this.isBiddingAdToShow = false;
        this.mInterstitialAdLoadCallback = new AnonymousClass2(this);
    }

    static /* synthetic */ Integer access$000(GooglePlayServicesInterstitial r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(GooglePlayServicesInterstitial r0, Context r1) {
        r0.requestInterstitial(r1);
    }

    static /* synthetic */ InterstitialAd access$200(GooglePlayServicesInterstitial r0) {
        return r0.mInterstitialAd;
    }

    static /* synthetic */ InterstitialAd access$202(GooglePlayServicesInterstitial r0, InterstitialAd r1) {
        r0.mInterstitialAd = r1;
        return r1;
    }

    static /* synthetic */ Map access$302(GooglePlayServicesInterstitial r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$400(GooglePlayServicesInterstitial r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$500(GooglePlayServicesInterstitial r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$600(GooglePlayServicesInterstitial r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$700(GooglePlayServicesInterstitial r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ boolean access$802(GooglePlayServicesInterstitial r0, boolean r1) {
        r0.isBiddingAdToShow = r1;
        return r1;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("placementId");
    }

    private void requestInterstitial(Context r4) {
        InterstitialAd.load(r4, this.adUnitId, this.request, this.mInterstitialAdLoadCallback);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.i("AdmobInterstitial", "Throwable: " + th.getLocalizedMessage());
        if (this.mLoadAdapterListener == null) goto L11;
        TPError r0 = new TPError("Unspecified error.");
        r0.setErrorMessage(th.getLocalizedMessage());
        this.mLoadAdapterListener.loadAdapterLoadFailed(r0);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        InterstitialAd r0 = this.mInterstitialAd;
        if (r0 == null) goto L6;
        r0.setFullScreenContentCallback(null);
        this.mInterstitialAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r4, Map<String, String> r5, Map<String, Object> r6, final TPBaseAdapter.OnS2STokenListener r7) {
        GoogleInitManager.getInstance().setInitState("2");
        if (r5 != null) goto L5;
    L9:
        final int r0 = 0;
    L10:
        AdRequest r8 = GoogleInitManager.getInstance().getAdmobAdRequest(r6, r5, true);
        this.request = r8;
        QueryInfo.generate(r4, AdFormat.INTERSTITIAL, r8, new AnonymousClass3(this, r7, r0));
        return;
    L5:
        if (r5.size() <= 0) goto L9;
        if (r5.containsKey("is_hybrid_setup") == false) goto L9;
        r0 = Integer.parseInt(r5.get("is_hybrid_setup"));
        goto L10
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return this.name;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        VersionInfo r0 = MobileAds.getVersion();
        return r0.getMajorVersion() + "." + r0.getMinorVersion() + "." + r0.getMicroVersion() + "";
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean getReadyToImpression() {
        return this.isBiddingAdToShow;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        if (this.mInterstitialAd != null) goto L6;
        return false;
    L6:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L9;
    L9:
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (extrasAreValid(r10) == false) goto L13;
        this.adUnitId = r10.get("placementId");
        this.name = r10.get("name");
        if (r9 != null) goto L7;
    L11:
        this.request = GoogleInitManager.getInstance().getAdmobAdRequest(r9, r10, false);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L7:
        if (r9.size() <= 0) goto L11;
        if (r9.containsKey("video_admob_mute") == false) goto L11;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L11
    L13:
        TPLoadAdapterListener r11 = this.mLoadAdapterListener;
        if (r11 == null) goto L17;
        r11.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        if (this.mInterstitialAd == null) goto L11;
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L10;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L15;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L15:
        return;
    L10:
        this.mInterstitialAd.show(r0);
        return;
    L11:
        TPShowAdapterListener r2 = this.mShowListener;
        if (r2 == null) goto L17;
        r2.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
        Log.i("AdmobInterstitial", "Tried to show a Google Play Services interstitial ad before it finished loading. Please try again.");
        return;
    }
}
