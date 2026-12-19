package com.tradplus.ads.network;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.network.splash.CPSplashAd;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPADSplashAdapter extends TPSplashAdapter {
    private String adSourceId;
    private String campaignId;
    private int countdown_time;
    private CPSplashAd cpSplashAd;
    private int direction;
    private int is_skipable;
    private long mFirstLoadTime;
    private long timeoutValue;

    public CPADSplashAdapter() {
        this.timeoutValue = 10800000;
    }

    static /* synthetic */ CPSplashAd access$000(CPADSplashAdapter r0) {
        return r0.cpSplashAd;
    }

    static /* synthetic */ long access$102(CPADSplashAdapter r0, long r1) {
        r0.mFirstLoadTime = r1;
        return r1;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        CPSplashAd r0 = this.cpSplashAd;
        if (r0 == null) goto L6;
        r0.setCpSplashAdListener(null);
        this.cpSplashAd = null;
        return;
    }

    public boolean extrasAreValid(Map<String, String> r2) {
        String r3 = r2.get("placementId");
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.length() <= 0) goto L7;
        return true;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return RequestUtils.getInstance().getCustomAs("27");
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return "27.12.3.0.1";
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public boolean isAdsTimeOut() {
        if (((System.currentTimeMillis() - this.mFirstLoadTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) <= this.timeoutValue) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return !isAdsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r9, Map<String, Object> r10, Map<String, String> r11) {
        if (extrasAreValid(r11) == false) goto L5;
        this.campaignId = r11.get("placementId");
        this.countdown_time = Integer.parseInt(r11.get("countdown"));
        this.is_skipable = Integer.parseInt(r11.get("skip"));
        this.direction = Integer.parseInt(r11.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION));
    L10:
        if (r11.containsKey("adsource_placement_id") == false) goto L12;
        this.adSourceId = r11.get("adsource_placement_id");
    L12:
        CPSplashAd r12 = new CPSplashAd(r9, this.campaignId, getAdUnitId(), this.adSourceId, this.countdown_time, this.is_skipable, this.direction);
        this.cpSplashAd = r12;
        r12.setCpSplashAdListener(new AnonymousClass2(this));
        this.cpSplashAd.load();
        return;
    L5:
        TPLoadAdapterListener r13 = this.mLoadAdapterListener;
        if (r13 == null) goto L10;
        r13.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
    }

    public void setTimeoutValue(long r1) {
        this.timeoutValue = r1;
    }

    @Override // com.tradplus.ads.base.adapter.splash.TPSplashAdapter
    public void showAd() {
        Log.i("CrossPro", "showAd: ");
        CPSplashAd r0 = this.cpSplashAd;
        if (r0 == null) goto L10;
        View r1 = r0.getSplashView(new AnonymousClass1(this));
        if (r1 == null) goto L11;
        ViewGroup r2 = this.mAdContainerView;
        if (r2 == null) goto L12;
        r2.removeAllViews();
        this.mAdContainerView.addView(r1);
        return;
    L12:
        return;
    L11:
        return;
    }
}
