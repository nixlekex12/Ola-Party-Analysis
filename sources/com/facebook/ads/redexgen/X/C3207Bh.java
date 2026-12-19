package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3207Bh extends C3805Zn {
    public final /* synthetic */ C3206Bg A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final int A0O(View r9, int r10) {
        AbstractC30464o r2 = A08();
        if (r2.A20() == true) goto L6;
        return 0;
    L6:
        C30474p r1 = (C30474p) r9.getLayoutParams();
        return A0N(r2.A0k(r9) - r1.leftMargin, r2.A0n(r9) + r1.rightMargin, r2.A0e(), r2.A0h() - r2.A0f(), r10) + C3206Bg.A03(this.A00);
    }

    public C3207Bh(C3206Bg r1, C3780Yn r2) {
        this.A00 = r1;
        super(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final float A0J(DisplayMetrics r3) {
        return C3206Bg.A02(this.A00) / r3.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.C3805Zn
    public final PointF A0P(int r2) {
        return this.A00.A4O(r2);
    }
}
