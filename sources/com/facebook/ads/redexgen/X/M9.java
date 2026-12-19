package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M9 extends LinearLayout {
    public static byte[] A04;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public final ImageView A00;
    public final ImageView A01;
    public final C2S A02;
    public final C3780Yn A03;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 91);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{118, 83};
    }

    static {
        A03();
        A08 = (int) (LD.A02 * 50.0f);
        A05 = (int) (LD.A02 * 10.0f);
        A06 = (int) (LD.A02 * 20.0f);
        A09 = (int) (LD.A02 * 4.0f);
        A07 = (int) (LD.A02 * 12.0f);
    }

    public M9(C3780Yn r2, int r3) {
        super(r2);
        this.A03 = r2;
        this.A02 = C2T.A00(r2.A01());
        setOrientation(0);
        this.A00 = new ImageView(r2);
        this.A01 = new ImageView(r2);
        A04(r3);
    }

    public static /* synthetic */ C2S A00(M9 r0) {
        return r0.A02;
    }

    public static /* synthetic */ C3780Yn A01(M9 r0) {
        return r0.A03;
    }

    private void A04(int r9) {
        A05(this.A00, EnumC3455Lw.A07);
        if (r9 != 2) goto L6;
        int r7 = A05;
        setPadding(r7, r7 / 3, r7, r7 / 3);
        TextView r3 = new TextView(this.A03);
        r3.setText(A02(0, 2, 108));
        r3.setTextColor(-1);
        r3.setPadding(0, r7 / 2, r7 / 2, r7 / 2);
        AbstractC3447Lo.A0X(r3, true, 13);
        LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
        textViewParams.gravity = 16;
        addView(r3, textViewParams);
        int r0 = A07;
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(r0, r0);
        r1.gravity = 16;
        addView(this.A00, r1);
        return;
    L6:
        int r2 = A05;
        setPadding(r2, r2, r2, r2);
        if (r9 != 1) goto L10;
        EnumC3455Lw r4 = EnumC3455Lw.A08;
    L9:
        A05(this.A01, r4);
        int r5 = A06;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r5, r5);
        r6.gravity = 17;
        addView(this.A01, r6);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(r5, r5);
        r8.setMargins(A09, 0, 0, 0);
        r8.gravity = 17;
        addView(this.A00, r8);
        return;
    L10:
        r4 = EnumC3455Lw.A0H;
        goto L9
    }

    public static void A05(ImageView r1, EnumC3455Lw r2) {
        r1.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r1.setImageBitmap(AbstractC3456Lx.A01(r2));
        r1.setColorFilter(-1);
    }

    public void setAdDetails(C29551a r7, String r8, JA r9, MC r10) {
        setOnClickListener(new M8(this, r9, r10, r8, r7));
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(0);
        r1.setCornerRadius(A08);
        r1.setColor(r3);
        AbstractC3447Lo.A0S(this, r1);
    }

    public void setIconColors(int r2) {
        this.A00.setColorFilter(r2);
        this.A01.setColorFilter(r2);
    }
}
