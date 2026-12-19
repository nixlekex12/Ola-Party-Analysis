package com.tradplus.ads.open.splash;

import android.content.Context;
import android.view.ViewGroup;
import com.tradplus.ads.mgr.splash.SplashMgr;
import com.tradplus.ads.mgr.splash.TPCustomSplashAd;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPSplash {
    private SplashAdListener a;
    private SplashMgr b;

    public TPSplash(Context r2, String r3) {
        this.b = new SplashMgr(r2, r3);
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public TPCustomSplashAd getCustomSplashAd() {
        SplashMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getCustomSplashAd();
    }

    public Object getSplashAd() {
        SplashMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getSplashAd();
    }

    public boolean isReady() {
        return this.b.isReady();
    }

    public void loadAd(ViewGroup r5) {
        this.b.loadAd(r5, this.a, 6, 0.0f);
    }

    public void loadAd(ViewGroup r4, float r5) {
        this.b.loadAd(r4, this.a, 6, r5);
    }

    public void onDestroy() {
        SplashMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.setAdListener(null);
        this.b.setAllAdLoadListener(null);
        this.b.setNativeAdRender(null);
    L5:
        this.a = null;
    }

    public void setAdListener(SplashAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        SplashMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setAllAdLoadListener(r2);
        return;
    }

    public void setAutoLoadCallback(boolean r2) {
        SplashMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        SplashMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setCustomParams(r2);
        return;
    }

    public void setCustomShowData(Map<String, Object> r2) {
        SplashMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setDefaultConfig(String r2) {
        this.b.setDefaultConfig(r2);
    }

    public void setDownloadListener(DownloadListener r2) {
        this.b.setDownloadListener(r2);
    }

    public void setLoadFailedListener(LoadFailedListener r2) {
        this.b.setLoadFailedListener(r2);
    }

    public void setNativeAdRender(TPNativeAdRender r2) {
        this.b.setNativeAdRender(r2);
    }

    public void setNetworkExtObj(Object r2) {
        SplashMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setNetworkExtObj(r2);
        return;
    }

    public void showAd() {
        this.b.showAd(null, null);
    }

    public void showAd(ViewGroup r3) {
        this.b.showAd(r3, null);
    }

    public void showAd(ViewGroup r2, String r3) {
        this.b.showAd(r2, r3);
    }
}
