package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerInterstitialVideo extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private String customData;
    private boolean hasGrantedReward;
    private int isRewardedInterstitialAd;
    private final FullScreenContentCallback mFullScreenContentCallback;
    private final OnUserEarnedRewardListener mOnUserEarnedRewardListener;
    private RewardedAd mRewardedAd;
    private final RewardedAdLoadCallback mRewardedAdLoadCallback;
    private RewardedInterstitialAd mRewardedInterstitialAd;
    private final RewardedInterstitialAdLoadCallback mRewardedInterstitialAdLoadCallback;
    private Integer mVideoMute;
    private String name;
    private String placementId;
    private AdManagerAdRequest request;
    private String userid;

    public AdManagerInterstitialVideo() {
        this.mVideoMute = 0;
        this.mRewardedInterstitialAdLoadCallback = new AnonymousClass2(this);
        this.mRewardedAdLoadCallback = new AnonymousClass3(this);
        this.mOnUserEarnedRewardListener = new AnonymousClass4(this);
        this.mFullScreenContentCallback = new AnonymousClass5(this);
    }

    static /* synthetic */ Integer access$000(AdManagerInterstitialVideo r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(AdManagerInterstitialVideo r0, Context r1) {
        r0.requestInterstitialVideo(r1);
    }

    static /* synthetic */ RewardedInterstitialAd access$200(AdManagerInterstitialVideo r0) {
        return r0.mRewardedInterstitialAd;
    }

    static /* synthetic */ RewardedInterstitialAd access$202(AdManagerInterstitialVideo r0, RewardedInterstitialAd r1) {
        r0.mRewardedInterstitialAd = r1;
        return r1;
    }

    static /* synthetic */ FullScreenContentCallback access$300(AdManagerInterstitialVideo r0) {
        return r0.mFullScreenContentCallback;
    }

    static /* synthetic */ RewardedAd access$400(AdManagerInterstitialVideo r0) {
        return r0.mRewardedAd;
    }

    static /* synthetic */ RewardedAd access$402(AdManagerInterstitialVideo r0, RewardedAd r1) {
        r0.mRewardedAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$500(AdManagerInterstitialVideo r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$502(AdManagerInterstitialVideo r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ boolean access$600(AdManagerInterstitialVideo r0) {
        return r0.alwaysRewardUser;
    }

    private void requestInterstitialVideo(Context r4) {
        if (this.isRewardedInterstitialAd != 2) goto L5;
        Log.i("GAMRewardVideo", "load RewardedInterstitialAd: 插页式激励视频");
        RewardedInterstitialAd.load(r4, this.placementId, this.request, this.mRewardedInterstitialAdLoadCallback);
        return;
    L5:
        Log.i("GAMRewardVideo", "load RewardedAd: 激励视频");
        RewardedAd.load(r4, this.placementId, this.request, this.mRewardedAdLoadCallback);
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        RewardedInterstitialAd r0 = this.mRewardedInterstitialAd;
        if (r0 == null) goto L5;
        r0.setFullScreenContentCallback(null);
        this.mRewardedInterstitialAd = null;
    L5:
        RewardedAd r1 = this.mRewardedAd;
        if (r1 == null) goto L9;
        r1.setFullScreenContentCallback(null);
        this.mRewardedAd = null;
        return;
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
    public boolean isReady() {
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r8, Map<String, Object> r9, Map<String, String> r10) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r10 != null) goto L7;
    L33:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r10.size() <= 0) goto L33;
        this.placementId = r10.get("placementId");
        this.isRewardedInterstitialAd = Integer.parseInt(r10.get("adsource_type"));
        this.name = r10.get("name");
        if (TextUtils.isEmpty(r10.get("always_reward")) == true) goto L15;
        boolean r1 = true;
        if (Integer.parseInt(r10.get("always_reward")) == 1) goto L14;
        r1 = false;
    L14:
        this.alwaysRewardUser = r1;
    L15:
        if (r9 != null) goto L17;
    L31:
        this.request = AdManagerInit.getInstance().getAdmobAdRequest(r9, r10, null, null);
        AdManagerInit.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L17:
        if (r9.size() <= 0) goto L31;
        if (r9.containsKey("custom_data") == false) goto L24;
        String r0 = (String) r9.get("custom_data");
        this.customData = r0;
        if (TextUtils.isEmpty(r0) == false) goto L24;
        this.customData = "";
    L24:
        if (r9.containsKey("user_id") == false) goto L29;
        String r2 = (String) r9.get("user_id");
        this.userid = r2;
        if (TextUtils.isEmpty(r2) == false) goto L29;
        this.userid = "";
    L29:
        if (r9.containsKey("video_admob_mute") == false) goto L31;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L31
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L9;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L37;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L37:
        return;
    L9:
        if (this.isRewardedInterstitialAd != 2) goto L24;
        Log.i("GAMRewardVideo", "showAd RewardedInterstitialAd: 插页式激励视频");
        if (this.mRewardedInterstitialAd != null) goto L17;
        TPShowAdapterListener r2 = this.mShowListener;
        if (r2 == null) goto L38;
        r2.onAdVideoError(new TPError("Unspecified error."));
        return;
    L38:
        return;
    L17:
        if (TextUtils.isEmpty(this.userid) == true) goto L23;
        Log.i("GAMRewardVideo", "RewardData: userid:" + this.userid + ",customData : " + this.customData);
        ServerSideVerificationOptions.Builder r3 = new ServerSideVerificationOptions.Builder();
        if (TextUtils.isEmpty(this.customData) == false) goto L21;
        String r4 = "";
    L22:
        this.mRewardedInterstitialAd.setServerSideVerificationOptions(r3.setCustomData(r4).setUserId(this.userid).build());
        goto L23
    L21:
        r4 = this.customData;
    L23:
        this.mRewardedInterstitialAd.show(r0, this.mOnUserEarnedRewardListener);
        return;
    L24:
        Log.i("GAMRewardVideo", "showAd RewardedAd: 激励视频");
        if (this.mRewardedAd != null) goto L31;
        TPShowAdapterListener r5 = this.mShowListener;
        if (r5 == null) goto L39;
        r5.onAdVideoError(new TPError("Unspecified error."));
        return;
    L39:
        return;
    L31:
        if (TextUtils.isEmpty(this.customData) == false) goto L33;
    L35:
        this.mRewardedAd.show(r0, this.mOnUserEarnedRewardListener);
        return;
    L33:
        if (TextUtils.isEmpty(this.userid) == true) goto L35;
        Log.i("GAMRewardVideo", "RewardData: customData : " + this.customData);
        this.mRewardedAd.setServerSideVerificationOptions(new ServerSideVerificationOptions.Builder().setCustomData(this.customData).setUserId(this.userid).build());
        goto L35
    }
}
