package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NP extends LinearLayout {
    public static byte[] A04;
    public static String[] A05;
    public Drawable A00;
    public TextView A01;
    public TextView A02;
    public final C3780Yn A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 119);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {7, 27, 27, 31, 28};
        if (A05[4].length() != 0) goto L5;
        A05[1] = "lhzBP3Bo4mEfv1CoOUdrfuIGeogVZlJ";
        A04 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"c3XyMVVK2ZPeOt0e4CLBNBDbK", "DsCUYZfHfFO6YC0ZUz1", "eLhkJXERmPgt", "", "", "5cC1cV814bBflaO82eB2FX5nm", "", "kS5kSd3yRJfI"};
        A02();
    }

    public NP(C3780Yn r1) {
        super(r1);
        this.A03 = r1;
        A01();
    }

    private void A01() {
        float r6 = getResources().getDisplayMetrics().density;
        setOrientation(1);
        this.A02 = new TextView(getContext());
        LinearLayout.LayoutParams titleTextViewParams = new LinearLayout.LayoutParams(-1, -2);
        this.A02.setTextColor(-16777216);
        this.A02.setTextSize(2, 20.0f);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        this.A02.setSingleLine(true);
        this.A02.setVisibility(8);
        this.A02.setGravity(17);
        addView(this.A02, titleTextViewParams);
        this.A01 = new TextView(getContext());
        LinearLayout.LayoutParams titleTextViewParams2 = new LinearLayout.LayoutParams(-2, -2);
        this.A01.setAlpha(0.5f);
        this.A01.setTextColor(-16777216);
        this.A01.setTextSize(2, 15.0f);
        float density = 5.0f * r6;
        this.A01.setCompoundDrawablePadding((int) density);
        this.A01.setEllipsize(TextUtils.TruncateAt.END);
        this.A01.setSingleLine(true);
        this.A01.setVisibility(8);
        this.A01.setGravity(17);
        addView(this.A01, titleTextViewParams2);
        if (C3369Ih.A2N(this.A03) == false) goto L6;
        this.A02.setVisibility(4);
        this.A01.setVisibility(4);
        return;
    }

    private Drawable getPadlockDrawable() {
        if (this.A00 != null) goto L6;
        this.A00 = AbstractC3456Lx.A03(this.A03, EnumC3455Lw.A0D);
    L6:
        return this.A00;
    }

    public void setSubtitle(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        this.A01.setText(null);
        this.A01.setVisibility(4);
        return;
    L6:
        Uri r4 = AbstractC3431Ky.A00(r7);
        this.A01.setText(r4.getHost());
        TextView r3 = this.A01;
        if (A00(0, 5, 24).equals(r4.getScheme()) == false) goto L10;
        Drawable r0 = getPadlockDrawable();
    L9:
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r0, null, null, null);
        this.A01.setVisibility(0);
        return;
    L10:
        r0 = null;
        goto L9
    }

    public void setTitle(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        this.A02.setText(null);
        String[] r2 = A05;
        String r1 = r2[6];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L7;
        A05[4] = "";
        this.A02.setVisibility(4);
        return;
    L7:
        throw new RuntimeException();
    L8:
        this.A02.setText(r4);
        this.A02.setVisibility(0);
    }
}
