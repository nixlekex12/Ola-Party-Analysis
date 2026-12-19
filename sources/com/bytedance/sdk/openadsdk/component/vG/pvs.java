package com.bytedance.sdk.openadsdk.component.vG;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements com.bytedance.sdk.openadsdk.apiImpl.icD.icD {
    private final PAGInterstitialAdInteractionListener pvs;

    public pvs(PAGInterstitialAdInteractionListener r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.icD.icD
    public void icD() {
        PAGInterstitialAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdDismissed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.icD.icD
    public void pvs() {
        PAGInterstitialAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdShowed();
        return;
    }
}
