package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O9 extends LinearLayout {
    public static byte[] A04;
    public static String[] A05;
    public static final float A06 = 0.0f;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public final TextView A00;
    public final TextView A01;
    public final TextView A02;
    public final boolean A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 69);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        if (A05[4].charAt(18) != 'y') goto L5;
        String[] r2 = A05;
        r2[7] = "1IRXFHeJ8iEaedLhZkECOAxJLr3083z4";
        r2[2] = "dqFSPFlearJtxV8PFi6iCQhpIdVpxh77";
        A04 = new byte[]{-33, -30, -30, -29, -14, -33, -25, -22, -15};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"lF8IVPZcS3mZAefsIaNZ6E9xMmjOqdH7", "idkW2", "HbWJiF6R60B06srsOI5ot4Pv3KsUxfPN", "7f3O1w3Qg3dv0DYXPvEPDd2nNc", "nnNATfNTHr6hSEkqMWy2MP3i9vksRg0T", "pai30RxYeYeDatKriEp6xPPXjxDmZE6E", "MhBAxeK5XElhMNsb", "N4hTYih9SgQSzhMEA04rsaAJRIerHLwS"};
        A01();
        float r1 = Resources.getSystem().getDisplayMetrics().density;
        A06 = r1;
        A08 = (int) (6.0f * r1);
        A07 = (int) (r1 * 8.0f);
    }

    public O9(C3780Yn r8, C1P r9, boolean r10, int r11, int r12, int r13) {
        super(r8);
        setOrientation(1);
        TextView r6 = new TextView(r8);
        this.A02 = r6;
        AbstractC3447Lo.A0X(r6, true, r11);
        r6.setEllipsize(TextUtils.TruncateAt.END);
        int r2 = A08;
        r6.setLineSpacing(r2, 1.0f);
        TextView r5 = new TextView(r8);
        this.A01 = r5;
        TextView r4 = new TextView(r8);
        this.A00 = r4;
        AbstractC3447Lo.A0X(r4, false, r12);
        r4.setEllipsize(TextUtils.TruncateAt.END);
        r4.setLineSpacing(r2, 1.0f);
        boolean r0 = C3369Ih.A0y(r8);
        this.A03 = r0;
        int r3 = -1;
        if (r0 == false) goto L5;
        r3 = -2;
    L5:
        ViewGroup.LayoutParams titleParams = new LinearLayout.LayoutParams(r3, -2);
        addView(r6, titleParams);
        ViewGroup.LayoutParams titleParams2 = new LinearLayout.LayoutParams(r3, -2);
        addView(r5, titleParams2);
        r5.setVisibility(8);
        A02(r9, r10);
        LinearLayout.LayoutParams titleParams3 = new LinearLayout.LayoutParams(r3, -2);
        titleParams3.setMargins(0, r13, 0, 0);
        addView(r4, titleParams3);
    }

    public O9(C3780Yn r8, C1P r9, boolean r10, boolean r11, boolean r12) {
        if (r11 == false) goto L12;
        int r4 = 18;
    L4:
        if (r11 == false) goto L11;
        int r5 = 14;
    L6:
        int r6 = A07;
        if (r12 == false) goto L9;
        r6 = r6 / 2;
    L9:
        this(r8, r9, r10, r4, r5, r6);
        return;
    L11:
        r5 = 16;
        goto L6
    L12:
        r4 = 22;
        goto L4
    }

    public final void A02(C1P r3, boolean r4) {
        this.A02.setTextColor(r3.A06(r4));
        this.A01.setTextColor(r3.A04(r4));
        this.A00.setTextColor(r3.A05(r4));
    }

    public final void A03(String r8, String r9, String r10, boolean r11, boolean r12) {
        int r3 = 1;
        boolean r6 = !TextUtils.isEmpty(r8);
        boolean r5 = !TextUtils.isEmpty(r9);
        TextView r0 = this.A02;
        if (r6 == false) goto L14;
    L4:
        r0.setText(r8);
        if (r10 == null) goto L7;
        this.A01.setText(r10);
    L7:
        TextView r4 = this.A00;
        if (r6 == false) goto L13;
    L9:
        r4.setText(r9);
        if (A05[4].charAt(18) != 'y') goto L12;
        A05[4] = "cGsHRNQKRzUTXMDBZCyzngEN4Bg1pclE";
        int r1 = 3;
        if (r6 == false) goto L18;
        if (r5 == false) goto L18;
        TextView r2 = this.A02;
        if (r11 == false) goto L34;
        int r7 = 1;
    L28:
        r2.setMaxLines(r7);
        TextView r13 = this.A00;
        if (r11 == false) goto L31;
    L30:
        r13.setMaxLines(r3);
        return;
    L31:
        if (r12 == false) goto L33;
        r3 = 3;
        goto L30
    L33:
        r3 = 2;
        goto L30
    L34:
        r7 = 2;
    L18:
        TextView r14 = this.A02;
        if (r11 == false) goto L23;
        r1 = 2;
    L21:
        r14.setMaxLines(r1);
        return;
    L23:
        if (r12 == false) goto L21;
        r1 = 4;
        goto L21
    L12:
        throw new RuntimeException();
    L13:
        r9 = A00(0, 0, 28);
        goto L9
    L14:
        r8 = r9;
        goto L4
    }

    public TextView getDescriptionTextView() {
        return this.A00;
    }

    public TextView getTitleTextView() {
        return this.A02;
    }

    public void setAlignment(int r2) {
        if (this.A03 == false) goto L5;
        setGravity(r2);
    L5:
        this.A02.setGravity(r2);
        this.A00.setGravity(r2);
    }

    public void setCTAClickListener(ViewOnClickListenerC3652Tl r4) {
        OH r1 = OI.A03(r4, A00(0, 9, 57));
        this.A02.setOnClickListener(r1);
        this.A00.setOnClickListener(r1);
        this.A01.setOnClickListener(r1);
    }

    public void setDescriptionVisibility(int r2) {
        this.A00.setVisibility(r2);
    }
}
