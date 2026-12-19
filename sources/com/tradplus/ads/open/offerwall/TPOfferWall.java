package com.tradplus.ads.open.offerwall;

import android.app.Activity;
import android.content.Context;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import com.tradplus.ads.mgr.offerwall.OfferWallMgr;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPOfferWall {
    private OfferWallAdListener a;
    private OfferWallMgr b;

    public TPOfferWall(Context r2, String r3) {
        this.b = new OfferWallMgr(r2, r3);
        AutoLoadManager.getInstance().setOfferWallAutoLoad(r3, this);
    }

    public void awardCurrency(int r2) {
        OfferWallMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.awardCurrency(r2);
        return;
    }

    public boolean entryAdScenario() {
        return this.b.entryAdScenario("");
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public void getCurrencyBalance() {
        OfferWallMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.getCurrencyBalance();
        return;
    }

    public OfferWallMgr getMgr() {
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
        OfferWallMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
    }

    public void reloadAd() {
        OfferWallMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reload();
    }

    public void setAdListener(OfferWallAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        OfferWallMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setCustomShowData(Map<String, Object> r2) {
        OfferWallMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCustomShowData(r2);
    }

    public void setLoadFailedListener(LoadFailedListener r2) {
        this.b.setLoadFailedListener(r2);
    }

    public void setOffWallBalanceListener(OffWallBalanceListener r2) {
        this.b.setOffWallBalanceListener(r2);
    }

    public void setUserId(String r2) {
        OfferWallMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.setUserId(r2);
        return;
    }

    public void showAd(Activity r2) {
        showAd(r2, "");
    }

    public void showAd(Activity r2, String r3) {
        this.b.safeShowAd(r2, r3);
    }

    public void spendCurrency(int r2) {
        OfferWallMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.spendCurrency(r2);
        return;
    }
}
