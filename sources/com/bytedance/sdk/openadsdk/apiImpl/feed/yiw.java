package com.bytedance.sdk.openadsdk.apiImpl.feed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class yiw implements sUS {
    private final PAGNativeAdInteractionListener pvs;

    public yiw(PAGNativeAdInteractionListener r1) {
        this.pvs = r1;
    }

    static /* synthetic */ PAGNativeAdInteractionListener pvs(yiw r0) {
        return r0.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.sUS
    public boolean icD() {
        if (this.pvs == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        ae.pvs(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.sUS
    public void pvs() {
        ae.pvs(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.sUS
    public void pvs(PAGNativeAd r1) {
        ae.pvs(new AnonymousClass2(this));
    }
}
