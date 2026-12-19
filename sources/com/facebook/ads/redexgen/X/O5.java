package com.facebook.ads.redexgen.X;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O5 extends LinearLayout {
    public static final int A06 = 0;
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C3780Yn A04;
    public final O6[] A05;

    static {
        A06 = (int) (LD.A02 * 4.0f);
    }

    public O5(C3780Yn r4, int r5, int r6, int r7, int r8) {
        super(r4);
        this.A00 = A06;
        this.A04 = r4;
        setOrientation(0);
        this.A03 = r5;
        this.A01 = r7;
        this.A02 = r8;
        this.A05 = new O6[r6];
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L5;
        this.A05[r2] = A00();
        addView(this.A05[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        A01();
    }

    private O6 A00() {
        O6 r2 = new O6(this.A04, this.A01, this.A02);
        int r0 = this.A03;
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(r0, r0);
        starRatingViewParams.gravity = 16;
        r2.setLayoutParams(starRatingViewParams);
        return r2;
    }

    private void A01() {
        int r2 = 0;
    L3:
        O6[] r1 = this.A05;
        int i = r1.length;
        if (r2 >= i) goto L10;
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) r1[r2].getLayoutParams();
        if (r2 != 0) goto L9;
        int i2 = 0;
    L8:
        r3.leftMargin = i2;
        r2 = r2 + 1;
        goto L3
    L9:
        i2 = this.A00;
        goto L8
    L10:
        requestLayout();
    }

    private void A02(float r4) {
        int r2 = 0;
    L3:
        int i = this.A05.length;
        if (r2 >= i) goto L9;
        float fillRatio = Math.min(1.0f, r4 - r2);
        if (fillRatio >= 0.0f) goto L8;
        fillRatio = 0.0f;
    L8:
        this.A05[r2].setFillRatio(fillRatio);
        r2 = r2 + 1;
        goto L3
    }

    public void setItemSpacing(int r1) {
        this.A00 = r1;
        A01();
    }

    public void setRating(float r1) {
        A02(r1);
    }
}
