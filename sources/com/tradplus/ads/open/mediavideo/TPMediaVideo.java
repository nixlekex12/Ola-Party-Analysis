package com.tradplus.ads.open.mediavideo;

import android.content.Context;
import android.view.ViewGroup;
import com.tradplus.ads.base.adapter.mediavideo.TPMediaVideoAdapter;
import com.tradplus.ads.mgr.mediavideo.MediaVideoMgr;
import com.tradplus.ads.mgr.mediavideo.TPCustomMediaVideoAd;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.LoadFailedListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPMediaVideo {
    private MediaVideoAdListener a;
    private MediaVideoMgr b;

    public TPMediaVideo(Context r2, String r3) {
        this.b = new MediaVideoMgr(r2, r3);
    }

    public void clearCacheAd() {
        MediaVideoMgr r0 = this.b;
        if (r0 == null) goto L6;
        r0.clearCacheAd();
        return;
    }

    public boolean entryAdScenario(String r2) {
        return this.b.entryAdScenario(r2);
    }

    public MediaVideoMgr getMgr() {
        return this.b;
    }

    public TPCustomMediaVideoAd getVideoAd() {
        MediaVideoMgr r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getVideoAd();
    }

    public boolean isReady() {
        MediaVideoMgr r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isReady();
    }

    public void loadAd(ViewGroup r7, Object r8) {
        this.b.loadAd(r7, r8, this.a, 6, 0.0f);
    }

    public void loadAd(ViewGroup r7, Object r8, float r9) {
        this.b.loadAd(r7, r8, this.a, 6, r9);
    }

    public void onDestroy() {
        MediaVideoMgr r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.a = null;
    }

    public void setAdListener(MediaVideoAdListener r2) {
        this.a = r2;
        this.b.setAdListener(r2);
    }

    public void setAllAdLoadListener(LoadAdEveryLayerListener r2) {
        this.b.setAllAdLoadListener(r2);
    }

    public void setAutoLoadCallback(boolean r2) {
        MediaVideoMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAutoLoadCallback(r2);
    }

    public void setCustomParams(Map<String, Object> r2) {
        this.b.setCustomParams(r2);
    }

    public void setIMAEventListener(TPMediaVideoAdapter.OnIMAEventListener r2) {
        MediaVideoMgr r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setIMAEventListener(r2);
    }

    public void setLoadFailedListener(LoadFailedListener r2) {
        this.b.setLoadFailedListener(r2);
    }
}
