package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3477Ms extends LinearLayout {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public boolean A00;
    public final ImageView A01;
    public final TextView A02;

    static {
        A04 = (int) (LD.A02 * 16.0f);
        A05 = (int) (LD.A02 * 12.0f);
        A06 = (int) (LD.A02 * 12.0f);
        A03 = (int) (LD.A02 * 16.0f);
    }

    public C3477Ms(C3780Yn r6) {
        super(r6);
        this.A00 = false;
        setOrientation(0);
        int r1 = A04;
        int r0 = A05;
        setPadding(r1, r0, r1, r0);
        ImageView r4 = new ImageView(getContext());
        this.A01 = r4;
        int r2 = A03;
        LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(r2, r2);
        textViewParams.gravity = 17;
        TextView r3 = new TextView(getContext());
        this.A02 = r3;
        ViewGroup.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        addView(r4, textViewParams);
        addView(r3, r5);
        A00();
    }

    private void A00() {
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(0);
        if (this.A00 == false) goto L11;
        int r0 = -13272859;
    L5:
        r1.setColor(r0);
        r1.setCornerRadius(50.0f);
        AbstractC3447Lo.A0S(this, r1);
        AbstractC3447Lo.A0X(this.A02, false, 14);
        if (this.A00 == false) goto L10;
        int textColor = -1;
    L8:
        this.A02.setTextColor(textColor);
        this.A01.setColorFilter(textColor);
        return;
    L10:
        textColor = -10459280;
        goto L8
    L11:
        r0 = -1315344;
        goto L5
    }

    public final void A01() {
        setSelected(!this.A00);
    }

    public void setData(String r4, EnumC3455Lw r5) {
        this.A02.setText(r4);
        if (r5 == null) goto L7;
        this.A01.setImageBitmap(AbstractC3456Lx.A01(r5));
        this.A01.setVisibility(0);
        this.A02.setPadding(A06, 0, 0, 0);
    L5:
        A00();
        return;
    L7:
        this.A01.setVisibility(8);
        this.A02.setPadding(0, 0, 0, 0);
        goto L5
    }

    @Override // android.view.View
    public void setSelected(boolean r1) {
        this.A00 = r1;
        A00();
    }
}
