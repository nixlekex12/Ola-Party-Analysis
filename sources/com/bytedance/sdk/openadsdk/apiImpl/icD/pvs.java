package com.bytedance.sdk.openadsdk.apiImpl.icD;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements PAGInterstitialAdLoadListener {
    private final PAGInterstitialAdLoadListener pvs;

    public pvs(PAGInterstitialAdLoadListener r1) {
        this.pvs = r1;
    }

    static /* synthetic */ PAGInterstitialAdLoadListener pvs(pvs r0) {
        return r0.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGInterstitialAd r1) {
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

    public void pvs(final PAGInterstitialAd r2) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass2(this, r2));
    }
}
