package com.tradplus.ads.vungle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.banner.TPBannerAdImpl;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPError;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.g;
import com.vungle.ads.n;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VungleTradPlusBanner extends TPBannerAdapter {
    private final n adListener;
    private g bannerAd;
    private String mAdSize;
    private String mName;
    private TPBannerAdImpl mTpBannerAd;
    private String payload;
    private String placementId;

    public VungleTradPlusBanner() {
        this.adListener = new AnonymousClass2(this);
    }

    static /* synthetic */ void access$000(VungleTradPlusBanner r0) {
        r0.requestBanner();
    }

    static /* synthetic */ g access$100(VungleTradPlusBanner r0) {
        return r0.bannerAd;
    }

    static /* synthetic */ void access$200(VungleTradPlusBanner r0, TPError r1, String r2, String r3) {
        r0.loadFailed(r1, r2, r3);
    }

    static /* synthetic */ String access$300(VungleTradPlusBanner r0) {
        return r0.mAdSize;
    }

    static /* synthetic */ TPBannerAdImpl access$400(VungleTradPlusBanner r0) {
        return r0.mTpBannerAd;
    }

    static /* synthetic */ TPBannerAdImpl access$402(VungleTradPlusBanner r0, TPBannerAdImpl r1) {
        r0.mTpBannerAd = r1;
        return r1;
    }

    private BannerAdSize getBannerSize(String r2) {
        if (r2.equals("1") == false) goto L7;
        return BannerAdSize.BANNER;
    L7:
        if (r2.equals("2") == false) goto L11;
        return BannerAdSize.BANNER_SHORT;
    L11:
        if (r2.equals("3") == false) goto L15;
        return BannerAdSize.BANNER_LEADERBOARD;
    L15:
        if (r2.equals("0") == false) goto L19;
        return BannerAdSize.VUNGLE_MREC;
    L19:
        return BannerAdSize.BANNER;
    }

    private void loadFailed(TPError r3, String r4, String r5) {
        Log.i("VungleBanner", "loadFailed: errorCode :" + r4 + ", errorMsg :" + r5);
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.mLoadAdapterListener == null) goto L9;
        r3.setErrorCode(r4);
        r3.setErrorMessage(r5);
        this.mLoadAdapterListener.loadAdapterLoadFailed(r3);
        return;
    }

    private void requestBanner() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        TPLoadAdapterListener r1 = this.mLoadAdapterListener;
        if (r1 == null) goto L14;
        r1.loadAdapterLoadFailed(new TPError("Context is not Acvitiy context"));
        return;
    L14:
        return;
    L8:
        g r2 = new g(r0, this.placementId, getBannerSize(this.mAdSize));
        this.bannerAd = r2;
        r2.setAdListener(this.adListener);
        g r3 = this.bannerAd;
        if (TextUtils.isEmpty(this.payload) == false) goto L11;
        String r4 = null;
    L12:
        r3.load(r4);
        return;
    L11:
        r4 = this.payload;
        goto L12
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        g r0 = this.bannerAd;
        if (r0 == null) goto L6;
        r0.finishAd();
        this.bannerAd.setAdListener(null);
        this.bannerAd = null;
        return;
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
    public void loadCustomAd(Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
    L18:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r6.size() <= 0) goto L18;
        this.placementId = r6.get("placementId");
        this.payload = r6.get("Bidding-Payload");
        this.mName = r6.get("name");
        if (r6.get("ad_size" + this.placementId) != null) goto L11;
        String r0 = "1";
    L15:
        this.mAdSize = r0;
    L16:
        Log.i("VungleBanner", "BannerSize: " + this.mAdSize + ". '1' means ad size will be 320 * 50 , '2' means ad size will be 300*50 , '3' means ad size will be 728* 90 only for tablets,'0' means ad size will be 300 * 250");
        VungleInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this));
        return;
    L11:
        if ("0".equals(r6.get("ad_size" + this.placementId)) == false) goto L13;
        this.mAdSize = "0";
        goto L16
    L13:
        r0 = r6.get("ad_size" + this.placementId);
        goto L15
    }
}
