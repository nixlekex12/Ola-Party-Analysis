package com.tradplus.crosspro.network.open;

import android.content.Context;
import android.widget.FrameLayout;
import com.tradplus.crosspro.network.banner.CPBannerAdListener;
import com.tradplus.crosspro.network.banner.CPBannerMgr;

/* JADX INFO: loaded from: classes4.dex */
public class CPBannerAd extends FrameLayout {
    private CPBannerMgr cpBannerMgr;

    public CPBannerAd(Context r8, String r9, String r10, String r11) {
        super(r8);
        this.cpBannerMgr = new CPBannerMgr(r8, this, r9, r10, r11);
    }

    public void loadAd() {
        CPBannerMgr r0 = this.cpBannerMgr;
        if (r0 == null) goto L6;
        r0.load();
        return;
    }

    public void onDestroy() {
        CPBannerMgr r0 = this.cpBannerMgr;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    public void setAdListener(CPBannerAdListener r2) {
        CPBannerMgr r0 = this.cpBannerMgr;
        if (r0 == null) goto L6;
        r0.setCPBannerAdListener(r2);
        return;
    }
}
