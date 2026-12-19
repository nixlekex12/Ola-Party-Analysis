package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3206Bg extends C3806Zo {
    public static String[] A08;
    public float A00;
    public int A01;
    public int A02;
    public C3207Bh A03;
    public int[] A04;
    public final C3780Yn A05;
    public final C3545Pi A06;
    public final C3546Pj A07;

    static {
        A08 = new String[]{"bHvO3zM", "7z8VpEP", "iw2Y0c", "LME8njBPiXs011hhslbtp", "9K0lNzbR5X2b0vS5", "Pt0EnZUFnGQLsNks8pQcEgn0FivkNzUh", "t6anbflpJj2CGicCnIMdWTRCydsD", "D9TL9YTSSd0lWzGeUvgWfvwaUF0YdAOx"};
    }

    public C3206Bg(C3780Yn r2, C3546Pj r3, C3545Pi r4) {
        super(r2);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = r2;
        this.A07 = r3;
        this.A06 = r4;
        this.A01 = -1;
        this.A03 = new C3207Bh(this, r2);
    }

    public static /* synthetic */ float A02(C3206Bg r0) {
        return r0.A00;
    }

    public static /* synthetic */ int A03(C3206Bg r0) {
        return r0.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1J(C30534w r17, AnonymousClass53 r18, int r19, int widthMode) {
        int r11 = View.MeasureSpec.getMode(r19);
        int r10 = View.MeasureSpec.getMode(widthMode);
        if (r11 == 1073741824) goto L5;
    L6:
        if (r10 == 1073741824) goto L8;
    L11:
        int r15 = View.MeasureSpec.getSize(r19);
        int r14 = View.MeasureSpec.getSize(widthMode);
        if (this.A06.A01(this.A01) == false) goto L20;
        int[] r6 = this.A06.A02(this.A01);
    L14:
        if (r11 != 1073741824) goto L16;
        r6[0] = r15;
    L16:
        if (r10 != 1073741824) goto L18;
        r6[1] = r14;
    L18:
        A13(r6[0], r6[1]);
        return;
    L20:
        r6 = new int[]{0, 0};
        if (r18.A03() < 1) goto L14;
        if (A0W() <= 0) goto L52;
        int widthSize = 1;
    L25:
        int r4 = 0;
    L26:
        if (r4 >= widthSize) goto L33;
        View r3 = A1m(r4);
        if (A08[5].length() != 32) goto L30;
        A08[4] = "FajaHWp";
        if (r3 == null) goto L33;
        this.A04 = this.A07.A00(r3, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (A26() != 0) goto L44;
        int heightMode = r6[0];
        int[] r1 = this.A04;
        r6[0] = heightMode + r1[0];
        if (r4 != 0) goto L43;
        int r5 = r1[1] + A0g();
        if (A08[6].length() == 1) goto L54;
        A08[6] = "o1L5u";
        r6[1] = r5 + A0d();
        goto L43
    L54:
        throw new RuntimeException();
    L43:
        r4 = r4 + 1;
        goto L26
    L44:
        int r13 = r6[1];
        int[] r7 = this.A04;
        if (A08[6].length() == 1) goto L49;
        A08[5] = "6nCDHSOFLCCkeDdRDThHGlolS6KLs45E";
        r6[1] = r13 + r7[1];
        if (r4 != 0) goto L43;
    L48:
        r6[0] = (r7[0] + A0e()) + A0f();
        goto L43
    L49:
        A08[3] = "KFvpvLkhCjqU9hzA1pvFB";
        r6[1] = r13 + r7[1];
        if (r4 != 0) goto L43;
    L30:
        throw new RuntimeException();
    L33:
        int widthMode2 = this.A01;
        if (widthMode2 == (-1)) goto L14;
        this.A06.A00(widthMode2, r6);
        goto L14
    L52:
        widthSize = A0W();
        goto L25
    L8:
        if (A26() != 0) goto L11;
    L9:
        super.A1J(r17, r18, r19, widthMode);
        return;
    L5:
        if (A26() == 1) goto L9;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.C3806Zo, com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1p(int r2) {
        A2B(r2, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.C3806Zo, com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1x(C3263Eb r2, AnonymousClass53 r3, int r4) {
        this.A03.A0A(r4);
        A1L(this.A03);
    }

    public final void A2G(double r4) {
        if (r4 > 0.0d) goto L5;
        r4 = 1.0d;
    L5:
        this.A00 = (float) (50.0d / r4);
        this.A03 = new C3207Bh(this, this.A05);
    }

    public final void A2H(int r1) {
        this.A01 = r1;
    }

    public final void A2I(int r1) {
        this.A02 = r1;
    }
}
