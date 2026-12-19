package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3648Th extends AbstractC3499No {
    public static byte[] A0I;
    public static String[] A0J;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public static final int A0M = 0;
    public static final int A0N = 0;
    public static final int A0O = 0;
    public static final int A0P = 0;
    public static final int A0Q = 0;
    public static final int A0R = 0;
    public int A00;
    public int A01;
    public LinearLayout A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public C1N A06;
    public C1P A07;
    public C1Q A08;
    public O5 A09;
    public boolean A0A;
    public boolean A0B;
    public final LinearLayout A0C;
    public final RelativeLayout A0D;
    public final RelativeLayout A0E;
    public final TextView A0F;
    public final C3780Yn A0G;
    public final boolean A0H;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0I, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A04() {
        this.A0D.removeAllViews();
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        r1.bottomMargin = A0N;
        this.A0D.setLayoutParams(r1);
        AbstractC3447Lo.A0K(this.A0D);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(this.A00, this.A00);
        r2.addRule(15);
        r2.addRule(9);
        this.A0D.addView(this.A05, r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        int r4 = A0O;
        r3.leftMargin = r4;
        r3.addRule(1, this.A05.getId());
        r3.addRule(15);
        this.A0D.addView(this.A0E, r3);
        this.A0E.removeAllViews();
        AbstractC3447Lo.A0K(this.A05);
        this.A05.setLayoutParams(AbstractC3499No.A08);
        TextView r5 = this.A05;
        if (this.A0A == false) goto L11;
        int r0 = this.A07.A06(true);
    L5:
        r5.setTextColor(r0);
        AbstractC3447Lo.A0X(this.A05, true, 18);
        this.A0E.addView(this.A05);
        this.A02.setOrientation(0);
        this.A02.setGravity(16);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, A0P);
        r6.topMargin = r4 / 2;
        r6.addRule(3, this.A05.getId());
        this.A0E.addView(this.A02, r6);
        this.A02.removeAllViews();
        this.A09.setGravity(16);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -1);
        this.A02.addView(this.A09, r7);
        TextView r8 = this.A04;
        if (this.A0A == false) goto L10;
        int r9 = this.A07.A06(true);
    L8:
        r8.setTextColor(r9);
        this.A04.setGravity(16);
        this.A04.setIncludeFontPadding(false);
        AbstractC3447Lo.A0X(this.A04, false, 14);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-2, -1);
        r10.leftMargin = r4;
        this.A02.addView(this.A04, r10);
        return;
    L10:
        r9 = -1;
        goto L8
    L11:
        r0 = -1;
        goto L5
    }

    public static void A08() {
        A0I = new byte[]{-111, -20};
    }

    static {
        A0J = new String[]{"ZYFZvgakVe", "Z9juamcNffZ", "L6NhnuluGVbfOuIZp07EBLc1k7rVfOba", "poGipFcmqzgO1AN9d1VwktKUuwbeuE2x", "1MA0bi3k", "zUZ", "l0mlyabDLiJh1QvHe0VixDkOpEP8aZzg", "KStQaqdBmF0CfboN9Wjc4"};
        A08();
        A0Q = AbstractC29962p.A01(-1, 77);
        A0N = (int) (LD.A02 * 12.0f);
        A0O = (int) (LD.A02 * 8.0f);
        A0K = (int) (LD.A02 * 26.0f);
        A0M = (int) (LD.A02 * 144.0f);
        A0L = (int) (LD.A02 * 48.0f);
        A0P = (int) (LD.A02 * 16.0f);
        A0R = (int) (LD.A02 * 14.0f);
    }

    public C3648Th(C3780Yn r16, int r17, boolean r18, C1P r19, boolean r20, String r21, J2 r22, MC r23, RE r24, C3439Lg r25, C1U r26) {
        super(r16, r17, r19, r20, r21, r22, r23, r24, r25, r26);
        this.A0B = false;
        this.A00 = 0;
        this.A01 = 0;
        this.A0G = r16;
        this.A05.setFullCircleCorners(r18);
        int r1 = A0N;
        setPadding(r1, r1, r1, A0K);
        RelativeLayout r4 = new RelativeLayout(getContext());
        this.A0D = r4;
        this.A05 = new TextView(getContext());
        this.A02 = new LinearLayout(getContext());
        this.A09 = new O5(r16, A0R, 5, A0Q, -1);
        this.A0E = new RelativeLayout(getContext());
        LinearLayout r3 = new LinearLayout(getContext());
        this.A0C = r3;
        this.A04 = new TextView(getContext());
        this.A03 = new TextView(getContext());
        this.A02.addView(r4);
        this.A02.addView(r3);
        this.A0F = new TextView(getContext());
        this.A07 = r19;
        this.A0H = C3369Ih.A0y(r16);
        AbstractC3447Lo.A0R(this, r16);
        this.A0A = C3369Ih.A24(r16);
        A06();
    }

    private void A02() {
        this.A04.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, A0L);
        this.A04.setLayoutParams(r1);
    }

    private void A03() {
        this.A0C.setOrientation(1);
        this.A0C.setPadding(0, 0, 0, A0N);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(3, this.A0D.getId());
        this.A0C.setLayoutParams(r4);
        this.A0C.removeAllViews();
        this.A03.setMaxLines(2);
        this.A03.setEllipsize(TextUtils.TruncateAt.END);
        this.A03.setGravity(16);
        TextView r1 = this.A03;
        if (this.A0A == false) goto L9;
        int r0 = this.A07.A05(true);
    L5:
        r1.setTextColor(r0);
        if (A0J[3].charAt(12) != '1') goto L8;
        A0J[3] = "GrwjTtxURhrO1EQl6RsuguGKXpAC8Gmx";
        AbstractC3447Lo.A0X(this.A03, false, 16);
        if (this.A0H == false) goto L17;
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
    L13:
        LinearLayout r3 = this.A0C;
        String[] r2 = A0J;
        String r6 = r2[2];
        String r7 = r2[6];
        if (r6.charAt(17) != r7.charAt(17)) goto L16;
        A0J[1] = "ewlwa2SJNlK21mEN5Hlfw30tD2ecrw";
        r3.addView(this.A03, r5);
        return;
    L16:
        throw new RuntimeException();
    L17:
        r5 = new LinearLayout.LayoutParams(-1, -2);
        goto L13
    L8:
        throw new RuntimeException();
    L9:
        r0 = -1;
        goto L5
    }

    private void A05() {
        this.A0F.setMaxLines(1);
        this.A0F.setEllipsize(TextUtils.TruncateAt.END);
        this.A0F.setGravity(17);
        TextView r1 = this.A0F;
        if (this.A0A == false) goto L11;
        int r0 = this.A07.A06(true);
    L5:
        r1.setTextColor(r0);
        this.A0F.setAllCaps(true);
        AbstractC3447Lo.A0X(this.A0F, false, 12);
        new LinearLayout.LayoutParams(-1, -2);
        if (this.A0H == false) goto L10;
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
    L8:
        r2.topMargin = A0N;
        this.A0F.setLayoutParams(r2);
        return;
    L10:
        r2 = new LinearLayout.LayoutParams(-1, -2);
        goto L8
    L11:
        r0 = -1;
        goto L5
    }

    private void A06() {
        removeAllViews();
        this.A02.setLayoutParams(AbstractC3499No.A08);
        A04();
        A03();
        A02();
        A05();
        A07();
        AbstractC3447Lo.A0J(this.A02);
        AbstractC3447Lo.A0J(this.A04);
        AbstractC3447Lo.A0J(this.A0F);
        addView(this.A02);
        addView(this.A04);
        addView(this.A0F);
    }

    private void A07() {
        C1N r0 = this.A06;
        if (r0 != null) goto L5;
        return;
    L5:
        this.A05.setText(r0.A06());
        this.A03.setText(this.A06.A01());
        this.A0F.setText(this.A06.A04());
        if (TextUtils.isEmpty(this.A08.A04()) == false) goto L9;
        AbstractC3447Lo.A0H(this.A04);
    L9:
        if (TextUtils.isEmpty(this.A06.A04()) == false) goto L12;
        AbstractC3447Lo.A0H(this.A0F);
    L12:
        if (TextUtils.isEmpty(this.A06.A03()) == false) goto L15;
        this.A02.setVisibility(8);
        return;
    L15:
        this.A02.setVisibility(0);
        O5 r4 = this.A09;
        String r3 = this.A06.A03();
        if (A0J[0].length() == 17) goto L21;
        String[] r2 = A0J;
        r2[2] = "VSVKlO90K15ihGB4A0qZPRqEppX5OU7U";
        r2[6] = "xs76xd0mQfWREabMq0mbrfEp6FCRmbTD";
        r4.setRating(Float.parseFloat(r3));
        if (this.A06.A02() == null) goto L22;
        this.A04.setText(A01(0, 1, 6) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A06.A02())) + A01(1, 1, 96));
        return;
    L22:
        return;
    L21:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3499No
    public final void A09() {
        super.A09();
        this.A09.setOnClickListener(this.A01);
        this.A0F.setOnClickListener(this.A01);
        this.A04.setOnClickListener(this.A01);
        this.A03.setOnClickListener(this.A01);
        this.A05.setOnClickListener(this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3499No
    public final void A0A(int r5) {
        int r1 = 1;
        if (r5 != 1) goto L13;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L12;
    L6:
        setOrientation(r1);
        if (r0 == true) goto L11;
        setWeightSum(5.0f);
        LinearLayout.LayoutParams auxContainerParams = new LinearLayout.LayoutParams(0, -2);
        auxContainerParams.weight = 4.0f;
        int r2 = A0K;
        auxContainerParams.bottomMargin = r2 - A0N;
        this.A02.setLayoutParams(auxContainerParams);
        LinearLayout.LayoutParams auxContainerParams2 = new LinearLayout.LayoutParams(0, A0L);
        auxContainerParams2.bottomMargin = r2 / 2;
        auxContainerParams2.weight = 1.0f;
        auxContainerParams2.gravity = 80;
        this.A04.setLayoutParams(auxContainerParams2);
        this.A04.setMinWidth(A0M);
        AbstractC3447Lo.A0J(this.A0F);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -1);
        r3.topMargin = 0;
        r3.bottomMargin = A0O;
        this.A0C.addView(this.A0F, r3);
        this.A0C.setPadding(0, 0, 0, 0);
        this.A0F.setGravity(3);
    L9:
        bringToFront();
        return;
    L11:
        A06();
        goto L9
    L12:
        r1 = 0;
        goto L6
    L13:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3499No
    public final View getExpandableLayout() {
        return this.A0C;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        if (this.A00 != 0) goto L6;
        this.A00 = this.A03.getHeight();
        this.A01 = this.A0F.getHeight();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3499No
    public void setInfo(C1N r1, C1Q r2, String r3, String r4, InterfaceC3501Nq r5) {
        super.setInfo(r1, r2, r3, r4, r5);
        this.A06 = r1;
        this.A08 = r2;
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3499No
    public void setTitleMaxLines(int r3) {
        this.A05.setMaxLines(r3);
        this.A05.setEllipsize(TextUtils.TruncateAt.END);
    }
}
