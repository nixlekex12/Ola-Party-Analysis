package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29852e extends FrameLayout {
    public static String[] A07;
    public static final float A08 = 0.0f;
    public static final int A09 = 0;
    public static final InterfaceC29872g A0A = null;
    public static final int[] A0B = null;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final Rect A04;
    public final Rect A05;
    public final InterfaceC29862f A06;

    static {
        A07 = new String[]{"jVZ1Tu881vaZhMQc7G1YnAdrBZwLOzLZ", "MIZgMzLB91QWfj9gVmnmcTG9oR84Ntwz", "DCbfL76gOTURmFCUeHCsoybhclYkmTay", "EMPd0g2FUYEiLKskd4o9XcZgPaWME7KU", "G2pxhAodnNK6EDlWmu9QTAPYKMlMfLOc", "qEeDuFDfyNwl7ByTckOuFZ9zHyfaVY7D", "VB67ht075LyAy5nhvmM9NplNYlVRYF1n", "i4ARItf07QURagRfhioscqF5iwXVDFyZ"};
        A0B = new int[]{R.attr.colorBackground};
        float r1 = Resources.getSystem().getDisplayMetrics().density;
        A08 = r1;
        A09 = (int) (r1 * 1.0f);
        if (Build.VERSION.SDK_INT < 21) goto L8;
        A0A = new C3825a9();
    L5:
        A0A.A8r();
        return;
    L8:
        if (Build.VERSION.SDK_INT < 17) goto L10;
        A0A = new F6();
        goto L5
    L10:
        A0A = new C3823a7();
        goto L5
    }

    public AbstractC29852e(Context r2) {
        this(r2, null);
    }

    public AbstractC29852e(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AbstractC29852e(Context r12, AttributeSet r13, int r14) {
        super(r12, r13, r14);
        Rect r4 = new Rect();
        this.A04 = r4;
        this.A05 = new Rect();
        C3827aB r5 = new C3827aB(this);
        this.A06 = r5;
        TypedArray r0 = getContext().obtainStyledAttributes(A0B);
        int r1 = r0.getColor(0, 0);
        r0.recycle();
        Color.colorToHSV(r1, new float[3]);
        ColorStateList r7 = ColorStateList.valueOf(-328966);
        int themeColorBackground = 1112014848;
        this.A02 = false;
        this.A03 = true;
        r4.left = 0;
        r4.top = 0;
        r4.right = 0;
        r4.bottom = 0;
        if (10.0f <= 50.0f) goto L5;
        themeColorBackground = 1092616192;
    L5:
        this.A01 = 0;
        this.A00 = 0;
        A0A.A8s(r5, r12, r7, 10.0f, 10.0f, themeColorBackground);
    }

    public static /* synthetic */ void A00(AbstractC29852e r0, int r1) {
        super.setMinimumWidth(r1);
    }

    public static /* synthetic */ void A01(AbstractC29852e r0, int r1) {
        super.setMinimumHeight(r1);
    }

    public static /* synthetic */ void A02(AbstractC29852e r0, int r1, int r2, int r3, int r4) {
        super.setPadding(r1, r2, r3, r4);
    }

    public ColorStateList getCardBackgroundColor() {
        return A0A.A66(this.A06);
    }

    public float getCardElevation() {
        return A0A.A6t(this.A06);
    }

    public int getContentPaddingBottom() {
        return this.A04.bottom;
    }

    public int getContentPaddingLeft() {
        return this.A04.left;
    }

    public int getContentPaddingRight() {
        return this.A04.right;
    }

    public int getContentPaddingTop() {
        return this.A04.top;
    }

    public float getMaxCardElevation() {
        return A0A.A7M(this.A06);
    }

    public boolean getPreventCornerOverlap() {
        return this.A03;
    }

    public float getRadius() {
        return A0A.A7m(this.A06);
    }

    public boolean getUseCompatPadding() {
        return this.A02;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r8, int r9) {
        InterfaceC29872g r6 = A0A;
        if ((r6 instanceof C3825a9) == true) goto L16;
        int r5 = View.MeasureSpec.getMode(r8);
        switch(r5) {
            case -2147483648: goto L11;
            case 1073741824: goto L11;
            default: goto L6;
        };
    L6:
        int r4 = View.MeasureSpec.getMode(r9);
        switch(r4) {
            case -2147483648: goto L10;
            case 1073741824: goto L10;
            default: goto L8;
        };
    L8:
        super.onMeasure(r8, r9);
        return;
    L10:
        int r1 = (int) Math.ceil(r6.A7R(this.A06));
        int minHeight = View.MeasureSpec.getSize(r9);
        r9 = View.MeasureSpec.makeMeasureSpec(Math.max(r1, minHeight), r4);
        goto L8
    L11:
        double r2 = Math.ceil(r6.A7S(this.A06));
        if (A07[1].charAt(21) != 'T') goto L14;
        A07[1] = "CoEZjfZf0TpQ2BZBlHTi5T6DWNYutRLI";
        int minHeight2 = View.MeasureSpec.getSize(r8);
        r8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) r2, minHeight2), r5);
        goto L6
    L14:
        throw new RuntimeException();
    L16:
        super.onMeasure(r8, r9);
    }

    public void setCardBackgroundColor(int r4) {
        A0A.AFt(this.A06, ColorStateList.valueOf(r4));
    }

    public void setCardBackgroundColor(ColorStateList r3) {
        A0A.AFt(this.A06, r3);
    }

    public void setCardElevation(float r3) {
        A0A.AFz(this.A06, r3);
    }

    public void setMaxCardElevation(float r3) {
        A0A.AG6(this.A06, r3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int r1) {
        this.A00 = r1;
        super.setMinimumHeight(r1);
    }

    @Override // android.view.View
    public void setMinimumWidth(int r1) {
        this.A01 = r1;
        super.setMinimumWidth(r1);
    }

    @Override // android.view.View
    public final void setPadding(int r1, int r2, int r3, int r4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int r1, int r2, int r3, int r4) {
    }

    public void setPreventCornerOverlap(boolean r4) {
        if (r4 == this.A03) goto L10;
        this.A03 = r4;
        String[] r2 = A07;
        String r1 = r2[5];
        String r3 = r2[2];
        if (r1.charAt(25) == r3.charAt(25)) goto L9;
        String[] r5 = A07;
        r5[5] = "AF11DlndTIGSrqZz8tUh3XTR3YFTmMvs";
        r5[2] = "M7b5sm4OMM6QoyOKa0AwC0c4wRmpSBfx";
        A0A.ACk(this.A06);
        return;
    L9:
        throw new RuntimeException();
    }

    public void setRadius(float r3) {
        A0A.AGC(this.A06, r3);
    }

    public void setUseCompatPadding(boolean r3) {
        if (this.A02 == r3) goto L6;
        this.A02 = r3;
        A0A.AB7(this.A06);
        return;
    }
}
