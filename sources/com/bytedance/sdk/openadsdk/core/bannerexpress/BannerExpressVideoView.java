package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class BannerExpressVideoView extends BannerExpressView {
    public BannerExpressVideoView(@NonNull Context r1, cR r2, AdSlot r3) {
        super(r1, r2, r3);
    }

    public com.bytedance.sdk.openadsdk.multipro.icD.pvs getVideoModel() {
        NativeExpressView r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return ((NativeExpressVideoView) r0).getVideoModel();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView
    protected void pvs() {
        NativeExpressVideoView r0 = new NativeExpressVideoView(this.pvs, this.Jd, this.NB, this.Mxy);
        this.icD = r0;
        addView(r0, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener r1 = this.sUS;
        if (r1 == null) goto L6;
        setExpressInteractionListener(r1);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView
    public void pvs(cR r4, AdSlot r5) {
        NativeExpressVideoView r0 = new NativeExpressVideoView(this.pvs, r4, r5, this.Mxy);
        this.vG = r0;
        r0.setExpressInteractionListener(new AnonymousClass1(this));
        Pj.pvs(this.vG, 8);
        addView(this.vG, new ViewGroup.LayoutParams(-1, -1));
    }
}
