package com.tradplus.ads.open.interactive;

import android.content.Context;
import android.view.View;
import com.tradplus.ads.mgr.interactive.InterActiveMgr;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPInterActive {
    private InterActiveAdListener a;
    private InterActiveMgr b;

    public TPInterActive(Context r2, String r3) {
        this.b = new InterActiveMgr(r2, r3);
    }

    public View getInterActiveAd() {
        InterActiveMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getInterActiveAd();
    }

    public InterActiveMgr getMgr() {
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
        InterActiveMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
    }

    public void setAdListener(InterActiveAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        InterActiveMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setCustomShowData(Map<String, Object> r2) {
        InterActiveMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void showAd(String r2) {
        this.b.showAd(r2);
    }
}
