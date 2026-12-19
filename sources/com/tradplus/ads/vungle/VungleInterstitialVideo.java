package com.tradplus.ads.vungle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import com.vungle.ads.AdConfig;
import com.vungle.ads.VungleAds;
import com.vungle.ads.w0;
import com.vungle.ads.y0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VungleInterstitialVideo extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private boolean backButtomEnable;
    private boolean hasGrantedReward;
    private Integer mAdOri;
    private String mName;
    private String payload;
    private String placementId;
    private w0 rewardedAd;
    private final y0 rewardedAdListener;
    private String userId;

    public VungleInterstitialVideo() {
        this.mAdOri = 0;
        this.rewardedAdListener = new AnonymousClass2(this);
    }

    private int AdOrientation(int r3) {
        Log.i("VungleRewardedVideo", "AdOrientation: " + r3);
        if (r3 != 0) goto L6;
        return 2;
    L6:
        if (r3 != 1) goto L9;
        return 0;
    L9:
        if (r3 != 2) goto L11;
        return 1;
    L11:
        return 2;
    }

    private void VungleLoadAd() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L8;
        TPLoadAdapterListener r1 = this.mLoadAdapterListener;
        if (r1 == null) goto L14;
        r1.loadAdapterLoadFailed(new TPError("Context == null"));
        return;
    L14:
        return;
    L8:
        AdConfig r2 = new AdConfig();
        r2.setBackButtonImmediatelyEnabled(this.backButtomEnable);
        r2.setAdOrientation(AdOrientation(this.mAdOri.intValue()));
        w0 r3 = new w0(r0, this.placementId, r2);
        this.rewardedAd = r3;
        r3.setAdListener(this.rewardedAdListener);
        w0 r4 = this.rewardedAd;
        if (TextUtils.isEmpty(this.payload) == false) goto L11;
        String r5 = null;
    L12:
        r4.load(r5);
        return;
    L11:
        r5 = this.payload;
        goto L12
    }

    static /* synthetic */ void access$000(VungleInterstitialVideo r0) {
        r0.VungleLoadAd();
    }

    static /* synthetic */ boolean access$100(VungleInterstitialVideo r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$102(VungleInterstitialVideo r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ w0 access$200(VungleInterstitialVideo r0) {
        return r0.rewardedAd;
    }

    static /* synthetic */ boolean access$300(VungleInterstitialVideo r0) {
        return r0.alwaysRewardUser;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5) {
        VungleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass3(this));
        return VungleAds.getBiddingToken(r3);
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "LiftOff";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return VungleAds.getSdkVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        w0 r0 = this.rewardedAd;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.canPlayAd().booleanValue() == false) goto L7;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
    L36:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r5.size() <= 0) goto L36;
        this.placementId = r5.get("placementId");
        this.payload = r5.get("Bidding-Payload");
        this.mName = r5.get("name");
        if (r5.containsKey("always_reward") == false) goto L16;
        boolean r1 = true;
        if (Integer.parseInt(r5.get("always_reward")) == 1) goto L14;
        r1 = false;
    L14:
        this.alwaysRewardUser = r1;
    L16:
        if (r5.containsKey(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION) == false) goto L18;
        this.mAdOri = Integer.valueOf(Integer.parseInt(r5.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)));
    L18:
        if (r4 != null) goto L20;
    L34:
        VungleInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this));
        return;
    L20:
        if (r4.size() <= 0) goto L34;
        if (r4.containsKey("user_id") == false) goto L27;
        String r0 = (String) r4.get("user_id");
        this.userId = r0;
        if (TextUtils.isEmpty(r0) == false) goto L27;
        this.userId = "";
    L27:
        if (r4.containsKey("ad_orientation") == false) goto L30;
        this.mAdOri = Integer.valueOf(((Integer) r4.get("ad_orientation")).intValue());
    L30:
        if (r4.containsKey("backbuttom_enabled") == false) goto L34;
        Object r2 = r4.get("backbuttom_enabled");
        if ((r2 instanceof Boolean) == false) goto L34;
        this.backButtomEnable = ((Boolean) r2).booleanValue();
        goto L34
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        if (this.rewardedAd != null) goto L8;
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L24;
        r0.onAdVideoError(new TPError("Unspecified error."));
        return;
    L24:
        return;
    L8:
        Context r1 = GlobalTradPlus.getInstance().getContext();
        if (r1 != null) goto L15;
        TPShowAdapterListener r2 = this.mShowListener;
        if (r2 == null) goto L25;
        r2.onAdVideoError(new TPError("Context == null"));
        return;
    L25:
        return;
    L15:
        if (this.rewardedAd.canPlayAd().booleanValue() == true) goto L17;
        TPShowAdapterListener r3 = this.mShowListener;
        if (r3 == null) goto L27;
        r3.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
        return;
    L27:
        return;
    L17:
        if (TextUtils.isEmpty(this.userId) == true) goto L19;
        this.rewardedAd.setUserId(this.userId);
        Log.i("VungleRewardedVideo", "RewardData: userId : " + this.userId);
    L19:
        this.rewardedAd.play(r1);
    }
}
