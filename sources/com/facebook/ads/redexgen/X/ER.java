package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ER extends ZG {
    public QB A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(NativeAdLayout r12, C3780Yn r13, NativeAd r14, JR r15) {
        O3 r8 = new O3(r13);
        MediaView r9 = new MediaView(r13);
        AdOptionsView r10 = new AdOptionsView(r13, r14, r12);
        r15.A09(r10, 28);
        this.A00 = new SH(r13, r14, r15, V2.A0L(r14.getInternalNativeAd()).A17(), r8, r9, r10);
        AbstractC3447Lo.A0M(r12, r15.A00());
        r14.registerViewForInteraction(r12, r9, r8, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        r1.gravity = 17;
        r12.addView(this.A00.getView(), r1);
    }

    public ER() {
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
