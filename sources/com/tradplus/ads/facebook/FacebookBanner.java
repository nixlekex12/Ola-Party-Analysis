package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.BidderTokenProvider;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.common.util.Views;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookBanner extends TPBannerAdapter {
    private String mAdSize;
    private AdView mFacebookBanner;
    private String mName;
    private TPBannerAdImpl mTpBannerAd;
    private String payload;
    private String placementId;

    public FacebookBanner() {
        this.mAdSize = "1";
    }

    static /* synthetic */ void access$000(FacebookBanner r0, Context r1) {
        r0.requestAd(r1);
    }

    static /* synthetic */ AdView access$100(FacebookBanner r0) {
        return r0.mFacebookBanner;
    }

    static /* synthetic */ TPBannerAdImpl access$200(FacebookBanner r0) {
        return r0.mTpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$202(FacebookBanner r0, TPBannerAdImpl r1) {
        r0.mTpBannerAd = r1;
        return r1;
    }

    private AdSize calculateAdSize(String r2) {
        if (r2.equals("1") == false) goto L7;
        return AdSize.BANNER_HEIGHT_50;
    L7:
        if (r2.equals("2") == false) goto L11;
        return AdSize.BANNER_HEIGHT_90;
    L11:
        if (r2.equals("3") == false) goto L15;
        return AdSize.RECTANGLE_HEIGHT_250;
    L15:
        return AdSize.BANNER_HEIGHT_50;
    }

    private void requestAd(Context r4) {
        this.mFacebookBanner = new AdView(r4, this.placementId, calculateAdSize(this.mAdSize));
        AdListener r5 = new AnonymousClass2(this);
        AdView r0 = this.mFacebookBanner;
        AdView.AdViewLoadConfigBuilder r1 = r0.buildLoadAdConfig();
        if (TextUtils.isEmpty(this.payload) == false) goto L5;
        String r2 = "";
    L6:
        r0.loadAd(r1.withBid(r2).withAdListener(r5).build());
        return;
    L5:
        r2 = this.payload;
        goto L6
    }

    private boolean serverExtrasAreValid(Map<String, String> r2) {
        String r3 = r2.get("placementId");
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.length() <= 0) goto L7;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        Log.i("FacebookBanner", "clean: ");
        AdView r0 = this.mFacebookBanner;
        if (r0 == null) goto L6;
        Views.removeFromParent(r0);
        this.mFacebookBanner.destroy();
        this.mFacebookBanner = null;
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
    public void loadCustomAd(final Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (serverExtrasAreValid(r6) == false) goto L20;
        this.placementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        if (r6.containsKey("ad_size" + this.placementId) == false) goto L8;
        this.mAdSize = r6.get("ad_size" + this.placementId);
    L8:
        if (r6.containsKey("name") == false) goto L11;
        this.mName = r6.get("name");
    L11:
        if (r5.size() > 0) goto L13;
    L18:
        FacebookInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this, r4));
        return;
    L13:
        if (r5.containsKey("COPPA") == false) goto L18;
        boolean r0 = ((Boolean) r5.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r0);
        if (r0 == false) goto L18;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Third-party network failed to provide an ad."));
        return;
    L20:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }
}
