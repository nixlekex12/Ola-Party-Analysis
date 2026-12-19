package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3647Tg extends OL implements OE {
    public static byte[] A08;
    public static String[] A09;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public LX A00;
    public KI A01;
    public KA A02;
    public final AbstractC3883b5 A03;
    public final C1G A04;
    public final MC A05;
    public final AbstractC3499No A06;
    public final OG A07;

    public static String A0C(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 22);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A08 = new byte[]{9, 5, 7, 68, 12, 11, 9, 15, 8, 5, 5, 1, 68, 11, 14, 25, 68, 3, 4, 30, 15, 24, 25, 30, 3, 30, 3, 11, 6, 68, 9, 6, 3, 9, 1, 15, 14, 92, 75, 89, 79, 92, 74, 75, 74, 113, 88, 71, 74, 75, 65};
    }

    static {
        A09 = new String[]{"1qM0UqBuKeNFs4931PZdKXfB5ZchECK5", "3ZSmcCEAG5Dz0dWrJNlp2MNszP7YT25A", "Vrvau7r1HMpQKQXhvyVkTfJZAsfHOW4A", "oVRoE2FdK0le1s2SfNIozg00Kc9sH4MP", "npYoVlwUwM4clRwIxvjz9nauDkw8jySV", "7Yuh663Y", "kkRlGGIMUj7iwn7pYEfT9Vq54HRzcbQk", "UynwTjbvMY6JmtelA"};
        A0D();
        A0D = (int) (LD.A02 * 48.0f);
        A0H = (int) (LD.A02 * 16.0f);
        A0A = (int) (LD.A02 * 4.0f);
        A0G = (int) (LD.A02 * 44.0f);
        A0E = (int) (LD.A02 * 8.0f);
        A0F = (int) (LD.A02 * 12.0f);
        A0J = (int) (LD.A02 * 12.0f);
        A0I = (int) (LD.A02 * 26.0f);
        int r1 = AbstractC29962p.A01(-1, 77);
        A0B = r1;
        A0C = AbstractC29962p.A01(r1, 90);
    }

    public AbstractC3647Tg(OP r5, boolean r6) {
        super(r5, r6);
        AbstractC3883b5 r1 = r5.A04();
        this.A03 = r1;
        this.A07 = OG.A01(r5.A05(), r1, this);
        this.A04 = r1.A0x();
        this.A06 = A0B(r5);
        MB r3 = r5.A08();
        this.A05 = r5.A09();
        if (r3 == null) goto L6;
        r3.setLayoutParams(new RelativeLayout.LayoutParams(-1, r3.getToolbarHeight()));
        r3.setPageDetailsVisible(false);
        return;
    }

    private C3648Th A0B(OP r19) {
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(12);
        if (r19.A04().A0P().equals(A0C(37, 14, 56)) == false) goto L19;
        QP r5 = QP.A04;
        if (A09[7].length() == 22) goto L22;
        String[] r4 = A09;
        r4[6] = "Ca3psE1IPVUhCMreDaAATfbsplsRsoNT";
        r4[1] = "q1VyT2b1NhDnFBLs9y9UP0y4iho0jP8D";
        String r12 = r5.A02();
    L7:
        C3780Yn r7 = r19.A05();
        int r8 = A0D;
        if (this.A04.A0E().A00() != C1L.A05) goto L17;
        boolean r9 = true;
    L10:
        C3648Th r6 = new C3648Th(r7, r8, r9, getColors(), this.A04.A0F().A06(), r12, r19.A06(), r19.A09(), r19.A0B(), r19.A07(), r19.A04().A0y());
        this.A02 = new KA(r6, 400, 100, 0);
        AbstractC3447Lo.A0K(r6);
        r6.A0A(r19.A00());
        if (C3369Ih.A0y(r19.A05()) == false) goto L15;
        r6.A09();
        if (r19.A08() == null) goto L15;
        r19.A08().setCTAClickListener(getCtaButton());
    L15:
        addView(r6, r2);
        r6.getCTAButton().A0A(this.A03, r19.A08());
        return r6;
    L17:
        r9 = false;
    L22:
        throw new RuntimeException();
    L19:
        if (A09[5].length() == 7) goto L22;
        A09[7] = "aLegEIjbGKC4WYI41vdDU1g9u";
        r12 = A0C(0, 37, 124);
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public void A0v() {
        super.A0v();
        this.A07.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public void A10(C1G r8, String r9, double r10, Bundle r12) {
        super.A10(r8, r9, r10, r12);
        this.A06.setInfo(r8.A0E(), r8.A0F(), r9, this.A03.A10().A01(), null);
    }

    public final int A13(MB r2) {
        if (r2 != null) goto L6;
        return MB.A00;
    L6:
        return r2.getToolbarHeight();
    }

    public void A14() {
        View r5 = getAdDetailsView().getExpandableLayout();
        if (r5 == null) goto L9;
        LX r1 = new LX(true);
        this.A00 = r1;
        KI r0 = this.A01;
        if (r0 == null) goto L7;
        r1.A0I(r0);
    L7:
        C1P r7 = this.A03.A0w().A01();
        this.A00.A0I(new KC(getAdDetailsView().getCTAButton(), 300, -1, r7.A09(true)));
        int r2 = A0B;
        int r3 = A0C;
        int r4 = A0A;
        Drawable r6 = AbstractC3447Lo.A08(r2, r3, r4);
        Drawable startDrawable = AbstractC3447Lo.A05(r7.A08(true), r4);
        this.A00.A0I(new KM(getAdDetailsView().getCTAButton(), 300, r6, startDrawable));
        this.A00.A0I(new KF(r5, 150, false));
        this.A00.A0H(2300);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.OE
    public final void AC9() {
        this.A05.A43(getAdDataBundle().A0L());
    }

    public AbstractC3883b5 getAdDataBundle() {
        return this.A03;
    }

    public KA getAdDetailsAnimation() {
        return this.A02;
    }

    public AbstractC3499No getAdDetailsView() {
        return this.A06;
    }

    public C1G getAdInfo() {
        return this.A04;
    }

    public LX getAnimationPlugin() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.OL, android.view.View
    public void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        getAdDetailsView().A0A(r3.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        super.onLayout(r6, r7, r8, r9, r10);
        View r4 = getAdDetailsView().getExpandableLayout();
        if (r4 == null) goto L13;
        if (r6 == false) goto L14;
        KI r3 = this.A01;
        if (A09[2].charAt(30) != '4') goto L8;
        A09[0] = "AO2Vor543jhYYkt1oYijcT7buZTkR3eI";
        if (r3 != null) goto L15;
        KI r1 = new KI(r4, 300, r4.getHeight(), 0);
        this.A01 = r1;
        this.A00.A0I(r1);
        this.A00.A0G();
        return;
    L15:
        return;
    L8:
        throw new RuntimeException();
    L14:
        return;
    }
}
