package com.tradplus.ads.network;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.network.interstitial.CPInterstitialAd;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPADInterstitialAdapter extends TPInterstitialAdapter {
    private String adSourceId;
    private String campaignId;
    private CPInterstitialAd cpInterstitialAd;
    private int direction;
    private int full_screen;
    private long mFirstLoadTime;
    private long timeoutValue;

    public CPADInterstitialAdapter() {
        this.timeoutValue = 10800000;
    }

    static /* synthetic */ CPInterstitialAd access$000(CPADInterstitialAdapter r0) {
        return r0.cpInterstitialAd;
    }

    static /* synthetic */ long access$102(CPADInterstitialAdapter r0, long r1) {
        r0.mFirstLoadTime = r1;
        return r1;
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

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        CPInterstitialAd r0 = this.cpInterstitialAd;
        if (r0 == null) goto L6;
        r0.setCpRewardVideoAdListener(null);
        this.cpInterstitialAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return RequestUtils.getInstance().getCustomAs("27");
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return null;
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public boolean isAdsTimeOut() {
        if (((System.currentTimeMillis() - this.mFirstLoadTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) <= this.timeoutValue) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        CPInterstitialAd r0 = this.cpInterstitialAd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isReady() == true) goto L7;
        return false;
    L7:
        if (isAdsTimeOut() == true) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r7, Map<String, Object> r8, Map<String, String> r9) {
        if (extrasAreValid(r9) == false) goto L5;
        this.campaignId = r9.get("placementId");
    L10:
        if (r9.containsKey("adsource_placement_id") == false) goto L12;
        this.adSourceId = r9.get("adsource_placement_id");
        this.full_screen = Integer.parseInt(r9.get("full_screen_type"));
    L12:
        Object r10 = r8.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        if (r10 == null) goto L15;
        this.direction = Integer.parseInt(String.valueOf(r10));
    L15:
        CPInterstitialAd r11 = new CPInterstitialAd(r7, this.campaignId, getAdUnitId(), this.adSourceId, this.full_screen);
        this.cpInterstitialAd = r11;
        r11.setCpRewardVideoAdListener(new AnonymousClass1(this));
        this.cpInterstitialAd.setDirection(this.direction);
        this.cpInterstitialAd.load();
        return;
    L5:
        TPLoadAdapterListener r0 = this.mLoadAdapterListener;
        if (r0 == null) goto L10;
        r0.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    public void setTimeoutValue(long r1) {
        this.timeoutValue = r1;
    }

    @Override // com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter
    public void showAd() {
        CPInterstitialAd r0 = this.cpInterstitialAd;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }
}
