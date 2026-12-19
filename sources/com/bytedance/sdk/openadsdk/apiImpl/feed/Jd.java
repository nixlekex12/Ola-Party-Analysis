package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class Jd implements PAGNativeAdData {
    private final pvs pvs;

    public Jd(pvs r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdChoicesView() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.qh();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Wyp();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.NB();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.vG();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        if (cR.NB(this.pvs.pvs) == false) goto L7;
        return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo;
    L7:
        return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.yiw();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Jd();
    }
}
