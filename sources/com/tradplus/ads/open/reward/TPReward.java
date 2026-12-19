package com.tradplus.ads.open.reward;

import android.app.Activity;
import android.content.Context;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.reward.RewardMgr;
import com.tradplus.ads.mgr.reward.TPCustomRewardAd;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.RewardAdExListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPReward {
    private RewardAdListener a;
    private RewardMgr b;

    public TPReward(Context r2, String r3) {
        this.b = new RewardMgr(r2, r3);
        AutoLoadManager.getInstance().setRewardAutoLoad(r3, this);
    }

    public void clearCacheAd() {
        RewardMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.clearCacheAd();
        return;
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public TPCustomRewardAd getCustomRewardAd() {
        return this.b.getCustomRewardAd();
    }

    public RewardMgr getMgr() {
        return this.b;
    }

    public Object getRewardAd() {
        RewardMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getRewardAd();
    }

    public boolean isReady() {
        return this.b.isReady();
    }

    public void loadAd() {
        this.b.loadAd(this.a, 6, 0.0f);
    }

    public void loadAd(float r4) {
        this.b.loadAd(this.a, 6, r4);
    }

    public void onDestroy() {
        RewardMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
    }

    public void reloadAd() {
        RewardMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reload();
    }

    public void setAdListener(RewardAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        RewardMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setCustomShowData(Map<String, Object> r2) {
        RewardMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDownloadListener(DownloadListener r2) {
        this.b.setDownloadListener(r2);
    }

    public void setLoadFailedListener(LoadFailedListener r2) {
        this.b.setLoadFailedListener(r2);
    }

    public void setNetworkExtObj(Object r2) {
        RewardMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void setRewardAdExListener(RewardAdExListener r2) {
        this.b.setRewardAdExListener(r2);
    }

    public void showAd(Activity r2, String r3) {
        this.b.safeShowAd(r2, r3);
    }
}
