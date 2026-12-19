package com.tradplus.ads.google;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerInterstital extends TPInterstitialAdapter {
    private AdManagerInterstitialAd mAdManagerInterstitialAd;
    private Integer mVideoMute;
    private String name;
    private String placementId;
    private AdManagerAdRequest request;

    public AdManagerInterstital() {
        this.mVideoMute = 0;
    }

    static /* synthetic */ Integer access$000(AdManagerInterstital r0) {
        return r0.mVideoMute;
    }

    static /* synthetic */ void access$100(AdManagerInterstital r0, Context r1) {
        r0.requestInterstitial(r1);
    }

    static /* synthetic */ AdManagerInterstitialAd access$202(AdManagerInterstital r0, AdManagerInterstitialAd r1) {
        r0.mAdManagerInterstitialAd = r1;
        return r1;
    }

    private void requestInterstitial(Context r4) {
        AdManagerInterstitialAd.load(r4, this.placementId, this.request, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        AdManagerInterstitialAd r0 = this.mAdManagerInterstitialAd;
        if (r0 == null) goto L6;
        r0.setFullScreenContentCallback(null);
        this.mAdManagerInterstitialAd = null;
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
    L17:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r10.size() <= 0) goto L17;
        this.placementId = r10.get("placementId");
        this.name = r10.get("name");
        if (r9 != null) goto L11;
    L15:
        this.request = AdManagerInit.getInstance().getAdmobAdRequest(r9, r10, null, null);
        AdManagerInit.getInstance().initSDK(r8, this.request, r9, r10, new AnonymousClass1(this, r8));
        return;
    L11:
        if (r9.size() <= 0) goto L15;
        if (r9.containsKey("video_admob_mute") == false) goto L15;
        this.mVideoMute = Integer.valueOf(((Integer) r9.get("video_admob_mute")).intValue());
        goto L15
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        if (r0 != null) goto L8;
        TPShowAdapterListener r1 = this.mShowListener;
        if (r1 == null) goto L16;
        r1.onAdVideoError(new TPError("Context is not Acvitiy context"));
        return;
    L16:
        return;
    L8:
        AdManagerInterstitialAd r2 = this.mAdManagerInterstitialAd;
        if (r2 != null) goto L14;
        TPShowAdapterListener r3 = this.mShowListener;
        if (r3 == null) goto L17;
        r3.onAdVideoError(new TPError("Unspecified error."));
        return;
    L17:
        return;
    L14:
        r2.setFullScreenContentCallback(new AnonymousClass3(this));
        this.mAdManagerInterstitialAd.show(r0);
    }
}
