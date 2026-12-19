package com.tradplus.ads.fpangolin;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TouTiaoBanner extends TPBannerAdapter {
    private String mAdSize;
    private PAGBannerAd mBannerAd;
    private String mName;
    private String mPlacementId;
    private TPBannerAdImpl mTpBannerAd;
    private String payload;

    public TouTiaoBanner() {
        this.mAdSize = "1";
    }

    static /* synthetic */ void access$000(TouTiaoBanner r0, String r1) {
        r0.requestBanner(r1);
    }

    static /* synthetic */ PAGBannerAd access$102(TouTiaoBanner r0, PAGBannerAd r1) {
        r0.mBannerAd = r1;
        return r1;
    }

    static /* synthetic */ TPBannerAdImpl access$200(TouTiaoBanner r0) {
        return r0.mTpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$202(TouTiaoBanner r0, TPBannerAdImpl r1) {
        r0.mTpBannerAd = r1;
        return r1;
    }

    private PAGBannerSize calculateAdSize(String r2) {
        if (r2.equals("1") == false) goto L7;
        return PAGBannerSize.BANNER_W_320_H_50;
    L7:
        if (r2.equals("2") == false) goto L11;
        return PAGBannerSize.BANNER_W_300_H_250;
    L11:
        if (r2.equals("3") == false) goto L15;
        return PAGBannerSize.BANNER_W_728_H_90;
    L15:
        return PAGBannerSize.BANNER_W_320_H_50;
    }

    private void requestBanner(String r3) {
        PAGBannerRequest r0 = new PAGBannerRequest(calculateAdSize(this.mAdSize));
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r0.setAdString(r3);
    L5:
        PAGBannerAd.loadAd(this.mPlacementId, r0, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        PAGBannerAd r0 = this.mBannerAd;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mBannerAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        PangleInitManager.getInstance().setInitState("2");
        PangleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass3(this, r6));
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
    public void loadCustomAd(Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
    L14:
        setAdHeightAndWidthByUser(r5);
        final String r0 = this.payload;
        PangleInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this, r0));
        return;
    L7:
        if (r6.size() <= 0) goto L14;
        this.mPlacementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        if (r6.containsKey("ad_size" + this.mPlacementId) == false) goto L12;
        this.mAdSize = r6.get("ad_size" + this.mPlacementId);
    L12:
        if (r6.containsKey("name") == false) goto L14;
        this.mName = r6.get("name");
        goto L14
    }
}
