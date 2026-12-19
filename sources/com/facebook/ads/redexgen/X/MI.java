package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MI extends AdNativeComponentView {
    public static String[] A08;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public final LinearLayout A00;
    public final RelativeLayout A01;
    public final RelativeLayout A02;
    public final TextView A03;
    public final TextView A04;
    public final TextView A05;
    public final JR A06;
    public final UB A07;

    static {
        A08 = new String[]{"uC9D5qmNt6hBQ30WTqHbWjXyd7i1Eya7", "gODvKHA4maP1ueedVTfLSKuHicNhKgsI", "CsSG52h0mPiGpGKpZqt1sL51qY2PgKJk", "t8ZdPgNdDyW7PJ5OFmmKGTW0QKkF2iLl", "957CjoSzFmlmvQzAWdXFvCjH6Z48RGY7", "Wj5TDMvsQRhldaVPvD6nNpKwpdYrUsC9", "EcmINfrxIVIGvxUX8", "04S0zAGn7nkSUB63PmP3o85Q9zROVkT0"};
        A09 = ((int) LD.A02) * 500;
        A0H = (int) (LD.A02 * 500.0f);
        A0D = (int) (LD.A02 * 4.0f);
        A0B = (int) (LD.A02 * 8.0f);
        A0G = (int) (LD.A02 * 8.0f);
        A0E = (int) (LD.A02 * 4.0f);
        A0C = (int) LD.A02;
        A0F = (int) (LD.A02 * 4.0f);
        A0A = (int) (((double) LD.A02) * 0.5d);
    }

    public MI(C3780Yn r2, JR r3) {
        super(r2);
        this.A06 = r3;
        this.A05 = new TextView(r2);
        this.A04 = new TextView(r2);
        this.A03 = new TextView(r2);
        this.A02 = new RelativeLayout(r2);
        this.A00 = new LinearLayout(r2);
        this.A01 = new RelativeLayout(r2);
        this.A07 = new UB(r2);
        A09();
        A0D();
        A05();
        A0A();
        A00();
        A0B();
        A03();
        A0A();
        A08();
        A0C();
    }

    private void A00() {
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        r2.weight = 1.0f;
        r2.gravity = 1;
        this.A00.addView(this.A01, r2);
    }

    private void A01() {
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, -2);
        r2.addRule(3, this.A04.getId());
        AbstractC3447Lo.A0J(this.A03);
        this.A02.addView(this.A03, r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        this.A02.setBackgroundDrawable(null);
        RelativeLayout r1 = this.A02;
        int r0 = A0G;
        r1.setPadding(r0, r0, r0, r0);
        AbstractC3447Lo.A0J(this.A02);
        this.A00.addView(this.A02, r3);
    }

    private void A02() {
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        int r1 = A0B;
        int r0 = A0D;
        r2.setMargins(r1, r0, r1, r0);
        AbstractC3447Lo.A0J(this.A03);
        this.A00.addView(this.A03, r2);
    }

    private void A03() {
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -1);
        this.A01.addView(this.A07, r2);
    }

    private void A04() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(8, this.A07.getId());
        r3.addRule(5, this.A07.getId());
        r3.addRule(7, this.A07.getId());
        RelativeLayout r2 = this.A02;
        int r0 = A0G;
        r2.setPadding(r0, 0, r0, 0);
        GradientDrawable shape = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-872415232, 0});
        this.A02.setBackgroundDrawable(shape);
        AbstractC3447Lo.A0J(this.A02);
        this.A01.addView(this.A02, r3);
    }

    private void A05() {
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2);
        addView(this.A00, r1);
    }

    private void A06() {
        this.A05.setTextColor(-1);
        this.A04.setTextColor(-1);
        this.A03.setTextColor(this.A06.A03());
    }

    private void A07() {
        this.A07.setMaxWidth(A0H);
        this.A05.setTextColor(this.A06.A04(0.2f));
        this.A04.setTextColor(this.A06.A04(0.4f));
        this.A03.setTextColor(this.A06.A03());
        ((LinearLayout.LayoutParams) this.A01.getLayoutParams()).gravity = 1;
    }

    private void A08() {
        TextView r1 = this.A03;
        int r0 = A0C;
        r1.setPadding(r0, r0, r0, r0);
        this.A03.setTextSize(14.0f);
        AbstractC3447Lo.A0K(this.A03);
    }

    private void A09() {
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        GradientDrawable r2 = new GradientDrawable();
        r2.setColor(this.A06.A01());
        r2.setCornerRadius(A0F);
        r2.setStroke(1, this.A06.A02());
        setBackgroundDrawable(r2);
        int r0 = A0A;
        setPadding(r0, r0, r0, r0);
    }

    private void A0A() {
        AbstractC3447Lo.A0K(this.A01);
    }

    private void A0B() {
        this.A07.setScaleType(ImageView.ScaleType.FIT_XY);
        UB r4 = this.A07;
        int r5 = A0F;
        r4.setRadius(new float[]{r5, r5, r5, r5, 0.0f, 0.0f, 0.0f, 0.0f});
        this.A07.setAdjustViewBounds(true);
        LI.A04(this.A07, LI.A0A);
        AbstractC3447Lo.A0K(this.A07);
    }

    private void A0C() {
        AbstractC3447Lo.A0K(this.A02);
        this.A05.setTextSize(14.0f);
        AbstractC3447Lo.A0K(this.A05);
        this.A05.setMaxLines(1);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, -2);
        int r4 = A0E;
        r2.setMargins(0, 0, 0, r4);
        this.A02.addView(this.A05, r2);
        this.A04.setTextSize(12.0f);
        AbstractC3447Lo.A0K(this.A04);
        this.A04.setMaxLines(1);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(3, this.A05.getId());
        r3.setMargins(0, 0, 0, r4);
        this.A02.addView(this.A04, r3);
    }

    private void A0D() {
        this.A00.setOrientation(1);
        AbstractC3447Lo.A0K(this.A00);
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.A07;
    }

    public ImageView getImageCardView() {
        return this.A07;
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView, android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
        int r1 = ((int) LD.A02) * C3369Ih.A0E(getContext());
        int heightThreshold = View.MeasureSpec.getSize(r6);
        if (heightThreshold >= r1) goto L8;
        int r3 = View.MeasureSpec.getMode(r6);
        String[] r2 = A08;
        String r4 = r2[3];
        String r7 = r2[0];
        int r8 = r4.charAt(18);
        int heightThreshold2 = r7.charAt(18);
        if (r8 == heightThreshold2) goto L13;
        String[] r9 = A08;
        r9[2] = "15DEnWMwGzueTnQFE8qATib1q5d5oHj9";
        r9[4] = "kyJeuSgnvxhO6LbcYzomu9S0GmVFz9Qa";
        if (r3 == 0) goto L8;
        A02();
        A04();
        A06();
    L9:
        super.onMeasure(r5, r6);
        return;
    L13:
        throw new RuntimeException();
    L8:
        A01();
        A07();
        goto L9
    }

    public void setButtonText(String r5) {
        if (r5 != null) goto L4;
    L5:
        this.A03.setVisibility(8);
        return;
    L4:
        if (r5.trim().isEmpty() == true) goto L5;
        SpannableString r3 = new SpannableString(r5);
        r3.setSpan(new StyleSpan(1), 0, r3.length(), 0);
        this.A03.setText(r3);
    }

    public void setSubtitle(String r3) {
        if (r3 != null) goto L4;
    L5:
        this.A04.setVisibility(8);
    L6:
        this.A04.setText(r3);
        return;
    L4:
        if (r3.trim().isEmpty() == false) goto L6;
        goto L5
    }

    public void setTitle(String r3) {
        if (r3 != null) goto L4;
    L5:
        this.A05.setVisibility(8);
    L6:
        this.A05.setText(r3);
        return;
    L4:
        if (r3.trim().isEmpty() == false) goto L6;
        goto L5
    }
}
