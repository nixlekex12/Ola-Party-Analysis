package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U4 extends AbstractC3473Mo {
    public static byte[] A05;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C2S A03;
    public final C3780Yn A04;

    public static String A0B(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 55);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A05 = new byte[]{53, 22, 20, 28, 105, 70, 69, 89, 79, 10, 107, 78, 10, 120, 79, 90, 69, 88, 94, 67, 68, 77};
    }

    static {
        A0C();
        A08 = (int) (LD.A02 * 8.0f);
        A07 = (int) (LD.A02 * 10.0f);
        A06 = (int) (LD.A02 * 44.0f);
    }

    public U4(C3780Yn r6, J2 r7, String r8) {
        super(r6, r7, r8);
        this.A04 = r6;
        this.A03 = C2T.A00(r6.A01());
        ImageView r2 = new ImageView(getContext());
        this.A00 = r2;
        int r0 = A07;
        r2.setPadding(r0, r0, r0, r0);
        r2.setColorFilter(-10459280);
        int r1 = A06;
        LinearLayout.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(r1, r1);
        closeButtonParams.gravity = 3;
        r2.setLayoutParams(closeButtonParams);
        ScrollView r4 = new ScrollView(getContext());
        this.A02 = r4;
        r4.setFillViewport(true);
        AbstractC3447Lo.A0M(r4, -218103809);
        LinearLayout r3 = new LinearLayout(getContext());
        this.A01 = r3;
        r3.setOrientation(1);
        int r5 = A08;
        r3.setPadding(r5, r5, r5, r5);
        r4.addView(r3, new FrameLayout.LayoutParams(-1, -2));
        addView(r4, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0L() {
        this.A00.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0F));
        this.A00.setOnClickListener(new N7(this));
        this.A00.setContentDescription(A0B(4, 18, 29));
        C3477Ms r7 = new C3477Ms(this.A04);
        r7.setData(this.A03.A0H(), EnumC3455Lw.A0L);
        r7.setOnClickListener(new N8(this, r7));
        C3477Ms r6 = new C3477Ms(this.A04);
        r6.setData(this.A03.A0L(), EnumC3455Lw.A0R);
        r6.setOnClickListener(new N9(this, r6));
        C3477Ms r5 = new C3477Ms(this.A04);
        r5.setData(this.A03.A0M(), EnumC3455Lw.A07);
        r5.setOnClickListener(new NA(this, r5));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        int r0 = A08;
        menuParams.setMargins(r0, r0, r0, r0);
        menuParams.gravity = 17;
        LinearLayout r3 = new LinearLayout(getContext());
        r3.setOrientation(1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, 0);
        r2.gravity = 17;
        r2.weight = 1.0f;
        AbstractC3447Lo.A0T(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(r3, r2);
        r3.addView(r7, menuParams);
        r3.addView(r6, menuParams);
        r3.addView(r5, menuParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0M() {
        AbstractC3447Lo.A0I(this);
        AbstractC3447Lo.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0N(C2W r7, C2U r8) {
        this.A00.setOnClickListener(null);
        if (r8 != C2U.A05) goto L7;
        String r5 = this.A03.A0F();
        EnumC3455Lw r4 = EnumC3455Lw.A0R;
        int r3 = -552389;
    L5:
        C3471Mm r1 = new C3471Mm(this.A04, this.A0B).A0I(r5);
        String title = this.A03.A0D();
        C3471Mm r2 = r1.A0H(title);
        String title2 = r7.A04();
        C3472Mn adHiddenView = r2.A0F(title2).A0K(false).A0E(r4).A0D(r3).A0L(false).A0J(false).A0M();
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, 0);
        r6.gravity = 17;
        r6.weight = 1.0f;
        AbstractC3447Lo.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, r6);
        return;
    L7:
        r5 = this.A03.A0H();
        r4 = EnumC3455Lw.A0L;
        r3 = -13272859;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final void A0O(C2W r7, C2U r8) {
        if (r8 != C2U.A05) goto L11;
        boolean isReportFlow = true;
    L5:
        C3780Yn r2 = this.A04;
        InterfaceC3475Mq r1 = this.A0B;
        if (isReportFlow == false) goto L10;
        EnumC3455Lw r0 = EnumC3455Lw.A0R;
    L8:
        N6 r4 = new N6(r2, r7, r1, r0);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, 0);
        r5.gravity = 17;
        r5.weight = 1.0f;
        this.A00.setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A09));
        this.A00.setOnClickListener(new NB(this));
        this.A00.setContentDescription(A0B(0, 4, 64));
        AbstractC3447Lo.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(r4, r5);
        return;
    L10:
        r0 = EnumC3455Lw.A0L;
        goto L8
    L11:
        isReportFlow = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3473Mo
    public final boolean A0P() {
        return true;
    }
}
