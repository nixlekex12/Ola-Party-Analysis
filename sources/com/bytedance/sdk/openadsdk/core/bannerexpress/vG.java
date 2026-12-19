package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends pvs {
    public vG(Context r1, cR r2, AdSlot r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.pvs
    public void pvs(Context r2, cR r3, AdSlot r4) {
        BannerExpressVideoView r0 = new BannerExpressVideoView(r2, r3, r4);
        this.pvs = r0;
        r0.addOnAttachStateChangeListener(this.sUS);
    }

    public com.bytedance.sdk.openadsdk.multipro.icD.pvs vG() {
        BannerExpressView r0 = this.pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return ((BannerExpressVideoView) r0).getVideoModel();
    }
}
