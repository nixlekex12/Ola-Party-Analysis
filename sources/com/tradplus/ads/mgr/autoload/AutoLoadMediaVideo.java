package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.open.mediavideo.TPMediaVideo;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadMediaVideo extends AutoLoadUnit {
    private TPMediaVideo l;

    public AutoLoadMediaVideo(String r1, TPMediaVideo r2, boolean r3) {
        super(r1, r3);
        this.l = r2;
    }

    @Override // com.tradplus.ads.mgr.autoload.AutoLoadUnit
    public void loadAd(int r2) {
        TPMediaVideo r0 = this.l;
        if (r0 == null) goto L6;
        r0.getMgr().loadAd(r2);
        return;
    }

    public void refreshMediaVideo(TPMediaVideo r1) {
        this.l = r1;
    }
}
