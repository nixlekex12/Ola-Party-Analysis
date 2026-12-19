package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.BidderTokenProvider;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedInterstitialAd;
import com.facebook.ads.RewardedInterstitialAdListener;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.common.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookInterstitialVideo extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private String customData;
    private boolean hasGrantedReward;
    private int isRewardedInterstitialAd;
    private String mName;
    private String mPlacementId;
    private RewardedVideoAd mRewardedVideoAd;
    private String payload;
    private RewardedInterstitialAd rewardedInterstitialAd;
    private final RewardedInterstitialAdListener rewardedInterstitialAdListener;
    private final RewardedVideoAdListener rewardedVideoAdListener;
    private String userId;

    public FacebookInterstitialVideo() {
        this.rewardedInterstitialAdListener = new AnonymousClass2(this);
        this.rewardedVideoAdListener = new AnonymousClass3(this);
    }

    static /* synthetic */ void access$000(FacebookInterstitialVideo r0, Context r1) {
        r0.requestAd(r1);
    }

    static /* synthetic */ RewardedInterstitialAd access$100(FacebookInterstitialVideo r0) {
        return r0.rewardedInterstitialAd;
    }

    static /* synthetic */ boolean access$200(FacebookInterstitialVideo r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$202(FacebookInterstitialVideo r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(FacebookInterstitialVideo r0) {
        return r0.alwaysRewardUser;
    }

    static /* synthetic */ RewardedVideoAd access$400(FacebookInterstitialVideo r0) {
        return r0.mRewardedVideoAd;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        String r3 = r2.get("placementId");
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.length() <= 0) goto L7;
        return true;
    }

    private void requestAd(Context r8) {
        String r3 = "";
        if (this.isRewardedInterstitialAd != 2) goto L16;
        Log.i("FacebookRewardedVideo", "load 奖励式插屏");
        RewardedInterstitialAd r0 = new RewardedInterstitialAd(r8, this.mPlacementId);
        this.rewardedInterstitialAd = r0;
        RewardedInterstitialAd.RewardedInterstitialAdLoadConfigBuilder r9 = r0.buildLoadAdConfig().withAdListener(this.rewardedInterstitialAdListener);
        if (TextUtils.isEmpty(this.payload) == false) goto L7;
        String r1 = "";
    L8:
        RewardedInterstitialAd.RewardedInterstitialAdLoadConfigBuilder r10 = r9.withBid(r1);
        if (TextUtils.isEmpty(this.userId) == true) goto L15;
        String r5 = this.userId;
        if (TextUtils.isEmpty(this.customData) == true) goto L14;
        r3 = this.customData;
    L14:
        RewardData r2 = new RewardData(r5, r3);
        Log.i("FacebookRewardedVideo", "RewardData: userId : " + this.userId + " , customData : " + this.customData);
        r10.withRewardData(r2);
    L15:
        this.rewardedInterstitialAd.loadAd(r10.build());
        return;
    L7:
        r1 = this.payload;
        goto L8
    L16:
        Log.i("FacebookRewardedVideo", "load 激励视频");
        RewardedVideoAd r4 = new RewardedVideoAd(r8, this.mPlacementId);
        this.mRewardedVideoAd = r4;
        RewardedVideoAd.RewardedVideoAdLoadConfigBuilder r11 = r4.buildLoadAdConfig().withAdListener(this.rewardedVideoAdListener);
        if (TextUtils.isEmpty(this.payload) == false) goto L19;
        String r6 = "";
    L20:
        r11.withBid(r6);
        if (TextUtils.isEmpty(this.payload) == false) goto L23;
        String r7 = "normal load";
    L24:
        LogUtil.ownShow(r7);
        LogUtil.ownShow("bidding payload = " + this.payload);
        if (TextUtils.isEmpty(this.userId) == true) goto L31;
        String r12 = this.userId;
        if (TextUtils.isEmpty(this.customData) == true) goto L30;
        r3 = this.customData;
    L30:
        RewardData r13 = new RewardData(r12, r3);
        Log.i("FacebookRewardedVideo", "RewardData: userId : " + this.userId + " , customData : " + this.customData);
        r11.withRewardData(r13);
    L31:
        this.mRewardedVideoAd.loadAd(r11.build());
        return;
    L23:
        r7 = "bidding load";
        goto L24
    L19:
        r6 = this.payload;
        goto L20
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        RewardedVideoAd r0 = this.mRewardedVideoAd;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mRewardedVideoAd = null;
    L5:
        RewardedInterstitialAd r1 = this.rewardedInterstitialAd;
        if (r1 == null) goto L9;
        r1.destroy();
        this.rewardedInterstitialAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter, com.tradplus.ads.base.adapter.TPBaseBidding
    public String getBiddingToken() {
        return BidderTokenProvider.getBidderToken(GlobalTradPlus.getInstance().getContext());
    L4:
        return null;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Meta Audience Network";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return "6.17.0";
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        if (this.mRewardedVideoAd == null) goto L12;
        if (isAdsTimeOut() == false) goto L7;
    L9:
        return false;
    L7:
        if (this.mRewardedVideoAd.isAdInvalidated() == true) goto L9;
        return true;
    L12:
        if (this.rewardedInterstitialAd != null) goto L14;
        return false;
    L14:
        if (isAdsTimeOut() == false) goto L16;
    L18:
        return false;
    L16:
        if (this.rewardedInterstitialAd.isAdInvalidated() == true) goto L18;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (extrasAreValid(r6) == false) goto L36;
        this.mPlacementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        if (r6.containsKey("adsource_type") == false) goto L8;
        this.isRewardedInterstitialAd = Integer.parseInt(r6.get("adsource_type"));
    L8:
        if (TextUtils.isEmpty(r6.get("always_reward")) == true) goto L15;
        boolean r1 = true;
        if (Integer.parseInt(r6.get("always_reward")) == 1) goto L13;
        r1 = false;
    L13:
        this.alwaysRewardUser = r1;
    L15:
        if (r6.containsKey("name") == false) goto L17;
        this.mName = r6.get("name");
    L17:
        if (r5 == null) goto L27;
        if (r5.size() <= 0) goto L27;
        this.userId = (String) r5.get("user_id");
        this.customData = (String) r5.get("custom_data");
        if (TextUtils.isEmpty(this.userId) == false) goto L24;
        this.userId = "";
    L24:
        if (TextUtils.isEmpty(this.customData) == false) goto L27;
        this.customData = "";
    L27:
        if (r5.size() > 0) goto L29;
    L34:
        FacebookInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this, r4));
        return;
    L29:
        if (r5.containsKey("COPPA") == false) goto L34;
        boolean r0 = ((Boolean) r5.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r0);
        if (r0 == false) goto L34;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Third-party network failed to provide an ad."));
        return;
    L36:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        if (this.isRewardedInterstitialAd != 2) goto L12;
        RewardedInterstitialAd r0 = this.rewardedInterstitialAd;
        if (r0 != null) goto L7;
    L9:
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L23;
        TPError r2 = new TPError("Didn't find valid adv.Show Failed");
    L20:
        r1.onAdVideoError(r2);
        return;
    L23:
        return;
    L7:
        if (r0.isAdLoaded() == false) goto L9;
        this.rewardedInterstitialAd.show();
        return;
    L12:
        RewardedVideoAd r3 = this.mRewardedVideoAd;
        if (r3 != null) goto L15;
    L17:
        r1 = this.mShowListener;
        if (r1 == null) goto L25;
        r2 = new TPError("Didn't find valid adv.Show Failed");
        goto L20
    L25:
        return;
    L15:
        if (r3.isAdLoaded() == false) goto L17;
        this.mRewardedVideoAd.show();
    }
}
