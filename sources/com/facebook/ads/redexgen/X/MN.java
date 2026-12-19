package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MN extends AdNativeComponentView {
    public static final int A01 = 0;
    public final ImageView A00;

    static {
        A01 = (int) (LD.A02 * 1.0f);
    }

    public MN(C3780Yn r4) {
        super(r4);
        MZ r2 = new MZ(r4);
        this.A00 = r2;
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LI.A04(r2, LI.A0A);
        addView(r2, new ViewGroup.LayoutParams(-1, -1));
        AbstractC3447Lo.A0M(r2, -2130706433);
        int r0 = A01;
        setPadding(r0, r0, r0, r0);
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.A00;
    }

    public ImageView getImageCardView() {
        return this.A00;
    }
}
