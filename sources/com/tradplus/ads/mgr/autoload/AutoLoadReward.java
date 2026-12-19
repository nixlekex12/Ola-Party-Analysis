package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.reward.TPReward;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadReward extends AutoLoadUnit {
    private TPReward l;

    public AutoLoadReward(String r1, TPReward r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPReward r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshReward(TPReward r1) {
        this.l = r1;
    }
}
