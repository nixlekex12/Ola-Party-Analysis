package com.facebook.ads.redexgen.X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3525Oo extends FrameLayout {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public final int A00;
    public final RelativeLayout A01;
    public final ViewOnClickListenerC3652Tl A02;

    static {
        A05 = (int) (LD.A02 * 36.0f);
        A06 = (int) (LD.A02 * 36.0f);
        A03 = (int) (LD.A02 * 23.0f);
        A04 = (int) (LD.A02 * 3.0f);
        A07 = (int) (LD.A02 * 4.0f);
    }

    public C3525Oo(C3780Yn r17, AbstractC3883b5 r18, J2 r19, MC r20, RE r21, C3439Lg r22, C1P r23, InterfaceC3501Nq r24) {
        super(r17);
        this.A00 = r23.A08(true);
        RelativeLayout r1 = new RelativeLayout(r17);
        this.A01 = r1;
        addView(r1, new FrameLayout.LayoutParams(-1, -1));
        r1.setClickable(false);
        A01(r17, r18.A0x().A0F().A04());
        ViewOnClickListenerC3652Tl r7 = new ViewOnClickListenerC3652Tl(r17, r18.A0L(), null, r19, r20, r21, r22, r18.A0y());
        this.A02 = r7;
        r7.setCta(r18.A0x().A0F(), r18.A12(), new HashMap(), r24);
        r7.setIsInAppBrowser(true);
        addView(r7, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A00(C3780Yn r5, View r6) {
        ImageView r3 = new ImageView(r5);
        r3.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0O));
        r3.setRotation(180.0f);
        r3.setClickable(false);
        r3.setColorFilter(this.A00);
        int r0 = A03;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r0, r0);
        int r1 = A04;
        r3.setPadding(r1, r1, r1, r1);
        r2.addRule(2, r6.getId());
        r2.addRule(14);
        this.A01.addView(r3, r2);
    }

    private void A01(C3780Yn r5, String r6) {
        Button r3 = new Button(r5);
        AbstractC3447Lo.A0K(r3);
        int r1 = A06;
        r3.setPadding(r1, 0, r1, 0);
        r3.setText(r6.toUpperCase(Locale.getDefault()));
        r3.setTextSize(14.0f);
        r3.setTypeface(Typeface.defaultFromStyle(1));
        AbstractC3447Lo.A0O(r3, this.A00, A07);
        r3.setTextColor(-16777216);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(r3, ctaParams);
        A00(r5, r3);
    }

    public final void A02(String r2) {
        this.A02.A09(r2);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC3883b5 r2, MB r3) {
        this.A02.A0A(r2, r3);
    }
}
