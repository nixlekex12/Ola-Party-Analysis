package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.banner.TPBanner;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadBanner extends AutoLoadUnit {
    private TPBanner l;

    public AutoLoadBanner(String r1, TPBanner r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPBanner r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshBanner(TPBanner r1) {
        this.l = r1;
    }
}
