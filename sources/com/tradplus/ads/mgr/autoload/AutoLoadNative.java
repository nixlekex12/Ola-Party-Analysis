package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.nativead.TPNative;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadNative extends AutoLoadUnit {
    private TPNative l;

    public AutoLoadNative(String r1, TPNative r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPNative r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshNative(TPNative r1) {
        this.l = r1;
    }
}
