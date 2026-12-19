package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3543Pg extends LinearLayout {
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public LinearLayout A00;
    public final int A01;
    public final C3780Yn A02;
    public final O3 A03;
    public final O9 A04;

    static {
        A07 = (int) (LD.A02 * 16.0f);
        A08 = (int) (LD.A02 * 16.0f);
        A06 = (int) (LD.A02 * 8.0f);
        A05 = (int) (LD.A02 * 72.0f);
    }

    public C3543Pg(C3541Pe r7) {
        super(C3541Pe.A04(r7));
        C3780Yn r1 = C3541Pe.A04(r7);
        this.A02 = r1;
        this.A03 = new O3(r1);
        this.A04 = new O9(r1, C3541Pe.A02(r7), true, false, true);
        this.A01 = C3541Pe.A00(r7);
        A03(r7);
    }

    public /* synthetic */ C3543Pg(C3541Pe r1, C3624Sj r2) {
        this(r1);
    }

    private void A00() {
        A01(this.A03, 150);
        A01(this.A04, 170);
        LinearLayout r1 = this.A00;
        if (r1 == null) goto L6;
        A01(r1, 190);
        return;
    }

    private void A01(View r4, int r5) {
        r4.setTranslationY(r5);
        r4.setScaleY(0.75f);
        r4.setScaleX(0.75f);
        r4.animate().translationYBy(-r5).scaleX(1.0f).scaleY(1.0f).setDuration(300).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(C3541Pe r9) {
        if (TextUtils.isEmpty(C3541Pe.A05(r9)) == true) goto L6;
        LinearLayout r1 = new LinearLayout(getContext());
        this.A00 = r1;
        r1.setGravity(17);
        LinearLayout r2 = this.A00;
        int r7 = A08;
        r2.setPadding(r7, r7 / 2, r7, r7 / 2);
        LinearLayout.LayoutParams informativeTextViewParams = new LinearLayout.LayoutParams(-2, -2);
        informativeTextViewParams.setMargins(0, r7 / 2, 0, 0);
        TextView r5 = new TextView(getContext());
        r5.setTextColor(-1);
        AbstractC3447Lo.A0X(r5, false, 16);
        r5.setText(C3541Pe.A05(r9));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        ImageView r3 = new ImageView(getContext());
        new AsyncTaskC3657Tq(r3, this.A02).A04().A07(C3541Pe.A06(r9));
        int r0 = A07;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r0, r0);
        r6.setMargins(0, 0, r7 / 2, 0);
        this.A00.addView(r3, r6);
        this.A00.addView(r5, r4);
        GradientDrawable bgDrawable = new GradientDrawable();
        bgDrawable.setCornerRadius(100.0f);
        bgDrawable.setColor(469762047);
        AbstractC3447Lo.A0S(this.A00, bgDrawable);
        addView(this.A00, informativeTextViewParams);
        return;
    }

    private void A03(C3541Pe r11) {
        AbstractC3447Lo.A0M(this.A03, 0);
        this.A03.setRadius(50);
        if (C3541Pe.A01(r11).A00() != C1L.A05) goto L7;
        this.A03.setFullCircleCorners(true);
    L5:
        new AsyncTaskC3657Tq(this.A03, this.A02).A04().A07(C3541Pe.A03(r11).A01());
        this.A04.A03(C3541Pe.A01(r11).A06(), C3541Pe.A03(r11).A03(), null, false, true);
        this.A04.getDescriptionTextView().setAlpha(0.8f);
        this.A04.setAlignment(17);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        int r1 = A08;
        r4.setMargins(0, r1, 0, r1 / 2);
        View r2 = this.A03;
        int r3 = A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(r3, r3);
        addView(r2, titleAndDescriptionParams);
        addView(this.A04, r4);
        A02(r11);
        AbstractC3447Lo.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
        return;
    L7:
        this.A03.setRadius(A06);
        goto L5
    }

    public final void A04(InterfaceC3542Pf r4) {
        A00();
        postDelayed(new C3624Sj(this, r4), this.A01);
    }
}
