package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.NativeAdLayoutApi;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZG extends C30575a implements NativeAdLayoutApi {
    public int A00;
    public int A01;
    public View A02;
    public NativeAdLayout A03;

    public ZG() {
        this.A01 = 0;
        this.A00 = 0;
    }

    public final void A02() {
        AbstractC3447Lo.A0T(this.A03);
        this.A03.removeView(this.A02);
        this.A02 = null;
    }

    public final void A03(AbstractC3473Mo r3) {
        this.A02 = r3;
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AbstractC3447Lo.A0T(this.A03);
        this.A03.addView(this.A02);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.NativeAdLayoutApi
    public final void initialize(NativeAdLayout r1) {
        this.A03 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.A00 <= 0) goto L8;
        int r0 = this.A03.getMeasuredWidth();
        int r1 = this.A00;
        if (r0 <= r1) goto L8;
        setMeasuredDimension(r1, this.A03.getMeasuredHeight());
        return;
    L8:
        int r2 = this.A03.getMeasuredWidth();
        int r5 = this.A01;
        if (r2 >= r5) goto L11;
        setMeasuredDimension(r5, this.A03.getMeasuredHeight());
        return;
    }

    @Override // com.facebook.ads.internal.api.NativeAdLayoutApi
    public final void setMaxWidth(int r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdLayoutApi
    public final void setMinWidth(int r1) {
        this.A01 = r1;
    }
}
