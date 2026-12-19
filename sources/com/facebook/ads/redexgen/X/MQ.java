package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MQ extends RelativeLayout {
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public TextView A00;
    public final Button A01;
    public final Button A02;
    public final ImageView A03;
    public final LinearLayout A04;
    public final TextView A05;

    static {
        A08 = (int) (LD.A02 * 60.0f);
        A07 = (int) (LD.A02 * 8.0f);
        A09 = (int) (LD.A02 * 16.0f);
        A0A = (int) (LD.A02 * 24.0f);
        A06 = (int) (LD.A02 * 12.0f);
    }

    public MQ(C3780Yn r9, int r10, int r11, String r12, String r13, String r14, String r15, Bitmap r16) {
        super(r9);
        TextView r2 = new TextView(r9);
        this.A05 = r2;
        Button r4 = new Button(r9);
        this.A02 = r4;
        Button r3 = new Button(r9);
        this.A01 = r3;
        ImageView r6 = new ImageView(r9);
        this.A03 = r6;
        this.A04 = new LinearLayout(r9);
        if (TextUtils.isEmpty(r13) == true) goto L5;
        this.A00 = new TextView(r9);
    L5:
        r2.setText(r12);
        r2.setTextColor(r10);
        AbstractC3447Lo.A0X(r2, true, 20);
        TextView r0 = this.A00;
        if (r0 == null) goto L8;
        r0.setText(r13);
        this.A00.setTextColor(r10);
        AbstractC3447Lo.A0X(this.A00, false, 18);
    L8:
        r6.setImageBitmap(r16);
        r6.setColorFilter(r10);
        r4.setText(r14);
        AbstractC3447Lo.A0X(r4, true, 18);
        r4.setAllCaps(true);
        r4.setTextColor(r11);
        int r1 = A06;
        r4.setPadding(r1, r1, r1, r1);
        r3.setText(r15);
        AbstractC3447Lo.A0X(r3, true, 18);
        r3.setAllCaps(true);
        r3.setTextColor(r10);
        r3.setPadding(r1, r1, r1, r1);
        int r5 = AbstractC29962p.A01(r11, 20);
        int r7 = A07;
        AbstractC3447Lo.A0O(r4, r10, r7);
        AbstractC3447Lo.A0O(r3, r5, r7);
        A00();
        setGravity(17);
    }

    private void A00() {
        int r0 = A0A;
        setPadding(r0, r0, r0, r0);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        this.A04.setOrientation(1);
        this.A04.setGravity(14);
        addView(this.A04, r2);
        int r1 = A08;
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(r1, r1);
        int r5 = A09;
        r3.setMargins(0, 0, 0, r5);
        r3.gravity = 1;
        this.A04.addView(this.A03, r3);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        r4.setMargins(0, 0, 0, r5 / 2);
        this.A05.setGravity(17);
        this.A04.addView(this.A05, r4);
        if (this.A00 == null) goto L5;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -2);
        r6.setMargins(0, 0, 0, r5);
        this.A00.setGravity(17);
        this.A04.addView(this.A00, r6);
    L5:
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, -2);
        r7.setMargins(0, 0, 0, r5);
        this.A04.addView(this.A02, r7);
        this.A04.addView(this.A01, r7);
    }
}
