package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeBannerAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EZ extends ZG {
    public QB A00;

    public EZ() {
    }

    public final void A04(C3780Yn r11, NativeBannerAd r12, JR r13, NativeAdLayout r14) {
        MediaView r8 = new MediaView(r14.getContext());
        AdOptionsView r9 = new AdOptionsView(r14.getContext(), r12, r14);
        r13.A09(r9, 20);
        this.A00 = new SI(r11, r12, r13, V2.A0L(r12.getInternalNativeAd()).A17(), r8, r9);
        AbstractC3447Lo.A0M(r14, r13.A00());
        r12.registerViewForInteraction(r14, r8, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(-1, -1);
        contentParams.gravity = 17;
        r14.addView(this.A00.getView(), contentParams);
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
