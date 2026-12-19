package com.tradplus.ads.inmobix;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiInterstitialVideo extends TPRewardAdapter {
    private boolean alwaysRewardUser;
    private boolean hasGrantedReward;
    private InMobiInterstitial inmobiInterstitialVideo;
    private InterstitialAdEventListener interstitialAdEventListener;
    private String mName;
    private String mPlacementId;
    private String payload;

    public InmobiInterstitialVideo() {
        this.interstitialAdEventListener = new AnonymousClass2(this);
    }

    static /* synthetic */ InMobiInterstitial access$000(InmobiInterstitialVideo r0) {
        return r0.inmobiInterstitialVideo;
    }

    static /* synthetic */ void access$100(InmobiInterstitialVideo r0) {
        r0.requestInmobiBiddingIntertitial();
    }

    static /* synthetic */ void access$200(InmobiInterstitialVideo r0, Context r1) {
        r0.requestInMobiInterstitialVideo(r1);
    }

    static /* synthetic */ boolean access$300(InmobiInterstitialVideo r0) {
        return r0.hasGrantedReward;
    }

    static /* synthetic */ boolean access$302(InmobiInterstitialVideo r0, boolean r1) {
        r0.hasGrantedReward = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(InmobiInterstitialVideo r0) {
        return r0.alwaysRewardUser;
    }

    private boolean extrasAreValid(Map<String, String> r2) {
        return r2.containsKey("placementId");
    }

    private void requestInMobiInterstitialVideo(Context r5) {
        long r0 = Long.parseLong(this.mPlacementId);     // Catch: Throwable -> L11
        this.inmobiInterstitialVideo = new InMobiInterstitial(r5, r0, this.interstitialAdEventListener);
        Map<String, String> r6 = InmobiInitManager.getInstance().getParameters();
        if (r6 == null) goto L7;
        this.inmobiInterstitialVideo.setExtras(r6);
    L7:
        if (TextUtils.isEmpty(this.payload) == false) goto L9;
        this.inmobiInterstitialVideo.load();
        return;
    L9:
        this.inmobiInterstitialVideo.load(this.payload.getBytes());
        return;
    L11:
        TPLoadAdapterListener r7 = this.mLoadAdapterListener;
        if (r7 == null) goto L18;
        r7.loadAdapterLoadFailed(new TPError("Third-party network SDK failed to init"));
        return;
    }

    private void requestInmobiBiddingIntertitial() {
        this.inmobiInterstitialVideo.setListener(this.interstitialAdEventListener);
        Map<String, String> r0 = InmobiInitManager.getInstance().getParameters();
        if (r0 == null) goto L5;
        this.inmobiInterstitialVideo.setExtras(r0);
    L5:
        this.inmobiInterstitialVideo.getPreloadManager().load();
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        if (this.inmobiInterstitialVideo == null) goto L6;
        this.inmobiInterstitialVideo = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        InmobiInitManager.getInstance().setInitState("2");
        InmobiInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass5(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getC2SBidding(final Context r9, final Map<String, Object> r10, final Map<String, String> r11, final TPBaseAdapter.OnC2STokenListener r12) {
        InmobiInitManager.getInstance().initSDK(r9, r10, r11, new AnonymousClass3(this, r9, r10, r11, r12));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "InMobi";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InMobiSdk.getVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        InMobiInterstitial r0 = this.inmobiInterstitialVideo;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.isReady() == false) goto L9;
        if (isAdsTimeOut() == true) goto L9;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (this.mLoadAdapterListener != null) goto L6;
        return;
    L6:
        if (extrasAreValid(r5) == false) goto L19;
        this.mPlacementId = r5.get("placementId");
        this.payload = r5.get("Bidding-Payload");
        if (TextUtils.isEmpty(r5.get("always_reward")) == true) goto L15;
        boolean r1 = true;
        if (Integer.parseInt(r5.get("always_reward")) == 1) goto L13;
        r1 = false;
    L13:
        this.alwaysRewardUser = r1;
    L15:
        if (r5.containsKey("name") == false) goto L17;
        this.mName = r5.get("name");
    L17:
        InmobiInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r3));
        return;
    L19:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    public void requestBid(Context r3, Map<String, Object> r4, Map<String, String> r5, final TPBaseAdapter.OnC2STokenListener r6) {
        if (extrasAreValid(r5) == false) goto L14;
        this.mPlacementId = r5.get("placementId");
    L14:
        long r7 = Long.parseLong(this.mPlacementId);     // Catch: Throwable -> L11
        this.inmobiInterstitialVideo = new InMobiInterstitial(r3, r7, new AnonymousClass4(this, r6));
        Map<String, String> r8 = InmobiInitManager.getInstance().getParameters();
        if (r8 == null) goto L9;
        this.inmobiInterstitialVideo.setExtras(r8);
    L9:
        this.inmobiInterstitialVideo.getPreloadManager().preload();
        return;
    L11:
        th = move-exception;
        r6.onC2SBiddingFailed("", th.getMessage());
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        InMobiInterstitial r0 = this.inmobiInterstitialVideo;
        if (r0 != null) goto L9;
        if (this.mShowListener == null) goto L16;
        TPError r1 = new TPError("Unspecified error.");
        r1.setErrorMessage("showAd,but inmobiInterstitialVideo == null");
        this.mShowListener.onAdVideoError(r1);
        return;
    L16:
        return;
    L9:
        if (r0.isReady() == false) goto L11;
        this.inmobiInterstitialVideo.show();
        return;
    L11:
        if (this.mShowListener == null) goto L17;
        TPError r2 = new TPError("5");
        r2.setErrorMessage("showAd,but inmobiInterstitialVideo not Ready");
        this.mShowListener.onAdVideoError(r2);
        return;
    }
}
