package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.BidderTokenProvider;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookInterstitial extends TPInterstitialAdapter {
    private final InterstitialAdListener interstitialAdListener;
    private InterstitialAd mFacebookInterstitial;
    private String mName;
    private String payload;
    private String placementId;

    public FacebookInterstitial() {
        this.interstitialAdListener = new AnonymousClass2(this);
    }

    static /* synthetic */ void access$000(FacebookInterstitial r0, Context r1) {
        r0.requestAd(r1);
    }

    static /* synthetic */ InterstitialAd access$100(FacebookInterstitial r0) {
        return r0.mFacebookInterstitial;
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

    private void requestAd(Context r3) {
        InterstitialAd r0 = new InterstitialAd(r3, this.placementId);
        this.mFacebookInterstitial = r0;
        InterstitialAd.InterstitialAdLoadConfigBuilder r4 = r0.buildLoadAdConfig().withAdListener(this.interstitialAdListener);
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r1 = "";
    L6:
        r4.withBid(r1);
        this.mFacebookInterstitial.loadAd(r4.build());
        return;
    L5:
        r1 = this.payload;
        goto L6
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        InterstitialAd r0 = this.mFacebookInterstitial;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mFacebookInterstitial = null;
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
        if (this.mFacebookInterstitial != null) goto L5;
        return false;
    L5:
        if (isAdsTimeOut() == false) goto L7;
        return false;
    L7:
        if (this.mFacebookInterstitial.isAdInvalidated() == true) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (extrasAreValid(r6) == false) goto L17;
        this.placementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        if (r6.containsKey("name") == false) goto L8;
        this.mName = r6.get("name");
    L8:
        if (r5.size() > 0) goto L10;
    L15:
        FacebookInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this, r4));
        return;
    L10:
        if (r5.containsKey("COPPA") == false) goto L15;
        boolean r0 = ((Boolean) r5.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r0);
        if (r0 == false) goto L15;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Third-party network failed to provide an ad."));
        return;
    L17:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        InterstitialAd r0 = this.mFacebookInterstitial;
        if (r0 != null) goto L5;
    L7:
        Log.i("FacebookInterstitial", "Tried to show a Facebook interstitial ad before it finished loading. Please try again.");
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L10;
        r1.onAdVideoError(new TPError("Didn't find valid adv.Show Failed"));
        return;
    L10:
        Log.i("FacebookInterstitial", "Interstitial listener not instantiated. Please load interstitial again.");
        return;
    L5:
        if (r0.isAdLoaded() == false) goto L7;
        this.mFacebookInterstitial.show();
    }
}
