package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BJ extends AbstractC3647Tg {
    public static byte[] A02;
    public static final int A03 = 0;
    public final View A00;
    public final boolean A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-24, -20, -32, -26, -28};
    }

    static {
        A01();
        A03 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public BJ(OP r8, boolean r9) {
        super(r8, true);
        this.A01 = r9;
        View r5 = r8.A02();
        this.A00 = r5;
        A14();
        if (r9 == false) goto L15;
        addView(r8.A02(), new RelativeLayout.LayoutParams(-1, -1));
    L5:
        OF r2 = this.A07.A09(getAdDataBundle());
        r8.A05().A0F().A00(r2.A01);
        if (r5 != null) goto L8;
    L10:
        getAdDetailsView().bringToFront();
        return;
    L8:
        if (r2.A00 == false) goto L13;
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A07);
        r5.setOnClickListener(new OQ(this));
        goto L10
    L13:
        if (C3369Ih.A16(getAdContextWrapper()) == false) goto L10;
        AbstractC3496Nl.A00(r5, C3369Ih.A17(getAdContextWrapper()), new OR(this));
        goto L10
    L15:
        FrameLayout r4 = new FrameLayout(r8.A05());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r3.addRule(2, getAdDetailsView().getId());
        r4.setLayoutParams(r3);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -2);
        r6.gravity = 17;
        r6.setMargins(OL.A07, 0, OL.A07, 0);
        r4.addView(r5, r6);
        addView(r4);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A02() {
        if (this.A01 == true) goto L5;
    L8:
        return false;
    L5:
        if (super.A02() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A0D() {
        if (this.A01 == true) goto L5;
    L8:
        return false;
    L5:
        if (super.A02() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3647Tg, com.facebook.ads.redexgen.X.OL
    public final void A10(C1G r5, String r6, double r7, Bundle r9) {
        super.A10(r5, r6, r7, r9);
        if (this.A01 == false) goto L5;
        return;
    L5:
        if (r7 <= 0.0d) goto L9;
        int mediaHeight = (int) (((double) (A03 - (OL.A07 * 2))) / r7);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, mediaHeight);
        r3.gravity = 17;
        int r2 = OL.A07;
        int mediaHeight2 = OL.A07;
        r3.setMargins(r2, 0, mediaHeight2, 0);
        this.A00.setLayoutParams(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return this.A01;
    }

    public final /* synthetic */ void A15(View r5) {
        getCtaButton().A09(A00(0, 5, 26));
    }
}
