package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BI extends AbstractC3647Tg {
    public static byte[] A0F;
    public static String[] A0G;
    public View A00;
    public View A01;
    public C3780Yn A02;
    public L9 A03;
    public MB A04;
    public Q5 A05;
    public KA A06;
    public boolean A07;
    public boolean A08;
    public final MC A09;
    public final O0 A0A;
    public final O1 A0B;
    public final SA A0C;
    public final KP A0D;
    public final AtomicBoolean A0E;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 13);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0F = new byte[]{-53, -60, -39, -56, -30, -42, -41, -60, -43, -41, -52, -47, -54, -30, -60, -47, -52, -48, -60, -41, -52, -46, -47, -42, -30, -45, -49, -60, -36, -56, -57, -51, -48, -44, -58, -32, -45, -58, -40, -62, -45, -59, -32, -44, -60, -45, -58, -58, -49, -32, -44, -55, -48, -40, -49, -53, -75, -57, -45, -71, -62, -72, -45, -73, -75, -58, -72, -45, -57, -68, -61, -53, -62};
    }

    static {
        A0G = new String[]{"QUFYIN7o4MSHfMbcaqgxGqdg8oING", "Qixa92rp7KQSHPhBId3L5m9SXc6gxNRP", "TUKhftCqFUFv9xNbjbPA3CLhBIkdW", "aNiMBj1VMT3xct4Co4hWzqTsg", "QYSCqyZ4CS", "VjIbmM2G6pRRrYhuKIf6SOzC6eQUF7eo", "KFJXOgKoK7JNlCBWMf", "dachHr6cLZKwbIDqTeRsc0FgbmZCJ"};
        A08();
    }

    public BI(OP r12) {
        super(r12, false);
        this.A0E = new AtomicBoolean(false);
        this.A08 = false;
        this.A07 = false;
        this.A02 = r12.A05();
        this.A04 = r12.A08();
        View r0 = new View(this.A02);
        this.A01 = r0;
        AbstractC3447Lo.A0K(r0);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(0, 0);
        r1.addRule(13);
        addView(this.A01, r1);
        A05();
        MC r9 = r12.A09();
        this.A09 = r9;
        OA.A00(r12.A05(), this, getAdInfo().A0D().A07());
        SA r6 = A01(r12);
        this.A0C = r6;
        getAdDetailsView().bringToFront();
        KP r7 = A02(r12);
        this.A0D = r7;
        A14();
        this.A05 = new Q5(this.A02, r12.A06(), getAdDataBundle());
        C3645Te r10 = new C3645Te(this);
        this.A0A = r10;
        this.A0B = new O1(r12, getAdDataBundle(), r6, r7, getAdDetailsView(), r9, r10);
        OF supported = this.A07.A09(getAdDataBundle());
        this.A02.A0F().A00(supported.A01);
        if (supported.A00 == false) goto L7;
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A07);
        r6.getVideoImplView().setOnClickListener(new OS(this));
        return;
    L7:
        if (C3369Ih.A18(getAdContextWrapper()) == false) goto L9;
        AbstractC3496Nl.A00(r6.getVideoImplView(), C3369Ih.A19(getAdContextWrapper()), new OT(this));
        return;
    }

    public static /* synthetic */ MB A00(BI r0) {
        return r0.A04;
    }

    private SA A01(OP r8) {
        SA r4 = (SA) r8.A02();
        int r6 = A13(r8.A08());
        ImageView r3 = (ImageView) r8.A03();
        int r5 = AbstractC3647Tg.A0F;
        int r2 = AbstractC3647Tg.A0F;
        int toolbarHeight = AbstractC3647Tg.A0F;
        r3.setPadding(r5, r2, toolbarHeight, AbstractC3647Tg.A0F);
        int toolbarHeight2 = AbstractC3647Tg.A0G;
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(toolbarHeight2, AbstractC3647Tg.A0G);
        int toolbarHeight3 = AbstractC3647Tg.A0E;
        r7.setMargins(0, r6, toolbarHeight3, 0);
        r7.addRule(11);
        r7.addRule(10);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13);
        addView(r4, r1);
        r4.addView(r3, r7);
        return r4;
    }

    private KP A02(OP r7) {
        KP r5 = r7.A0A();
        r5.A06(-1, AbstractC3647Tg.A0B);
        r5.setPadding(AbstractC3647Tg.A0J, AbstractC3647Tg.A0J, AbstractC3647Tg.A0J, AbstractC3647Tg.A0J);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, AbstractC3647Tg.A0I);
        progressBarLayoutParams.addRule(12);
        addView(r5, progressBarLayoutParams);
        return r5;
    }

    private void A04() {
        if (getAnimationPlugin() == null) goto L6;
        getAnimationPlugin().A0E();
        this.A0C.A0d(getAnimationPlugin());
        return;
    }

    private void A05() {
        MB r4 = this.A04;
        if (r4 != null) goto L5;
        return;
    L5:
        this.A06 = new KA(r4, 400, -r4.getToolbarHeight(), 0);
    }

    private void A06() {
        new JA(getAdDataBundle().A12(), getAdEventManager()).A04(J9.A0r, null);
        if (getAdInfo().A0O() == true) goto L5;
        return;
    L5:
        this.A0E.set(true);
        AbstractC3447Lo.A0T(this);
        AbstractC3447Lo.A0H(this.A0C);
        AbstractC3447Lo.A0a(new View[]{this.A0C, this.A0D, this.A0B, this.A00});
        AbstractC3447Lo.A0L(this.A04);
        Q5 r7 = this.A05;
        ViewOnClickListenerC3652Tl r6 = getCtaButton();
        String[] r2 = A0G;
        if (r2[2].length() != r2[0].length()) goto L8;
        A0G[3] = "FxfG3zWETYKhpCEsP1aqGpvXk";
        Pair<Q4, View> r3 = r7.A03(r6);
        this.A00 = (View) r3.second;
        switch(OU.A00[((Q4) r3.first).ordinal()]) {
            case 1: goto L19;
            case 2: goto L18;
            default: goto L12;
        };
    L18:
        AbstractC3447Lo.A0a(new View[]{getAdDetailsView()});
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -1);
        r8.setMargins(AbstractC3647Tg.A0H, AbstractC3647Tg.A0H, AbstractC3647Tg.A0H, AbstractC3647Tg.A0H);
        addView(this.A00, r8);
        goto L12
    L19:
        getAdDetailsView().setVisibility(0);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.setMargins(0, A13(this.A04), 0, 0);
        r1.addRule(2, getAdDetailsView().getId());
        addView(this.A00, r1);
    L12:
        if (getAdInfo().A0G().A00() < 0) goto L20;
        this.A07 = true;
        MB r0 = this.A04;
        if (r0 == null) goto L16;
        r0.setToolbarActionMode(2);
        this.A04.setProgressImmediate(0.0f);
    L16:
        L9 r4 = new L9((int) getAdInfo().A0G().A00(), 20.0f, 20, new Handler(Looper.getMainLooper()), new C3644Td(this));
        this.A03 = r4;
        r4.A07();
        return;
    L20:
        return;
    L8:
        throw new RuntimeException();
    }

    private void A07() {
        KA r0 = this.A06;
        if (r0 == null) goto L6;
        r0.A3Y(true, false);
    L6:
        if (getAdDetailsAnimation() == null) goto L9;
        getAdDetailsAnimation().A3Y(true, false);
        return;
    }

    public static /* synthetic */ boolean A09(BI r0, boolean r1) {
        r0.A08 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0A(BI r0, boolean r1) {
        r0.A07 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0B(C9H r1) {
        super.A0B(r1);
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0C(AnonymousClass93 r6) {
        super.A0C(r6);
        int videoLengthMs = r6.A00();
        int r4 = this.A0C.getDuration() - videoLengthMs;
        if (getAnimationPlugin() == null) goto L14;
        int videoLengthMs2 = A0G[1].charAt(18);
        if (videoLengthMs2 != 51) goto L7;
        A0G[5] = "xiBnzSw2W6K3rvYkwdUGMYXv5m3ZqRWR";
        if (r4 < 3000) goto L11;
        return;
    L11:
        if (getAnimationPlugin().A0J() == false) goto L16;
        getAnimationPlugin().A0F();
        return;
    L16:
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3647Tg, com.facebook.ads.redexgen.X.OL
    public final void A0v() {
        super.A0v();
        A04();
        this.A04 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3647Tg, com.facebook.ads.redexgen.X.OL
    public final void A10(C1G r5, String r6, double r7, Bundle r9) {
        super.A10(r5, r6, r7, r9);
        if (r9 != null) goto L6;
        r9 = new Bundle();
    L6:
        if (r9.getBoolean(A03(0, 31, 118), false) == true) goto L9;
        A07();
    L9:
        if (r9.getBoolean(A03(55, 18, 103), false) == false) goto L12;
        A06();
    L12:
        if (r9.getBoolean(A03(31, 24, 116), false) == false) goto L19;
        O1 r3 = this.A0B;
        if (A0G[1].charAt(18) != '3') goto L16;
        String[] r2 = A0G;
        r2[2] = "jjtMTZWEM7Dg1szUnnnmuTjwvMhej";
        r2[0] = "cexdZia4vusGbXInA5fVVHDcQrSB4";
        r3.A07(this);
        return;
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A12(boolean r6) {
        if (r6 == true) goto L5;
    L12:
        boolean r3 = getAdInfo().A0O();
        if (A0G[5].charAt(17) == 'k') goto L23;
        A0G[1] = "YRUjLZqfjvY5EOxU383ujQcW8j7gUgor";
        if (r3 == true) goto L17;
        return false;
    L17:
        if (this.A0E.get() == true) goto L24;
        this.A0C.A0a(QH.A08);
        return true;
    L24:
        return false;
    L23:
        throw new RuntimeException();
    L5:
        if (this.A08 == true) goto L12;
        boolean r4 = this.A0E.get();
        String[] r2 = A0G;
        String r1 = r2[7];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L23;
        String[] r5 = A0G;
        r5[2] = "IfEmWBIDBUNw5tL7YhS4lNzldGhzw";
        r5[0] = "8CoNQoXVMdzgwU1krh95bRLsSKKH4";
        if (r4 == true) goto L12;
        this.A0B.A07(this);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3647Tg
    public final void A14() {
        super.A14();
        if (getAnimationPlugin() == null) goto L6;
        getAnimationPlugin().A9R(this.A0C);
        return;
    }

    public final boolean A15() {
        return getAdInfo().A0O();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public int getCloseButtonStyle() {
        if (this.A07 == false) goto L7;
        return 2;
    L7:
        if (A15() == false) goto L13;
        if (this.A0E.get() == true) goto L13;
        return 1;
    L13:
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3647Tg, com.facebook.ads.redexgen.X.OL, android.view.View
    public final void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
    }
}
