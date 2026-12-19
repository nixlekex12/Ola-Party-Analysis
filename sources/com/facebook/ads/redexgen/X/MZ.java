package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MZ extends ImageView {
    public static String[] A01;
    public ImageView.ScaleType A00;

    static {
        A01 = new String[]{"", "xAgTXbjVi62PdicRvipr2yH2TBkp", "gkbD2s1xpJQg4uStKBrjHXnqoYLvnFUr", "soe6jIArtiQ", "3Vk7uiWTp4D98Qq5DBFXHdZ3JTbv3qUy", "5FE99nP0vOH07stjGxCxhCer", "JVbWipYt4YB", ""};
    }

    public MZ(C3780Yn r1) {
        super(r1);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r8, int r9) {
        int r5 = View.MeasureSpec.getSize(r9);
        int r4 = View.MeasureSpec.getSize(r8);
        int heightSpecSize = View.MeasureSpec.getMode(r8);
        if (heightSpecSize != 1073741824) goto L13;
        int r6 = View.MeasureSpec.getMode(r9);
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[5];
        int widthSpecSize = r1.length();
        int heightSpecSize2 = r0.length();
        if (widthSpecSize == heightSpecSize2) goto L25;
        String[] r3 = A01;
        r3[6] = "LPpzUfvPRnl";
        r3[3] = "8xYze5Yy4ig";
        if (r6 != 1073741824) goto L13;
        int heightSpecSize3 = Math.min(r4, r5);
        setMeasuredDimension(heightSpecSize3, heightSpecSize3);
    L9:
        ImageView.ScaleType r7 = this.A00;
        if (r7 == null) goto L26;
        super.setScaleType(r7);
        return;
    L26:
        return;
    L25:
        throw new RuntimeException();
    L13:
        int heightSpecSize4 = View.MeasureSpec.getMode(r8);
        if (heightSpecSize4 != 1073741824) goto L18;
        if (r5 <= 0) goto L17;
        r4 = Math.min(r4, r5);
    L17:
        setMeasuredDimension(r4, r4);
        goto L9
    L18:
        int heightSpecSize5 = View.MeasureSpec.getMode(r9);
        if (heightSpecSize5 != 1073741824) goto L23;
        if (r4 <= 0) goto L22;
        r5 = Math.min(r4, r5);
    L22:
        setMeasuredDimension(r5, r5);
        goto L9
    L23:
        super.onMeasure(r8, r9);
        goto L9
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r1) {
        this.A00 = r1;
    }
}
