package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZE extends C30143h {
    public static String[] A01;
    public int A00;

    static {
        A01 = new String[]{"OZnJYNnF6iNpWafuL0M1gR4fftLtNKLH", "jp3I09eVvza8VUO8I2V9bgD0uqoo2eoT", "o0dN6TNbDPM1OFHwgByg4fes3ij5f0X", "koNydS70AznyGH22QswPXmmCOWqgW7Lp", "FfQJA5dgq067zFURnAgi95yx0TDwU15M", "ldbJEvhnHaVxGyPD7qN3mcBmJCgMtAqs", "ixVhzklDdFphFwHpdcaKVfByjOKIZSaQ", "Bo7wQ6HJBqNsqngGB"};
    }

    public ZE(Context r2) {
        super(r2);
        this.A00 = 0;
    }

    private void A00(int r1) {
        this.A00 = r1;
    }

    public static /* synthetic */ void A01(ZE r0, int r1) {
        r0.A00(r1);
    }

    @Override // com.facebook.ads.redexgen.X.C30143h, android.view.View
    public final void onMeasure(int r7, int r8) {
        int h = this.A00;
        int r4 = 0;
    L3:
        int r5 = getChildCount();
        String[] r2 = A01;
        String r1 = r2[4];
        String r3 = r2[0];
        int i = r1.charAt(3);
        int height = r3.charAt(3);
        if (i != height) goto L6;
        A01[2] = "oQM5as2Hx349sp";
        if (r4 >= r5) goto L18;
        View r6 = getChildAt(r4);
        int height2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        r6.measure(r7, height2);
        int i2 = A01[3].charAt(2);
        if (i2 == 78) goto L15;
        int height3 = r6.getMeasuredHeight();
        if (height3 <= h) goto L14;
    L13:
        h = height3;
    L14:
        r4 = r4 + 1;
        goto L3
    L15:
        A01[7] = "8uJesuWryF1bocGxs";
        height3 = r6.getMeasuredHeight();
        if (height3 <= h) goto L14;
    L18:
        int height4 = View.MeasureSpec.makeMeasureSpec(h, 1073741824);
        super.onMeasure(r7, height4);
        return;
    L6:
        throw new RuntimeException();
    }
}
