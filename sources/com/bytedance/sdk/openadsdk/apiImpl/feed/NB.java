package com.bytedance.sdk.openadsdk.apiImpl.feed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener pvs;

    public NB(PAGNativeAdLoadListener r1) {
        this.pvs = r1;
    }

    static /* synthetic */ PAGNativeAdLoadListener pvs(NB r0) {
        return r0.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGNativeAd r1) {
        pvs(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
    public void onError(final int r2, final String r3) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (r3 != null) goto L8;
        r3 = "Unknown exception.";
    L8:
        ae.pvs(new AnonymousClass1(this, r2, r3));
    }

    public void pvs(final PAGNativeAd r2) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass2(this, r2));
    }
}
