package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3643Tc extends OL implements OE {
    public static byte[] A05;
    public static final int A06 = 0;
    public final AbstractC3883b5 A00;
    public final MC A01;
    public final OG A02;
    public final C3523Om A03;
    public final C3551Po A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 22);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{52, 48, 60, 58, 56};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C3643Tc(OP r12, boolean r13) {
        super(r12, r13);
        this.A01 = r12.A09();
        AbstractC3883b5 r5 = r12.A04();
        this.A00 = r5;
        C3523Om r4 = new C3523Om(r12.A05(), r12.A02());
        this.A03 = r4;
        r4.A01(getTitleDescContainer(), r13);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r6.addRule(12);
        r6.setMargins(OL.A07, OL.A07, OL.A07, OL.A07);
        getCtaButton().setLayoutParams(r6);
        if (r12.A0C() == false) goto L28;
        C3551Po r10 = new C3551Po(r12.A05());
        this.A04 = r10;
        r10.setPageDetails(r12.A04().A10());
        AbstractC3447Lo.A0G(1007, r10);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(2, getCtaButton().getId());
        r3.setMargins(OL.A07, OL.A07 - (OL.A07 / 2), OL.A07, 0);
        r10.setLayoutParams(r3);
        int r11 = r10.getId();
        int r2 = r12.A01() - (OL.A07 / 2);
    L5:
        FrameLayout r7 = new FrameLayout(r12.A05());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(10);
        r1.addRule(2, r11);
        r1.setMargins(0, r2, 0, 0);
        r7.setLayoutParams(r1);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -2);
        r8.gravity = 17;
        r8.setMargins(OL.A07, 0, OL.A07, 0);
        r7.addView(r4, r8);
        addView(r7);
        View r0 = this.A04;
        if (r0 == null) goto L8;
        addView(r0);
    L8:
        addView(getCtaButton());
        getCtaButton().A0A(r12.A04(), r12.A08());
        View r9 = r12.A02();
        OG r14 = OG.A01(r12.A05(), r5, this);
        this.A02 = r14;
        OF r15 = r14.A09(r5);
        r12.A05().A0F().A00(r15.A01);
        if (r9 != null) goto L11;
    L24:
        if (r9 != null) goto L26;
    L14:
        if (C3369Ih.A0y(r12.A05()) == false) goto L19;
        getTitleDescContainer().setCTAClickListener(getCtaButton());
        if (r12.A08() == null) goto L19;
        r12.A08().setCTAClickListener(getCtaButton());
    L19:
        if (this.A04 != null) goto L21;
        return;
    L21:
        if (C3369Ih.A0z(r12.A05()) == false) goto L30;
        this.A04.setOnClickListener(getCtaButton());
        return;
    L30:
        return;
    L26:
        if (C3369Ih.A16(getAdContextWrapper()) == false) goto L14;
        AbstractC3496Nl.A00(r9, C3369Ih.A17(getAdContextWrapper()), new OW(this));
        goto L14
    L11:
        if (r15.A00 == false) goto L24;
        getCtaButton().setCreativeAsCtaLoggingHelper(r14);
        r9.setOnClickListener(new OV(this));
        goto L14
    L28:
        r11 = getCtaButton().getId();
        r2 = r12.A01();
        this.A04 = null;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A02() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0v() {
        super.A0v();
        this.A02.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A10(C1G r5, String r6, double r7, Bundle r9) {
        super.A10(r5, r6, r7, r9);
        if (r7 <= 0.0d) goto L6;
        int mediaHeight = (int) (((double) (A06 - (OL.A07 * 2))) / r7);
        this.A03.A00(mediaHeight);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return false;
    }

    public final /* synthetic */ void A13(View r5) {
        getCtaButton().A09(A00(0, 5, 75));
    }

    @Override // com.facebook.ads.redexgen.X.OE
    public final void AC9() {
        this.A01.A43(this.A00.A0L());
    }
}
