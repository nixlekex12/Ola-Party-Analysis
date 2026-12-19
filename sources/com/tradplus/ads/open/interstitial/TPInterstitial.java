package com.tradplus.ads.open.interstitial;

import android.app.Activity;
import android.content.Context;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.interstitial.InterstitialMgr;
import com.tradplus.ads.mgr.interstitial.TPCustomInterstitialAd;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPInterstitial {
    private InterstitialAdListener a;
    private InterstitialMgr b;

    public TPInterstitial(Context r2, String r3) {
        this.b = new InterstitialMgr(r2, r3);
        AutoLoadManager.getInstance().setInterstitialAutoLoad(r3, this);
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public TPCustomInterstitialAd getCustomInterstitialAd() {
        return this.b.getCustomInterstitialAd();
    }

    public Object getInterstitialAd() {
        InterstitialMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getInterstitialAd();
    }

    public InterstitialMgr getMgr() {
        return this.b;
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
        InterstitialMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
    }

    public void reloadAd() {
        InterstitialMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reload();
    }

    public void setAdListener(InterstitialAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        InterstitialMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setCustomShowData(Map<String, Object> r2) {
        InterstitialMgr r0 = this.b;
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
        InterstitialMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void showAd(Activity r2, String r3) {
        this.b.safeShowAd(r2, r3);
    }
}
