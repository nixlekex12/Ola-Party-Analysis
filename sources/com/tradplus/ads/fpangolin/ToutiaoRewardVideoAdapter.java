package com.tradplus.ads.fpangolin;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ToutiaoRewardVideoAdapter extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private String customData;
    private boolean hasGrantedReward;
    private ToutiaoInterstitialCallbackRouter mCallbackRouter;
    private String mName;
    private PAGRewardedAd mPAGRewardedAd;
    private String placementId;
    private String userId;

    public ToutiaoRewardVideoAdapter() {
    }

    static /* synthetic */ void access$000(ToutiaoRewardVideoAdapter r0, Context r1, String r2) {
        r0.requestInterstitial(r1, r2);
    }

    static /* synthetic */ String access$100(ToutiaoRewardVideoAdapter r0) {
        return r0.placementId;
    }

    static /* synthetic */ ToutiaoInterstitialCallbackRouter access$200(ToutiaoRewardVideoAdapter r0) {
        return r0.mCallbackRouter;
    }

    static /* synthetic */ PAGRewardedAd access$302(ToutiaoRewardVideoAdapter r0, PAGRewardedAd r1) {
        r0.mPAGRewardedAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(ToutiaoRewardVideoAdapter r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$402(ToutiaoRewardVideoAdapter r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ boolean access$500(ToutiaoRewardVideoAdapter r0) {
        return r0.alwaysRewardUser;
    }

    private void requestInterstitial(Context r4, String r5) {
        PAGRewardedRequest r6 = new PAGRewardedRequest();
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r6.setAdString(r5);
    L6:
        if (TextUtils.isEmpty(this.customData) == true) goto L8;
    L9:
        HashMap r7 = new HashMap();
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(this.userId) == true) goto L14;
        r0.put("user_id", this.userId);     // Catch: Throwable -> L19
    L14:
        if (TextUtils.isEmpty(this.customData) == true) goto L16;
        r0.put("custom_data", this.customData);     // Catch: Throwable -> L19
    L16:
        r7.put("media_extra", r0.toString());     // Catch: Throwable -> L19
        Log.i("PangleRewardedVideo", "RewardData: userId : " + this.userId + ", customData :" + this.customData);     // Catch: Throwable -> L19
        r6.setExtraInfo(r7);     // Catch: Throwable -> L19
    L17:
        PAGRewardedAd.loadAd(this.placementId, r6, new AnonymousClass2(this));
        return;
    L8:
        if (TextUtils.isEmpty(this.userId) == true) goto L17;
        goto L9
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        PAGRewardedAd r0 = this.mPAGRewardedAd;
        if (r0 == null) goto L5;
        r0.setAdInteractionListener(null);
        this.mPAGRewardedAd = null;
    L5:
        String r1 = this.placementId;
        if (r1 == null) goto L9;
        this.mCallbackRouter.removeListeners(r1);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        PangleInitManager.getInstance().setInitState("2");
        PangleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass4(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Pangle";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return PAGSdk.getSDKVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r5, Map<String, Object> r6, Map<String, String> r7) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r7 != null) goto L7;
    L33:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r7.size() <= 0) goto L33;
        this.placementId = r7.get("placementId");
        final String r0 = r7.get("Bidding-Payload");
        if (TextUtils.isEmpty(r7.get("always_reward")) == true) goto L16;
        boolean r2 = true;
        if (Integer.parseInt(r7.get("always_reward")) == 1) goto L14;
        r2 = false;
    L14:
        this.alwaysRewardUser = r2;
    L16:
        if (r7.containsKey("name") == false) goto L18;
        this.mName = r7.get("name");
    L18:
        if (r6 != null) goto L20;
    L31:
        ToutiaoInterstitialCallbackRouter r1 = ToutiaoInterstitialCallbackRouter.getInstance();
        this.mCallbackRouter = r1;
        r1.addListener(this.placementId, this.mLoadAdapterListener);
        PangleInitManager.getInstance().initSDK(r5, r6, r7, new AnonymousClass1(this, r5, r0));
        return;
    L20:
        if (r6.size() <= 0) goto L31;
        if (r6.containsKey("user_id") == false) goto L27;
        String r3 = (String) r6.get("user_id");
        this.userId = r3;
        if (TextUtils.isEmpty(r3) == false) goto L27;
        this.userId = "";
    L27:
        if (r6.containsKey("custom_data") == false) goto L31;
        String r4 = (String) r6.get("custom_data");
        this.customData = r4;
        if (TextUtils.isEmpty(r4) == false) goto L31;
        this.customData = "";
        goto L31
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        ToutiaoInterstitialCallbackRouter r0 = this.mCallbackRouter;
        if (r0 == null) goto L7;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L7;
        r0.addShowListener(this.placementId, r1);
    L7:
        Activity r2 = GlobalTradPlus.getInstance().getActivity();
        if (r2 == null) goto L10;
        PAGRewardedAd r3 = this.mPAGRewardedAd;
        if (r3 == null) goto L17;
        r3.setAdInteractionListener(new AnonymousClass3(this));
        this.mPAGRewardedAd.show(r2);
        return;
    L17:
        if (this.mCallbackRouter.getShowListener(this.placementId) == null) goto L19;
        this.mCallbackRouter.getShowListener(this.placementId).onAdVideoError(new TPError("Unspecified error."));
    L19:
        Log.i("PangleRewardedVideo", "showAd, PAGRewardedAd == null");
        return;
    L10:
        if (this.mCallbackRouter.getShowListener(this.placementId) == null) goto L12;
        this.mCallbackRouter.getShowListener(this.placementId).onAdVideoError(new TPError("Context is not Acvitiy context"));
    L12:
        Log.i("PangleRewardedVideo", "showAd, activity == null");
    }
}
