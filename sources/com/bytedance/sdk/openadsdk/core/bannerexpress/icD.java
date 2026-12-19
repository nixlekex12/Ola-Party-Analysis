package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements PAGBannerAdWrapperListener {
    private final PAGBannerAdInteractionListener pvs;

    public icD(PAGBannerAdInteractionListener r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGBannerAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdDismissed() {
        PAGBannerAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdDismissed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdShow(View r1, int r2) {
        PAGBannerAdInteractionListener r3 = this.pvs;
        if (r3 == null) goto L6;
        r3.onAdShowed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderFail(View r1, String r2, int r3) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderSuccess(View r1, float r2, float r3) {
    }
}
