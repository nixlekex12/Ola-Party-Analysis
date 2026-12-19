package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.offerwall.TPOfferWall;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadOfferWall extends AutoLoadUnit {
    private TPOfferWall l;

    public AutoLoadOfferWall(String r1, TPOfferWall r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPOfferWall r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshOfferWall(TPOfferWall r1) {
        this.l = r1;
    }
}
