package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U5 extends AbstractC3473Mo {
    public static byte[] A06;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public final HorizontalScrollView A00;
    public final ImageView A01;
    public final LinearLayout A02;
    public final LinearLayout A03;
    public final C2S A04;
    public final C3780Yn A05;

    public static String A0B(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 8);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A06 = new byte[]{-57, -26, -24, -16, -92, -51, -48, -44, -58, -127, -94, -59, -127, -77, -58, -47, -48, -45, -43, -54, -49, -56};
    }

    static {
        A0C();
        A09 = (int) (LD.A02 * 4.0f);
        A08 = (int) (LD.A02 * 10.0f);
        A07 = (int) (LD.A02 * 44.0f);
    }

    public U5(C3780Yn r9, J2 r10, String r11) {
        super(r9, r10, r11);
        this.A05 = r9;
        this.A04 = C2T.A00(r9.A01());
        ImageView r7 = new ImageView(getContext());
        this.A01 = r7;
        int r0 = A08;
        r7.setPadding(r0, r0, r0, r0);
        r7.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r7.setColorFilter(-10459280);
        int r1 = A07;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r1, r1);
        r6.gravity = 16;
        LinearLayout r2 = new LinearLayout(getContext());
        this.A02 = r2;
        r2.setOrientation(0);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r3.gravity = 17;
        HorizontalScrollView r4 = new HorizontalScrollView(getContext());
        this.A00 = r4;
        r4.setHorizontalScrollBarEnabled(false);
        r4.setLayoutParams(r3);
        r4.addView(r2, r3);
        LinearLayout r5 = new LinearLayout(getContext());
        this.A03 = r5;
        r5.setOrientation(0);
        AbstractC3447Lo.A0M(r5, -218103809);
        r5.setMotionEventSplittingEnabled(false);
        r5.addView(r7, r6);
        r5.addView(r4, r3);
        addView(r5, new FrameLayout.LayoutParams(-1, -1));
        r5.setClickable(true);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0L() {
        this.A01.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0F));
        this.A01.setOnClickListener(new ViewOnClickListenerC3482Mx(this));
        this.A01.setContentDescription(A0B(4, 18, 89));
        C3477Ms r5 = new C3477Ms(this.A05);
        r5.setData(this.A04.A0H(), EnumC3455Lw.A0L);
        r5.setOnClickListener(new ViewOnClickListenerC3483My(this, r5));
        C3477Ms r4 = new C3477Ms(this.A05);
        r4.setData(this.A04.A0L(), EnumC3455Lw.A0R);
        r4.setOnClickListener(new ViewOnClickListenerC3484Mz(this, r4));
        C3477Ms r3 = new C3477Ms(this.A05);
        r3.setData(this.A04.A0M(), EnumC3455Lw.A07);
        r3.setOnClickListener(new N0(this, r3));
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        int r0 = A09;
        r2.setMargins(0, r0, r0, r0);
        AbstractC3447Lo.A0T(this.A03);
        this.A02.removeAllViews();
        this.A02.addView(r5, r2);
        this.A02.addView(r4, r2);
        this.A02.addView(r3, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0M() {
        AbstractC3447Lo.A0I(this);
        AbstractC3447Lo.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0N(C2W r5, C2U r6) {
        this.A01.setOnClickListener(null);
        TextView r3 = new TextView(getContext());
        AbstractC3447Lo.A0X(r3, true, 14);
        r3.setText(this.A04.A0D());
        r3.setGravity(17);
        AbstractC3447Lo.A0T(this.A03);
        this.A03.removeAllViews();
        this.A03.addView(r3, new LinearLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0O(C2W r7, C2U r8) {
        AbstractC3447Lo.A0T(this.A03);
        this.A01.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A09));
        this.A01.setOnClickListener(new N1(this));
        this.A01.setContentDescription(A0B(0, 4, 125));
        this.A02.removeAllViews();
        this.A00.fullScroll(17);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        int r0 = A09;
        r5.setMargins(0, r0, r0, r0);
        Iterator<C2W> r4 = r7.A05().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C2W r3 = r4.next();
        C3477Ms r2 = new C3477Ms(this.A05);
        r2.setData(r3.A04(), null);
        r2.setOnClickListener(new N2(this, r2, r3));
        this.A02.addView(r2, r5);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final boolean A0P() {
        return true;
    }
}
