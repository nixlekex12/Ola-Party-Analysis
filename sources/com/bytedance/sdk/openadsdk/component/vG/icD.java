package com.bytedance.sdk.openadsdk.component.vG;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener pvs;

    public icD(PAGInterstitialAdLoadListener r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGInterstitialAd r1) {
        pvs(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
    public void onError(final int r2, final String r3) {
        if (this.pvs == null) goto L6;
        ae.pvs(new AnonymousClass1(this, r2, r3));
        return;
    }

    public void pvs(final PAGInterstitialAd r2) {
        if (this.pvs == null) goto L6;
        ae.pvs(new AnonymousClass2(this, r2));
        return;
    }
}
