package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3265Ed extends C3805Zn {
    public final /* synthetic */ C3264Ec A00;

    public C3265Ed(C3264Ec r1, Context r2) {
        this.A00 = r1;
        super(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn, com.facebook.ads.redexgen.X.AnonymousClass51
    public final void A0I(View r5, AnonymousClass53 r6, C30564z r7) {
        C3264Ec r1 = this.A00;
        int[] r2 = r1.A0H(r1.A00.getLayoutManager(), r5);
        int time = r2[0];
        int dy = r2[1];
        int dx = A0M(Math.max(Math.abs(time), Math.abs(dy)));
        if (dx <= 0) goto L6;
        r7.A04(time, dy, dx, this.A04);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final float A0J(DisplayMetrics r3) {
        return 100.0f / r3.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final int A0L(int r3) {
        return Math.min(100, super.A0L(r3));
    }
}
