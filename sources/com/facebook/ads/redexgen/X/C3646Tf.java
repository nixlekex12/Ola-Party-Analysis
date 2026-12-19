package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3646Tf extends OL implements OE {
    public static byte[] A03;
    public final AbstractC3883b5 A00;
    public final MC A01;
    public final OG A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-22, -18, -30, -24, -26};
    }

    public C3646Tf(OP r15, boolean r16) {
        super(r15, true);
        this.A01 = r15.A09();
        AbstractC3883b5 r8 = r15.A04();
        this.A00 = r8;
        RelativeLayout r4 = new RelativeLayout(r15.A05());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(12);
        AbstractC3447Lo.A0R(r4, getAdContextWrapper());
        LinearLayout r10 = new LinearLayout(r15.A05());
        r10.setOrientation(!r16 ? 1 : 0);
        r10.setGravity(80);
        AbstractC3447Lo.A0K(r10);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.setMargins(OL.A07, 0, OL.A07, OL.A07);
        if (r16 == false) goto L43;
        int r0 = -2;
    L5:
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(r0, -2);
        if (r16 == false) goto L42;
        int r7 = OL.A07;
    L8:
        if (r16 == false) goto L41;
        int r1 = 0;
    L10:
        r2.setMargins(r7, r1, 0, 0);
        if (r16 == false) goto L40;
        int r5 = 0;
    L13:
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(r5, -2);
        r11.setMargins(0, 0, 0, 0);
        r11.weight = 1.0f;
        r10.addView(getTitleDescContainer(), r11);
        OG r12 = OG.A01(r15.A05(), r8, this);
        this.A02 = r12;
        OF r13 = r12.A09(r8);
        r15.A05().A0F().A00(r13.A01);
        if (r15.A0C() == false) goto L19;
        if (r16 == true) goto L19;
        C3551Po r14 = new C3551Po(r15.A05());
        r14.setPageDetails(r15.A04().A10());
        int r6 = this.A06.A04().A0w().A00().A04(true);
        r14.A02(r6, r6);
        AbstractC3447Lo.A0G(1007, r14);
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams(-1, -2);
        r17.setMargins(0, OL.A07, 0, 0);
        r10.addView(r14, r17);
        if (C3369Ih.A0z(r15.A05()) == false) goto L19;
        r14.setOnClickListener(getCtaButton());
    L19:
        r10.addView(getCtaButton(), r2);
        r4.addView(r10, r9);
        getCtaButton().A0A(r15.A04(), r15.A08());
        View r18 = r15.A02();
        if (r18 != null) goto L22;
    L38:
        if (r18 != null) goto L39;
    L30:
        addView(r4, r3);
        if (C3369Ih.A0y(r15.A05()) == false) goto L44;
        getTitleDescContainer().setCTAClickListener(getCtaButton());
        if (r15.A08() == null) goto L45;
        r15.A08().setCTAClickListener(getCtaButton());
        return;
    L45:
        return;
    L44:
        return;
    L39:
        addView(r18, new RelativeLayout.LayoutParams(-1, -1));
        goto L30
    L22:
        if (r13.A00 == false) goto L24;
    L25:
        if (r16 == false) goto L37;
        FrameLayout.LayoutParams r19 = new FrameLayout.LayoutParams(-2, -1);
    L27:
        r19.gravity = 17;
        FrameLayout r20 = new FrameLayout(r15.A05());
        r20.addView(r18, r19);
        addView(r20, new RelativeLayout.LayoutParams(-1, -1));
        if (r13.A00 == false) goto L36;
        getCtaButton().setCreativeAsCtaLoggingHelper(r12);
        r18.setOnClickListener(new OJ(this));
        goto L30
    L36:
        AbstractC3496Nl.A00(r18, C3369Ih.A17(getAdContextWrapper()), new OK(this));
        goto L30
    L37:
        r19 = new FrameLayout.LayoutParams(-1, -2);
        goto L27
    L24:
        if (C3369Ih.A16(getAdContextWrapper()) == false) goto L38;
    L40:
        r5 = -1;
        goto L13
    L41:
        r1 = OL.A07;
        goto L10
    L42:
        r7 = 0;
        goto L8
    L43:
        r0 = -1;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0v() {
        super.A0v();
        this.A02.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A10(C1G r1, String r2, double r3, Bundle r5) {
        super.A10(r1, r2, r3, r5);
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return true;
    }

    public final /* synthetic */ void A13(View r5) {
        getCtaButton().A09(A00(0, 5, 88));
    }

    @Override // com.facebook.ads.redexgen.X.OE
    public final void AC9() {
        this.A01.A43(this.A00.A0L());
    }
}
