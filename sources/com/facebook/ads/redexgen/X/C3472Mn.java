package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3472Mn extends RelativeLayout {
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public final int A00;
    public final int A01;
    public final C2S A02;
    public final C3780Yn A03;
    public final InterfaceC3475Mq A04;
    public final boolean A05;

    static {
        int r2 = (int) (LD.A02 * 16.0f);
        A09 = r2;
        A0A = (int) (LD.A02 * 8.0f);
        A0D = (int) (LD.A02 * 44.0f);
        int r0 = (int) (LD.A02 * 10.0f);
        A08 = r0;
        A07 = r2 - r0;
        A0E = (int) (LD.A02 * 75.0f);
        A0B = (int) (LD.A02 * 25.0f);
        A0F = (int) (LD.A02 * 45.0f);
        A0C = (int) (LD.A02 * 15.0f);
        A06 = (int) (LD.A02 * 16.0f);
    }

    public C3472Mn(C3471Mm r11) {
        super(C3471Mm.A01(r11));
        C3780Yn r0 = C3471Mm.A01(r11);
        this.A03 = r0;
        this.A02 = C2T.A00(r0.A01());
        this.A04 = C3471Mm.A03(r11);
        if (C3471Mm.A09(r11) == false) goto L14;
        int r1 = A0E;
    L5:
        this.A01 = r1;
        if (C3471Mm.A09(r11) == false) goto L13;
        int r2 = A0B;
    L8:
        this.A00 = r2;
        this.A05 = C3471Mm.A0A(r11);
        setFocusable(true);
        View r7 = A01(r11);
        View r6 = A00(r11);
        View r5 = getFooterView();
        AbstractC3447Lo.A0K(r7);
        AbstractC3447Lo.A0K(r6);
        AbstractC3447Lo.A0K(r5);
        RelativeLayout.LayoutParams footerParams = new RelativeLayout.LayoutParams(-1, -2);
        footerParams.addRule(10);
        RelativeLayout.LayoutParams headerParams = new RelativeLayout.LayoutParams(-1, -1);
        headerParams.addRule(13);
        headerParams.addRule(3, r7.getId());
        headerParams.addRule(2, r5.getId());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(12);
        int r4 = A09;
        int r8 = 0;
        r3.setMargins(r4, 0, r4, r4);
        addView(r7, footerParams);
        addView(r6, headerParams);
        addView(r5, r3);
        if (C3471Mm.A0B(r11) == false) goto L12;
    L10:
        r5.setVisibility(r8);
        return;
    L12:
        r8 = 8;
        goto L10
    L13:
        r2 = A0C;
        goto L8
    L14:
        r1 = A0F;
        goto L5
    }

    public /* synthetic */ C3472Mn(C3471Mm r1, ViewOnClickListenerC3469Mk r2) {
        this(r1);
    }

    private View A00(C3471Mm r15) {
        ImageView r12 = new ImageView(getContext());
        int r0 = this.A00;
        r12.setPadding(r0, r0, r0, r0);
        r12.setImageBitmap(AbstractC3456Lx.A01(C3471Mm.A02(r15)));
        r12.setColorFilter(-1);
        int r1 = this.A01;
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(r1, r1);
        GradientDrawable r2 = new GradientDrawable();
        r2.setShape(1);
        r2.setColor(C3471Mm.A00(r15));
        AbstractC3447Lo.A0S(r12, r2);
        r11.gravity = 17;
        int r6 = A09;
        r11.setMargins(r6, 0, r6, r6);
        TextView r5 = new TextView(getContext());
        AbstractC3447Lo.A0X(r5, true, 20);
        r5.setTextColor(-14934495);
        r5.setText(C3471Mm.A04(r15));
        r5.setGravity(17);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(-1, -2);
        iconParams.setMargins(r6, 0, r6, r6);
        TextView r3 = new TextView(getContext());
        AbstractC3447Lo.A0X(r3, false, 16);
        r3.setTextColor(-10459280);
        r3.setText(C3471Mm.A05(r15));
        r3.setGravity(17);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        r4.setMargins(r6, 0, r6, r6);
        LinearLayout r7 = new LinearLayout(getContext());
        r7.setOrientation(1);
        r7.setGravity(17);
        r7.addView(r12, r11);
        r7.addView(r5, iconParams);
        r7.addView(r3, r4);
        if (C3471Mm.A08(r15) == false) goto L8;
        LinearLayout r8 = new LinearLayout(getContext());
        r8.setOrientation(0);
        r8.setGravity(17);
        if (TextUtils.isEmpty(C3471Mm.A06(r15)) == true) goto L7;
        O3 r9 = new O3(this.A03);
        int r10 = A0F;
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(r10, r10);
        subtitleParams.setMargins(0, 0, A0A, 0);
        r9.setFullCircleCorners(true);
        new AsyncTaskC3657Tq(r9, this.A03).A05(r10, r10).A07(C3471Mm.A06(r15));
        r8.addView(r9, subtitleParams);
    L7:
        C3477Ms r13 = new C3477Ms(this.A03);
        r13.setData(C3471Mm.A07(r15), EnumC3455Lw.A0E);
        r13.setSelected(true);
        r8.addView(r13, new LinearLayout.LayoutParams(-2, -2));
        r7.addView(r8);
    L8:
        return r7;
    }

    private View A01(C3471Mm r5) {
        LinearLayout r3 = new LinearLayout(getContext());
        r3.setOrientation(0);
        if (C3471Mm.A0C(r5) == false) goto L5;
        ImageView r2 = new ImageView(getContext());
        int r0 = A08;
        r2.setPadding(r0, r0, r0, r0);
        r2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r2.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0F));
        r2.setOnClickListener(new ViewOnClickListenerC3469Mk(this));
        int r1 = A0D;
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(r1, r1);
        int r6 = A07;
        r4.setMargins(r6, r6, r6, r6);
        r3.addView(r2, r4);
    L5:
        return r3;
    }

    public static /* synthetic */ InterfaceC3475Mq A02(C3472Mn r0) {
        return r0.A04;
    }

    public static /* synthetic */ boolean A03(C3472Mn r0) {
        return r0.A05;
    }

    private View getFooterView() {
        ImageView r7 = new ImageView(getContext());
        r7.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0U));
        r7.setColorFilter(-13272859);
        int r0 = A06;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r0, r0);
        r6.gravity = 17;
        TextView managePrefsText = new TextView(getContext());
        AbstractC3447Lo.A0X(managePrefsText, false, 16);
        managePrefsText.setTextColor(-13272859);
        int r1 = A0A;
        managePrefsText.setPadding(r1, r1, r1, r1);
        managePrefsText.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout r2 = new LinearLayout(getContext());
        r2.setOrientation(0);
        r2.setGravity(17);
        r2.setOnClickListener(new ViewOnClickListenerC3470Ml(this));
        r2.addView(r7, r6);
        r2.addView(managePrefsText, settingsIconParams);
        return r2;
    }
}
