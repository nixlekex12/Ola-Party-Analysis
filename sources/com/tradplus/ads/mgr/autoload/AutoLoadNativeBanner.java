package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.nativead.TPNativeBanner;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadNativeBanner extends AutoLoadUnit {
    private TPNativeBanner l;

    public AutoLoadNativeBanner(String r1, TPNativeBanner r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPNativeBanner r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshNativeBanner(TPNativeBanner r1) {
        this.l = r1;
    }
}
