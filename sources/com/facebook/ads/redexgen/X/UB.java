package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UB extends O3 {
    public static String[] A01;
    public ImageView.ScaleType A00;

    static {
        A01 = new String[]{"ApYQLHiJfFoQxPLev3v1RnZtjL3Htxrs", "bo2sqrskjgNWasJuJCrp16cZ2XBNeh8X", "emwWE4rUfgFwy6LExYmEfzkDvXYAedhg", "bPVrpfjvf63ND9vhKC9W9DFqAg6wIvw3", "k6ukfOYu7hE0QQIPVs49Kdk3IYXWEofH", "fvCBaRVGvF6m5ZfwhdbeNg6rR0MmpiyE", "HEJk8ccdn4XKVem16EvPwrOEFwPjrKpO", "Ip6ocVLC"};
    }

    public UB(C3780Yn r1) {
        super(r1);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r5, int r6) {
        int r3 = View.MeasureSpec.getSize(r6);
        int r2 = View.MeasureSpec.getSize(r5);
        int heightSpecSize = View.MeasureSpec.getMode(r5);
        if (heightSpecSize != 1073741824) goto L13;
        int heightSpecSize2 = View.MeasureSpec.getMode(r6);
        if (heightSpecSize2 != 1073741824) goto L13;
        int heightSpecSize3 = Math.min(r2, r3);
        setMeasuredDimension(heightSpecSize3, heightSpecSize3);
    L7:
        ImageView.ScaleType r4 = this.A00;
        int widthSpecSize = A01[5].charAt(24);
        if (widthSpecSize == 121) goto L25;
        A01[1] = "60jXKIpbxaQwCHoxf9ChBAtjlKdb11wg";
        if (r4 == null) goto L26;
        super.setScaleType(r4);
        return;
    L26:
        return;
    L25:
        throw new RuntimeException();
    L13:
        int heightSpecSize4 = View.MeasureSpec.getMode(r5);
        if (heightSpecSize4 != 1073741824) goto L18;
        if (r3 <= 0) goto L17;
        r2 = Math.min(r2, r3);
    L17:
        setMeasuredDimension(r2, r2);
        goto L7
    L18:
        int heightSpecSize5 = View.MeasureSpec.getMode(r6);
        if (heightSpecSize5 != 1073741824) goto L23;
        if (r2 <= 0) goto L22;
        r3 = Math.min(r2, r3);
    L22:
        setMeasuredDimension(r3, r3);
        goto L7
    L23:
        super.onMeasure(r5, r6);
        goto L7
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r1) {
        this.A00 = r1;
    }
}
