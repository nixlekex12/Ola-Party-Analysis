package com.tradplus.ads.network;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.network.rewardvideo.CPRewardVideoAd;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPADRewardVideoAdapter extends TPRewardAdapter {
    private String adSourceId;
    private String campaignId;
    private CPRewardVideoAd cpRewardVideoAd;
    private int direction;
    private boolean isReward;
    private long mFirstLoadTime;
    private long timeoutValue;

    public CPADRewardVideoAdapter() {
        this.timeoutValue = 10800000;
    }

    static /* synthetic */ boolean access$000(CPADRewardVideoAdapter r0) {
        return r0.isReward;
    }

    static /* synthetic */ boolean access$002(CPADRewardVideoAdapter r0, boolean r1) {
        r0.isReward = r1;
        return r1;
    }

    static /* synthetic */ CPRewardVideoAd access$100(CPADRewardVideoAdapter r0) {
        return r0.cpRewardVideoAd;
    }

    static /* synthetic */ long access$202(CPADRewardVideoAdapter r0, long r1) {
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

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter, com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        super.clean();
        CPRewardVideoAd r0 = this.cpRewardVideoAd;
        if (r0 == null) goto L6;
        r0.setCpRewardVideoAdListener(null);
        this.cpRewardVideoAd = null;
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

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public boolean isAdsTimeOut() {
        if (((System.currentTimeMillis() - this.mFirstLoadTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) <= this.timeoutValue) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        CPRewardVideoAd r0 = this.cpRewardVideoAd;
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
    public void loadCustomAd(Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (extrasAreValid(r5) == false) goto L5;
        this.campaignId = r5.get("placementId");
    L10:
        if (r5.containsKey("adsource_placement_id") == false) goto L12;
        this.adSourceId = r5.get("adsource_placement_id");
    L12:
        Object r6 = r4.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        if (r6 == null) goto L15;
        this.direction = Integer.parseInt(String.valueOf(r6));
    L15:
        CPRewardVideoAd r7 = new CPRewardVideoAd(r3, this.campaignId, getAdUnitId(), this.adSourceId);
        this.cpRewardVideoAd = r7;
        r7.setCpRewardVideoAdListener(new AnonymousClass1(this));
        this.cpRewardVideoAd.setDirection(this.direction);
        this.cpRewardVideoAd.load();
        return;
    L5:
        TPLoadAdapterListener r0 = this.mLoadAdapterListener;
        if (r0 == null) goto L10;
        r0.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    public void setTimeoutValue(long r1) {
        this.timeoutValue = r1;
    }

    @Override // com.tradplus.ads.base.adapter.reward.TPRewardAdapter
    public void showAd() {
        CPRewardVideoAd r0 = this.cpRewardVideoAd;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }
}
