package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class B4 extends TS {
    public static String[] A0J;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public static final int A0M = 0;
    public RelativeLayout A00;
    public MZ A01;
    public InterfaceC3527Oq A02;
    public C3616Sb A03;
    public C3554Pr A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Path A09;
    public final RectF A0A;
    public final C3780Yn A0B;
    public final OP A0C;
    public final AbstractC3557Pu A0D;
    public final AbstractC3524On A0E;
    public final O7 A0F;
    public final NX A0G;
    public final MV A0H;
    public final String A0I;

    public abstract void A19(C3780Yn r1);

    static {
        A0J = new String[]{"ZJd3r9AhG0a", "i1M", "myOt", "scTs", "x2qjzjwt5KjNEBlbZiSy7b60v5gMv07i", "l9mbaUlHikXHnlqbzXlarwn", "RgzjkxP8tSu3AToRYAuzqOa1HsgYA", "48ukShptsWaLS3SUfEjE876"};
        A0L = (int) (LD.A02 * 1.0f);
        A0M = (int) (LD.A02 * 4.0f);
        A0K = (int) (LD.A02 * 6.0f);
    }

    public B4(OP r4, boolean r5, String r6, C3616Sb r7) {
        super(r4, r5);
        this.A09 = new Path();
        this.A0A = new RectF();
        this.A0H = new BH(this);
        this.A0D = new BG(this);
        this.A0F = new BF(this);
        this.A0E = new BD(this);
        this.A0G = new B5(this);
        this.A0C = r4;
        this.A03 = r7;
        this.A0I = r6;
        C3780Yn r2 = r4.A05();
        this.A0B = r2;
        setGravity(17);
        int r1 = A0L;
        setPadding(r1, 0, r1, r1);
        AbstractC3447Lo.A0M(this, 0);
        setUpView(r2);
        Paint r3 = new Paint();
        this.A08 = r3;
        r3.setColor(-16777216);
        r3.setStyle(Paint.Style.FILL);
        r3.setAlpha(16);
        r3.setAntiAlias(true);
        if (Build.VERSION.SDK_INT >= 18) goto L6;
        setLayerType(1, null);
        return;
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A00(B4 r0) {
        return r0.getCtaButton();
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A01(B4 r0) {
        return r0.getCtaButton();
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A02(B4 r0) {
        return r0.getCtaButton();
    }

    public static /* synthetic */ C3616Sb A03(B4 r0) {
        return r0.A03;
    }

    private void A04() {
        if (this.A02 != null) goto L6;
        return;
    L6:
        if (A18() == false) goto L10;
        if (this.A07 == false) goto L10;
    L13:
        this.A02.AAn();
        return;
    L10:
        if (A18() == false) goto L12;
        return;
    L12:
        if (this.A06 == true) goto L13;
    }

    private void A05(View r4) {
        r4.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC3447Lo.A0K(r4);
    }

    public static /* synthetic */ void A06(B4 r0) {
        r0.A04();
    }

    public static /* synthetic */ boolean A07(B4 r0, boolean r1) {
        r0.A07 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A08(B4 r0, boolean r1) {
        r0.A06 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A14() {
        if (A18() == false) goto L6;
        this.A04.A01();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A15() {
        if (A18() == false) goto L6;
        A16();
        this.A04.A05(QM.A02);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A16() {
        float r1 = this.A03.A0P().getVolume();
        if (A18() == false) goto L8;
        float newVolume = this.A04.getVolume();
        if (r1 == newVolume) goto L9;
        this.A04.setVolume(r1);
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final boolean A17() {
        if (A18() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A04.A06() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final boolean A18() {
        return this.A05;
    }

    public final void A1A(Map<String, String> extraParams) {
        this.A04.A02();
        if (A18() == false) goto L6;
        this.A04.A04(getAdEventManager(), this.A0I, extraParams);
        return;
    }

    public final RelativeLayout getMediaContainer() {
        return this.A00;
    }

    public final C3554Pr getVideoView() {
        return this.A04;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r7) {
        this.A09.reset();
        this.A0A.set(0.0f, 0.0f, getWidth(), getHeight());
        Path r4 = this.A09;
        RectF r3 = this.A0A;
        int r0 = A0K;
        r4.addRoundRect(r3, r0, r0, Path.Direction.CW);
        r7.drawPath(this.A09, this.A08);
        RectF r5 = this.A0A;
        int r6 = A0L;
        r5.set(r6, 0.0f, getWidth() - r6, getHeight() - r6);
        Path r8 = this.A09;
        RectF r9 = this.A0A;
        int r1 = A0M;
        r8.addRoundRect(r9, r1, r1, Path.Direction.CW);
        r7.clipPath(this.A09);
        super.onDraw(r7);
    }

    public void setAdTitleAndDescription(String r7, String r8) {
        getTitleDescContainer().A03(r7, r8, null, true, false);
    }

    public void setCTAInfo(C1Q r3, Map<String, String> extraData) {
        getCtaButton().setCta(r3, this.A0I, extraData);
    }

    public void setImageUrl(String r4) {
        this.A01.setVisibility(0);
        this.A04.setVisibility(8);
        new AsyncTaskC3657Tq(this.A01, this.A0B).A04().A06(new TR(this, null)).A07(r4);
    }

    public void setIsVideo(boolean r1) {
        this.A05 = r1;
    }

    public void setOnAssetsLoadedListener(InterfaceC3527Oq r1) {
        this.A02 = r1;
    }

    public void setUpImageView(C3780Yn r4) {
        this.A01 = new MZ(r4);
        if (C3369Ih.A16(r4) == false) goto L5;
        AbstractC3496Nl.A00(this.A01, C3369Ih.A17(r4), new ViewOnClickListenerC3532Ov(this));
    L5:
        A05(this.A01);
    }

    public void setUpMediaContainer(C3780Yn r3) {
        RelativeLayout r0 = new RelativeLayout(r3);
        this.A00 = r0;
        A05(r0);
        if (this.A0C.A04().A0l() == true) goto L5;
        return;
    L5:
        if (C3369Ih.A2N(this.A0B) == false) goto L9;
        this.A00.setOnClickListener(new ViewOnClickListenerC3531Ou(this));
        return;
    }

    public void setUpVideoView(C3780Yn r4) {
        this.A04 = new C3554Pr(r4, new JA(this.A0I, getAdEventManager()));
        if (C3369Ih.A18(r4) == false) goto L5;
        AbstractC3496Nl.A00(this.A04, C3369Ih.A19(r4), new ViewOnClickListenerC3533Ow(this));
    L5:
        A05(this.A04);
        String[] r2 = A0J;
        String r1 = r2[5];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L8;
        A0J[4] = "V2iAUpZbaEbKk91ZDPvMgym9lCZNc3yl";
        return;
    L8:
        throw new RuntimeException();
    }

    private void setUpView(C3780Yn r3) {
        setUpImageView(r3);
        setUpVideoView(r3);
        setUpMediaContainer(r3);
        this.A00.addView(this.A01);
        this.A00.addView(this.A04);
        A19(r3);
    }

    public void setVideoPlaceholderUrl(String r2) {
        this.A04.setPlaceholderUrl(r2);
    }

    public void setVideoUrl(String r3) {
        this.A01.setVisibility(8);
        this.A04.setVisibility(0);
        this.A04.setVideoURI(r3);
        this.A04.A03(this.A0H);
        this.A04.A03(this.A0D);
        this.A04.A03(this.A0F);
        this.A04.A03(this.A0E);
        this.A04.A03(this.A0G);
    }
}
