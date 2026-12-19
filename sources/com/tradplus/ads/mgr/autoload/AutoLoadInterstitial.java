package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.interstitial.TPInterstitial;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadInterstitial extends AutoLoadUnit {
    private TPInterstitial l;

    public AutoLoadInterstitial(String r1, TPInterstitial r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPInterstitial r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshTpInterstitial(TPInterstitial r1) {
        this.l = r1;
    }
}
