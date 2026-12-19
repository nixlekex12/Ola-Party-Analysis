package com.tp.ads.adx;

import android.view.View;
import android.view.ViewGroup;
import com.tp.adx.open.TPInnerMediaVideo;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdxMediaVideoAd extends TPBaseAd {
    private TPInnerMediaVideo tpInnerMediaVideo;

    public AdxMediaVideoAd(TPInnerMediaVideo r1) {
        this.tpInnerMediaVideo = r1;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
        TPInnerMediaVideo r0 = this.tpInnerMediaVideo;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        return 0;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        return this.tpInnerMediaVideo;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public TPNativeAdView getTPNativeView() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void pause() {
        TPInnerMediaVideo r0 = this.tpInnerMediaVideo;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r1, ArrayList<View> r2) {
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void resume() {
        TPInnerMediaVideo r0 = this.tpInnerMediaVideo;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void start() {
        TPInnerMediaVideo r0 = this.tpInnerMediaVideo;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
