package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3C extends C3P implements InterfaceC3549Pm {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MM A04;
    public boolean A05;
    public final C3206Bg A06;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 28);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A07 = new byte[]{-6, -7, -37, -20, -14, -16, -50, -13, -20, -7, -14, -16, -17};
    }

    static {
        A08 = new String[]{"T7MK6mm4Fzbg8PTMnM4kcHpb21LLpIaw", "PTQtUxKdjysMmbj8hCZsGKEwd1IRWqqZ", "Zw8mt4VncD", "79VYCrnrWW", "2MnAMBnkkiKtyd2cP7mHhabJycDYuMiE", "jaMauIT7sdi", "OgIH7ZaBRtH9hoDgrnw", "xZmsCngT77DU5lblEiekqTVKPqNdsast"};
        A03();
    }

    public C3C(C3780Yn r4) {
        super(r4);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3206Bg(r4, new C3546Pj(), new C3545Pi());
        A02();
    }

    public C3C(C3780Yn r4, AttributeSet r5) {
        super(r4, r5);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3206Bg(r4, new C3546Pj(), new C3545Pi());
        A02();
    }

    public C3C(C3780Yn r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C3206Bg(r4, new C3546Pj(), new C3545Pi());
        A02();
    }

    private int A00(int r8) {
        int r6 = this.A00 * 2;
        int r5 = getMeasuredWidth();
        int spacing = getPaddingLeft();
        int r7 = (r5 - spacing) - r6;
        int itemSize = getAdapter().A0E();
        int numFullItems = 0;
        int spacing2 = Integer.MAX_VALUE;
    L3:
        if (spacing2 <= r8) goto L8;
        numFullItems = numFullItems + 1;
        if (numFullItems >= itemSize) goto L6;
        int spacing3 = numFullItems * r6;
        spacing2 = (int) ((r7 - spacing3) / (numFullItems + 0.333f));
        goto L3
    L6:
        return r8;
    L8:
        return spacing2;
    }

    private void A02() {
        this.A06.A2A(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        AbstractC3447Lo.A0K(this);
    }

    private void A04(int r4, int r5) {
        if (r4 == this.A03) goto L5;
    L7:
        this.A03 = r4;
        if (A08[1].charAt(11) == 'q') goto L15;
        A08[6] = "hNBaptvkpj";
        this.A02 = r5;
        if (0 != 0) goto L12;
        return;
    L12:
        throw new NullPointerException(A01(0, 13, 111));
    L15:
        throw new RuntimeException();
    L5:
        if (r5 != this.A02) goto L7;
    }

    @Override // com.facebook.ads.redexgen.X.C3P
    public final void A1y(int r2, boolean r3) {
        super.A1y(r2, r3);
        A04(r2, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3549Pm
    public final int A7j(int r4) {
        int r2 = Math.abs(r4);
        int scrollXAbs = this.A06;
        if (r2 > scrollXAbs) goto L6;
        return 0;
    L6:
        int r1 = this.A01;
        if (r1 != 0) goto L9;
        return 1;
    L9:
        int scrollXAbs2 = 1 + (r2 / r1);
        return scrollXAbs2;
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb, android.view.View
    public final void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        int r3 = getPaddingTop() + getPaddingBottom();
        if (this.A05 == false) goto L17;
        int r1 = (int) LD.A02;
        int verticalPadding = C3369Ih.A0E(getContext());
        int height = (r1 * verticalPadding) + r3;
    L5:
        int verticalPadding2 = View.MeasureSpec.getMode(r6);
        switch(verticalPadding2) {
            case -2147483648: goto L16;
            case 1073741824: goto L15;
            default: goto L7;
        };
    L7:
        int height2 = height - r3;
        if (this.A05 == false) goto L14;
        int verticalPadding3 = MI.A09;
        int itemSize = Math.min(verticalPadding3, height2);
    L10:
        int height3 = getMeasuredWidth();
        int verticalPadding4 = itemSize + r3;
        setMeasuredDimension(height3, verticalPadding4);
        if (this.A05 == true) goto L18;
        int verticalPadding5 = this.A00;
        setChildWidth((verticalPadding5 * 2) + itemSize);
        return;
    L18:
        return;
    L14:
        itemSize = A00(height2);
        goto L10
    L15:
        height = View.MeasureSpec.getSize(r6);
        goto L7
    L16:
        int verticalPadding6 = View.MeasureSpec.getSize(r6);
        height = Math.min(verticalPadding6, height);
        goto L7
    L17:
        int verticalPadding7 = getMeasuredWidth();
        height = Math.round(verticalPadding7 / 1.91f);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb
    public void setAdapter(AbstractC30344c r3) {
        C3206Bg r1 = this.A06;
        if (r3 != null) goto L7;
        int r0 = -1;
    L5:
        r1.A2H(r0);
        super.setAdapter(r3);
        return;
    L7:
        r0 = r3.hashCode();
        goto L5
    }

    public void setChildSpacing(int r1) {
        this.A00 = r1;
    }

    public void setChildWidth(int r7) {
        this.A01 = r7;
        int r5 = getMeasuredWidth();
        int pageWidth = getPaddingLeft();
        int r2 = r5 - pageWidth;
        int pageWidth2 = getPaddingRight();
        int r3 = r2 - pageWidth2;
        C3206Bg r1 = this.A06;
        int pageWidth3 = this.A01;
        int pageWidth4 = (r3 - pageWidth3) / 2;
        r1.A2I(pageWidth4);
        C3206Bg r4 = this.A06;
        int pageWidth5 = this.A01;
        r4.A2G(((double) pageWidth5) / ((double) r5));
    }

    public void setCurrentPosition(int r2) {
        A1y(r2, false);
    }

    public void setOnPageChangedListener(MM r1) {
        this.A04 = r1;
    }

    public void setShowTextInCarousel(boolean r1) {
        this.A05 = r1;
    }
}
