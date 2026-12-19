package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SH extends FrameLayout implements QB {
    public static String[] A08;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public final MediaView A04;
    public final NativeAd A05;
    public final QC A06;
    public final ArrayList<View> A07;

    static {
        A08 = new String[]{"LrUXeZd5oXG5wJ7", "S6ePTdxfK6c7yhvbHMQjZqIgQsLDz3QO", "YqVXoEdDoNpK3nL0El5", "Exhg7LXIw6HgSAmcccR052cOKtX3WF", "LN", "59F20xOEewuTmZzPatOKMeF6XI6ZvB1j", "IRBrDKvf2o0dBHWjf99N02m12yrR0Bg7", "KZ90h8EmVWfLUNKv0pT"};
        A0E = (int) (LD.A02 * 6.0f);
        A0D = (int) (LD.A02 * 8.0f);
        A0C = (int) (LD.A02 * 12.0f);
        A0A = (int) (LD.A02 * 350.0f);
        A09 = (int) (LD.A02 * 250.0f);
        A0B = (int) (LD.A02 * 175.0f);
    }

    public SH(C3780Yn r12, NativeAd r13, JR r14, JS r15, O3 r16, MediaView r17, AdOptionsView r18) {
        super(r12);
        ArrayList<View> r2 = new ArrayList();
        this.A07 = r2;
        this.A05 = r13;
        this.A04 = r17;
        QC r5 = new QC(r12, r13, r14, r16, r18);
        this.A06 = r5;
        int r1 = A0C;
        r5.setPadding(r1, r1, r1, A0E);
        addView(r5, new FrameLayout.LayoutParams(-1, -2));
        if (r15 != JS.A09) goto L5;
    L6:
        A07(r14);
    L7:
        addView(r17, new FrameLayout.LayoutParams(-1, -2));
        if (r15 == JS.A0B) goto L10;
    L11:
        A06(r14);
        A04(r14);
        A05(r14);
    L12:
        r2.add(r16);
        r2.add(r17);
        return;
    L10:
        if (r13.getAdCreativeType() == NativeAd.AdCreativeType.CAROUSEL) goto L12;
    L5:
        if (r15 != JS.A0B) goto L7;
        goto L6
    }

    private int A00() {
        TextView r0 = this.A03;
        int subtitleHeight = 0;
        if (r0 != null) goto L5;
    L30:
        int r7 = 0;
    L7:
        TextView r4 = this.A02;
        if (A08[1].charAt(0) == 'k') goto L34;
        String[] r2 = A08;
        r2[6] = "SrhbzBCrZmwJCsE1GN19GBhRpshhKBl4";
        r2[5] = "lZXGEU0s5y97LRskCQS4IC0Q6rEMlB8o";
        if (r4 == null) goto L29;
        int linkDescHeight = r4.getVisibility();
        if (linkDescHeight != 0) goto L29;
        int r6 = this.A02.getMeasuredHeight();
    L14:
        TextView r1 = this.A00;
        if (r1 == null) goto L28;
        int linkDescHeight2 = r1.getVisibility();
        if (linkDescHeight2 != 0) goto L28;
        int r5 = this.A00.getMeasuredHeight();
    L19:
        TextView r8 = this.A01;
        if (A08[1].charAt(0) == 'k') goto L32;
        String[] r3 = A08;
        r3[6] = "nRuc5lutSXPKh9f7kKzdW2kIhLu3nB9m";
        r3[5] = "FuxAmHJZMOFMUG38wB3yXnFuBZuRMBRE";
        if (r8 == null) goto L26;
        int linkDescHeight3 = r8.getVisibility();
        if (linkDescHeight3 != 0) goto L26;
        int subtitleHeight2 = this.A01.getMeasuredHeight();
        int linkDescHeight4 = A0C;
        int subtitleHeight3 = subtitleHeight2 + linkDescHeight4;
        int linkDescHeight5 = A0D;
        subtitleHeight = subtitleHeight3 + linkDescHeight5;
    L26:
        int ctaHeight = getMeasuredHeight();
        int linkDescHeight6 = this.A06.getMeasuredHeight();
        return ((((ctaHeight - linkDescHeight6) - r7) - r6) - r5) - subtitleHeight;
    L32:
        throw new RuntimeException();
    L28:
        r5 = 0;
    L29:
        r6 = 0;
        goto L14
    L34:
        throw new RuntimeException();
    L5:
        if (r0.getVisibility() != 0) goto L30;
        r7 = this.A03.getMeasuredHeight();
        goto L7
    }

    private void A01() {
        TextView r0 = this.A03;
        if (r0 == null) goto L5;
        r0.setLines(1);
    L5:
        TextView r1 = this.A02;
        if (r1 == null) goto L8;
        r1.setLines(1);
    L8:
        TextView r2 = this.A00;
        if (r2 == null) goto L12;
        r2.setLines(1);
        return;
    }

    private void A02(int r4) {
        MediaView r1 = this.A04;
        int r2 = 0;
        if (r4 <= A0B) goto L14;
        int r0 = 0;
    L5:
        AbstractC3447Lo.A0N(r1, r0);
        TextView r3 = this.A03;
        if (r4 <= A0A) goto L13;
        int r5 = 0;
    L8:
        AbstractC3447Lo.A0N(r3, r5);
        TextView r6 = this.A00;
        if (r4 <= A09) goto L12;
    L10:
        AbstractC3447Lo.A0N(r6, r2);
        return;
    L12:
        r2 = 8;
        goto L10
    L13:
        r5 = 8;
        goto L8
    L14:
        r0 = 8;
        goto L5
    }

    public static void A03(int r6, int r7, TextView... r8) {
        int r5 = r8.length;
        int heightMeasureSpec = 0;
    L3:
        if (heightMeasureSpec >= r5) goto L10;
        TextView r3 = r8[heightMeasureSpec];
        if (r3 == null) goto L9;
        if (r3.getVisibility() != 0) goto L9;
        int r2 = AbstractC3447Lo.A04(r3, r7);
        r3.setLines(r2 + 1);
        r3.measure(r6, View.MeasureSpec.makeMeasureSpec(r3.getMeasuredHeight() + (r3.getLineHeight() * r2), 1073741824));
        r7 = r7 - (r3.getLineHeight() * r2);
    L9:
        heightMeasureSpec = heightMeasureSpec + 1;
        goto L3
    }

    private void A04(JR r5) {
        if (this.A05.getAdBodyText() != null) goto L5;
        return;
    L5:
        if (this.A05.getAdBodyText().trim().isEmpty() == true) goto L9;
        TextView r0 = new TextView(getContext());
        this.A00 = r0;
        r5.A06(r0);
        this.A00.setText(this.A05.getAdBodyText());
        TextView r2 = this.A00;
        int r1 = A0C;
        r2.setPadding(r1, 0, r1, 0);
        addView(this.A00, new FrameLayout.LayoutParams(-1, -2));
        return;
    }

    private void A05(JR r5) {
        if (this.A05.hasCallToAction() == false) goto L6;
        TextView r0 = new TextView(getContext());
        this.A01 = r0;
        AbstractC3447Lo.A0K(r0);
        r5.A05(this.A01);
        this.A01.setText(this.A05.getAdCallToAction());
        TextView r1 = this.A01;
        int r3 = A0D;
        r1.setPadding(r3, r3, r3, r3);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -2);
        r2.setMargins(r3, 0, r3, 0);
        addView(this.A01, r2);
        this.A07.add(this.A01);
        return;
    }

    private void A06(JR r5) {
        if (this.A05.getAdHeadline() != null) goto L5;
        return;
    L5:
        if (this.A05.getAdHeadline().trim().isEmpty() == true) goto L9;
        TextView r0 = new TextView(getContext());
        this.A02 = r0;
        r5.A07(r0);
        this.A02.setText(this.A05.getAdHeadline());
        TextView r3 = this.A02;
        int r2 = A0C;
        r3.setPadding(r2, A0D, r2, 0);
        addView(this.A02, new FrameLayout.LayoutParams(-1, -2));
        return;
    }

    private void A07(JR r5) {
        if (this.A05.getAdLinkDescription() != null) goto L5;
        return;
    L5:
        if (this.A05.getAdLinkDescription().trim().isEmpty() == true) goto L9;
        TextView r0 = new TextView(getContext());
        this.A03 = r0;
        r5.A06(r0);
        this.A03.setText(this.A05.getAdLinkDescription());
        TextView r3 = this.A03;
        int r2 = A0C;
        r3.setPadding(r2, 0, r2, A0D);
        addView(this.A03, new FrameLayout.LayoutParams(-1, -2));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public ArrayList<View> getViewsForInteraction() {
        return this.A07;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        QC r1 = this.A06;
        int top = r1.getMeasuredHeight();
        r1.layout(r6, r7, r8, top + r7);
        int top2 = this.A06.getMeasuredHeight();
        int r10 = r7 + top2;
        TextView r0 = this.A03;
        if (r0 == null) goto L7;
        int top3 = r0.getVisibility();
        if (top3 != 0) goto L7;
        int r2 = this.A03.getMeasuredHeight();
        int top4 = r10 + r2;
        this.A03.layout(r6, r10, r8, top4);
        r10 = r10 + r2;
    L7:
        MediaView r3 = this.A04;
        int top5 = r3.getMeasuredHeight();
        r3.layout(r6, r10, r8, top5 + r10);
        int top6 = this.A04.getMeasuredHeight();
        int r11 = r10 + top6;
        TextView r4 = this.A02;
        if (r4 == null) goto L10;
        int top7 = r4.getMeasuredHeight();
        r4.layout(r6, r11, r8, top7 + r11);
        int top8 = this.A02.getMeasuredHeight();
        r11 = r11 + top8;
    L10:
        TextView r12 = this.A00;
        if (r12 == null) goto L17;
        int top9 = r12.getVisibility();
        if (top9 != 0) goto L17;
        TextView r13 = this.A00;
        if (A08[1].charAt(0) == 'k') goto L22;
        A08[3] = "gjv6mmFqHT0";
        int top10 = r13.getMeasuredHeight();
        r13.layout(r6, r11, r8, top10 + r11);
        goto L17
    L22:
        throw new RuntimeException();
    L17:
        TextView r14 = this.A01;
        if (r14 == null) goto L23;
        int r15 = A0C;
        int top11 = r14.getMeasuredHeight();
        r14.layout(r6 + r15, (r9 - top11) - r15, r8 - r15, r9 - r15);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
        A02(View.MeasureSpec.getSize(r6));
        A01();
        super.onMeasure(r5, r6);
        int requiredHeight = A00();
        int emptySpace = this.A04.getMediaWidth();
        if (emptySpace == 0) goto L6;
        int emptySpace2 = this.A04.getMediaHeight();
        if (emptySpace2 == 0) goto L6;
        if (((ZH) this.A04.getMediaViewApi()).A0N() == false) goto L14;
        int emptySpace3 = requiredHeight;
    L7:
        MediaView r3 = this.A04;
        int mediaViewHeight = View.MeasureSpec.makeMeasureSpec(emptySpace3, 1073741824);
        r3.measure(r5, mediaViewHeight);
        if (emptySpace3 >= requiredHeight) goto L15;
        A03(r5, requiredHeight - emptySpace3, new TextView[]{this.A02, this.A00, this.A03});
        return;
    L15:
        return;
    L14:
        int emptySpace4 = this.A04.getMediaHeight();
        float r1 = emptySpace4;
        int emptySpace5 = this.A04.getMediaWidth();
        float aspectRatio = r1 / emptySpace5;
        int emptySpace6 = this.A04.getMeasuredWidth();
        emptySpace3 = Math.min((int) (emptySpace6 * aspectRatio), requiredHeight);
    L6:
        emptySpace3 = requiredHeight;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public final void unregisterView() {
        this.A05.unregisterView();
    }
}
