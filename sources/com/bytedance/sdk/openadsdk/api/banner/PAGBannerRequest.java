package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes2.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize pvs;

    public PAGBannerRequest(PAGBannerSize r1) {
        this.pvs = r1;
    }

    public PAGBannerSize getAdSize() {
        return this.pvs;
    }

    public void setAdSize(PAGBannerSize r1) {
        this.pvs = r1;
    }
}
