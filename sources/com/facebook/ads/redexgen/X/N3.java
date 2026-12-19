package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class N3 extends LinearLayout {
    public static final LinearLayout.LayoutParams A03 = null;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public final ImageView A00;
    public final LinearLayout A01;
    public final TextView A02;

    static {
        A05 = (int) (LD.A02 * 8.0f);
        A06 = (int) (((double) LD.A02) * 14.5d);
        A04 = (int) (LD.A02 * 20.0f);
        A03 = new LinearLayout.LayoutParams(-1, -2);
    }

    public N3(C3780Yn r9) {
        super(r9);
        ImageView r7 = new ImageView(r9);
        this.A00 = r7;
        r7.setColorFilter(-10459280);
        int r1 = A04;
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(r1, r1);
        r0.gravity = 16;
        r7.setLayoutParams(r0);
        LinearLayout r5 = new LinearLayout(r9);
        this.A01 = r5;
        r5.setOrientation(1);
        r5.setPadding(A05 * 2, 0, 0, 0);
        LinearLayout.LayoutParams r2 = A03;
        r5.setLayoutParams(r2);
        TextView r3 = new TextView(r9);
        this.A02 = r3;
        AbstractC3447Lo.A0X(r3, true, 16);
        r3.setTextColor(-14934495);
        r5.addView(r3, r2);
        setOrientation(0);
        addView(r7);
        addView(r5);
    }

    public void setInfo(EnumC3455Lw r5, String r6, String r7) {
        this.A00.setImageBitmap(AbstractC3456Lx.A01(r5));
        this.A02.setText(r6);
        if (TextUtils.isEmpty(r7) == true) goto L6;
        TextView r2 = new TextView(getContext());
        AbstractC3447Lo.A0X(r2, false, 14);
        r2.setTextColor(-10459280);
        r2.setText(r7);
        this.A01.addView(r2, A03);
        int r0 = A05;
        setPadding(0, r0, 0, r0);
        return;
    L6:
        int r1 = A06;
        setPadding(0, r1, 0, r1);
    }
}
