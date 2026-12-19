package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GooglePlayServicesInterstitialVideo extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private String customData;
    private boolean hasGrantedReward;
    private boolean isBiddingAdToShow;
    private int isRewardedInterstitialAd;
    private String mAdUnitId;
    private final FullScreenContentCallback mFullScreenContentCallback;
    private final OnUserEarnedRewardListener mOnUserEarnedRewardListener;
    private RewardedAd mRewardedAd;
    private final RewardedAdLoadCallback mRewardedAdLoadCallback;
    private final RewardedInterstitialAdLoadCallback mRewardedInterstitialAdLoadCallback;
    private Integer mVideoMute;
    private String name;
    private AdRequest request;
    private RewardedInterstitialAd rewardedInterstitialAd;
    private String userid;

    public GooglePlayServicesInterstitialVideo() {
        this.mVideoMute = 0;
        this.isBiddingAdToShow = false;
        this.mRewardedInterstitialAdLoadCallback = new AnonymousClass2(this);
        this.mRewardedAdLoadCallback = new AnonymousClass3(this);
        this.mFullScreenContentCallback = new AnonymousClass4(this);
        this.mOnUserEarnedRewardListener = new AnonymousClass5(this);
    }

    static /* synthetic */ Integer access$000(GooglePlayServicesInterstitialVideo r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(GooglePlayServicesInterstitialVideo r0, Context r1) {
        r0.requestInterstitialVideo(r1);
    }

    static /* synthetic */ Map access$1002(GooglePlayServicesInterstitialVideo r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$1100(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$1200(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$1300(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$1400(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ boolean access$1502(GooglePlayServicesInterstitialVideo r0, boolean r1) {
        r0.isBiddingAdToShow = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1600(GooglePlayServicesInterstitialVideo r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$1602(GooglePlayServicesInterstitialVideo r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1700(GooglePlayServicesInterstitialVideo r0) {
        return r0.alwaysRewardUser;
    }

    static /* synthetic */ RewardedInterstitialAd access$200(GooglePlayServicesInterstitialVideo r0) {
        return r0.rewardedInterstitialAd;
    }

    static /* synthetic */ RewardedInterstitialAd access$202(GooglePlayServicesInterstitialVideo r0, RewardedInterstitialAd r1) {
        r0.rewardedInterstitialAd = r1;
        return r1;
    }

    static /* synthetic */ Map access$302(GooglePlayServicesInterstitialVideo r0, Map r1) {
        r0.impPaidMap = r1;
        return r1;
    }

    static /* synthetic */ Map access$400(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$500(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$600(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ Map access$700(GooglePlayServicesInterstitialVideo r0) {
        return r0.impPaidMap;
    }

    static /* synthetic */ FullScreenContentCallback access$800(GooglePlayServicesInterstitialVideo r0) {
        return r0.mFullScreenContentCallback;
    }

    static /* synthetic */ RewardedAd access$900(GooglePlayServicesInterstitialVideo r0) {
        return r0.mRewardedAd;
    }

    static /* synthetic */ RewardedAd access$902(GooglePlayServicesInterstitialVideo r0, RewardedAd r1) {
        r0.mRewardedAd = r1;
        return r1;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("placementId");
    }

    private void requestInterstitialVideo(Context r4) {
    L8:
        th = move-exception;
        Log.i("googleInterstitialVideo", "e: " + th.getLocalizedMessage());
        if (this.mLoadAdapterListener == null) goto L17;
        TPError r0 = new TPError("Unspecified error.");
        r0.setErrorMessage(th.getLocalizedMessage());
        this.mLoadAdapterListener.loadAdapterLoadFailed(r0);
        return;
    L17:
        return;
    L4:
        if (this.isRewardedInterstitialAd != 2) goto L6;
        Log.i("AdmobRewardedVideo", "load RewardedInterstitialAd: 插页式激励视频");     // Catch: Throwable -> L8
        RewardedInterstitialAd.load(r4, this.mAdUnitId, this.request, this.mRewardedInterstitialAdLoadCallback);     // Catch: Throwable -> L8
    L13:
        return;
    L6:
        Log.i("AdmobRewardedVideo", "load RewardedAd: 激励视频");     // Catch: Throwable -> L8
        RewardedAd.load(r4, this.mAdUnitId, this.request, this.mRewardedAdLoadCallback);     // Catch: Throwable -> L8
        goto L13
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        RewardedAd r0 = this.mRewardedAd;
        if (r0 == null) goto L5;
        r0.setFullScreenContentCallback(null);
        this.mRewardedAd = null;
    L5:
        RewardedInterstitialAd r1 = this.rewardedInterstitialAd;
        if (r1 == null) goto L9;
        r1.setFullScreenContentCallback(null);
        this.rewardedInterstitialAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r5, Map<String, String> r6, Map<String, Object> r7, final TPBaseAdapter.OnS2STokenListener r8) {
        GoogleInitManager.getInstance().setInitState("2");
        AdFormat r0 = AdFormat.REWARDED;
        final int r1 = 0;
        if (r6 != null) goto L5;
    L14:
        AdRequest r9 = GoogleInitManager.getInstance().getAdmobAdRequest(r7, r6, true);
        this.request = r9;
        QueryInfo.generate(r5, r0, r9, new AnonymousClass6(this, r8, r1));
        return;
    L5:
        if (r6.size() <= 0) goto L14;
        if (r6.containsKey("adsource_type") == false) goto L12;
        if (Integer.parseInt(r6.get("adsource_type")) != 2) goto L12;
        r0 = AdFormat.REWARDED_INTERSTITIAL;
    L12:
        if (r6.containsKey("is_hybrid_setup") == false) goto L14;
        r1 = Integer.parseInt(r6.get("is_hybrid_setup"));
        goto L14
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
        if (this.isRewardedInterstitialAd == 2) goto L13;
        if (this.mRewardedAd != null) goto L8;
        return false;
    L8:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L11;
    L11:
        return !isAdsTimeOut();
    L13:
        if (this.rewardedInterstitialAd != null) goto L16;
        return false;
    L16:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L11;
        goto L11
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (extrasAreValid(r10) == false) goto L30;
        this.mAdUnitId = r10.get("placementId");
        this.isRewardedInterstitialAd = Integer.parseInt(r10.get("adsource_type"));
        if (TextUtils.isEmpty(r10.get("always_reward")) == true) goto L11;
        boolean r1 = true;
        if (Integer.parseInt(r10.get("always_reward")) == 1) goto L10;
        r1 = false;
    L10:
        this.alwaysRewardUser = r1;
    L11:
        this.name = r10.get("name");
        if (r9 != null) goto L14;
    L28:
        this.request = GoogleInitManager.getInstance().getAdmobAdRequest(r9, r10, false);
        GoogleInitManager.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L14:
        if (r9.size() <= 0) goto L28;
        if (r9.containsKey("custom_data") == false) goto L21;
        String r0 = (String) r9.get("custom_data");
        this.customData = r0;
        if (TextUtils.isEmpty(r0) == false) goto L21;
        this.customData = "";
    L21:
        if (r9.containsKey("user_id") == false) goto L26;
        String r2 = (String) r9.get("user_id");
        this.userid = r2;
        if (TextUtils.isEmpty(r2) == false) goto L26;
        this.userid = "";
    L26:
        if (r9.containsKey("video_admob_mute") == false) goto L28;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L28
    L30:
        TPLoadAdapterListener r11 = this.mLoadAdapterListener;
        if (r11 == null) goto L34;
        r11.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L32;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L32:
        return;
    L8:
        String r3 = "";
        if (this.isRewardedInterstitialAd != 2) goto L19;
        if (TextUtils.isEmpty(this.userid) == true) goto L17;
        Log.i("AdmobRewardedVideo", "RewardData: userid:" + this.userid + ",customData : " + this.customData);
        ServerSideVerificationOptions.Builder r2 = new ServerSideVerificationOptions.Builder();
        if (TextUtils.isEmpty(this.customData) == true) goto L16;
        r3 = this.customData;
    L16:
        this.rewardedInterstitialAd.setServerSideVerificationOptions(r2.setCustomData(r3).setUserId(this.userid).build());
    L17:
        Log.i("AdmobRewardedVideo", "show RewardedInterstitialAd: 插页式激励视频");
        this.rewardedInterstitialAd.show(r0, this.mOnUserEarnedRewardListener);
        return;
    L19:
        if (this.mRewardedAd != null) goto L21;
        Log.i("TAG", "The rewarded ad wasn't loaded yet.");
        TPShowAdapterListener r4 = this.mShowListener;
        if (r4 == null) goto L35;
        r4.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
        return;
    L35:
        return;
    L21:
        if (TextUtils.isEmpty(this.userid) == true) goto L27;
        Log.i("AdmobRewardedVideo", "RewardData: userid:" + this.userid + ",customData : " + this.customData);
        ServerSideVerificationOptions.Builder r5 = new ServerSideVerificationOptions.Builder();
        if (TextUtils.isEmpty(this.customData) == true) goto L26;
        r3 = this.customData;
    L26:
        this.mRewardedAd.setServerSideVerificationOptions(r5.setCustomData(r3).setUserId(this.userid).build());
    L27:
        Log.i("AdmobRewardedVideo", "show RewardedAd: 激励视频");
        this.mRewardedAd.show(r0, this.mOnUserEarnedRewardListener);
    }
}
