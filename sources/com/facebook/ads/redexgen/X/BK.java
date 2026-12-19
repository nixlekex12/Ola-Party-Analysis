package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BK extends TS {
    public static String[] A0J;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public static final int A0M = 0;
    public MZ A00;
    public InterfaceC3527Oq A01;
    public C3554Pr A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public RelativeLayout A06;
    public C3616Sb A07;
    public final C3780Yn A08;
    public final AbstractC3557Pu A09;
    public final AbstractC3524On A0A;
    public final O7 A0B;
    public final NX A0C;
    public final MV A0D;
    public final String A0E;
    public final Paint A0F;
    public final Path A0G;
    public final RectF A0H;
    public final OP A0I;

    static {
        A0J = new String[]{"dJoea1DbFsfm9GTpKIzcXYdmCRfBe4FS", "N1xc2MysRccxXRgwDgHXZSQeh7bFq7uk", "3nDu3mubCrSGPsHb", "SUxuavEQD34fwSKO8hxc7w", "hmAyL1Y1BI3zOyZEMNvfuG", "1nycCDmAbpyAo4RWRzHJ2ixoeiRT", "fh6VcnyoMwgZMcb2oBIx6", "bmD"};
        A0L = (int) (LD.A02 * 0.0f);
        A0M = (int) (LD.A02 * 9.0f);
        A0K = (int) (LD.A02 * 9.0f);
    }

    public BK(OP r4, boolean r5, String r6, C3616Sb r7) {
        super(r4, r5);
        this.A0G = new Path();
        this.A0H = new RectF();
        this.A0D = new BP(this);
        this.A09 = new BO(this);
        this.A0B = new BN(this);
        this.A0A = new BM(this);
        this.A0C = new BL(this);
        this.A0I = r4;
        this.A07 = r7;
        this.A0E = r6;
        C3780Yn r2 = r4.A05();
        this.A08 = r2;
        setGravity(17);
        int r1 = A0L;
        setPadding(r1, 0, r1, r1);
        AbstractC3447Lo.A0M(this, 0);
        setUpView(r2);
        Paint r3 = new Paint();
        this.A0F = r3;
        r3.setColor(-16777216);
        r3.setStyle(Paint.Style.FILL);
        r3.setAlpha(16);
        r3.setAntiAlias(true);
        if (Build.VERSION.SDK_INT >= 18) goto L6;
        setLayerType(1, null);
        return;
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A00(BK r0) {
        return r0.getCtaButton();
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A01(BK r0) {
        return r0.getCtaButton();
    }

    private void A02() {
        if (this.A0I.A0A() != null) goto L5;
        return;
    L5:
        if (this.A02 == null) goto L11;
        this.A0I.A0A().A9R(this.A02.getSimpleVideoView());
        if (C3369Ih.A1r(getContext()) == false) goto L12;
        this.A0I.A0A().A07(false);
        return;
    L12:
        return;
    }

    private void A03() {
        if (this.A0I.A0A() == null) goto L8;
        this.A0I.A0A().A05();
        if (this.A02 == null) goto L9;
        this.A0I.A0A().AGl(this.A02.getSimpleVideoView());
        return;
    L9:
        return;
    }

    private void A04() {
        if (this.A01 != null) goto L6;
        return;
    L6:
        if (A18() == true) goto L8;
    L9:
        boolean r3 = A18();
        String[] r2 = A0J;
        String r1 = r2[3];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L12;
        String[] r4 = A0J;
        r4[3] = "whWH7G9NZGoicUCMK8TGye";
        r4[4] = "jQqQ2QRGHP0rmsCqitHuog";
        if (r3 == false) goto L16;
        return;
    L16:
        if (this.A04 == false) goto L20;
    L17:
        this.A01.AAn();
        return;
    L20:
        return;
    L12:
        throw new RuntimeException();
    L8:
        if (this.A05 == true) goto L17;
        goto L9
    }

    private void A05(View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r4.getLayoutParams();
        if (r2 != null) goto L7;
        return;
    L7:
        r2.addRule(13, -1);
        r4.setLayoutParams(r2);
    }

    public static void A06(View r3) {
        r3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC3447Lo.A0K(r3);
    }

    public static /* synthetic */ void A07(BK r0) {
        r0.A03();
    }

    public static /* synthetic */ void A08(BK r0) {
        r0.A02();
    }

    public static /* synthetic */ void A09(BK r0) {
        r0.A04();
    }

    public static /* synthetic */ boolean A0A(BK r0, boolean r1) {
        r0.A05 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0B(BK r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A14() {
        if (A18() == false) goto L8;
        C3554Pr r0 = this.A02;
        if (r0 == null) goto L9;
        r0.A01();
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A15() {
        if (A18() == false) goto L8;
        A16();
        C3554Pr r1 = this.A02;
        if (r1 == null) goto L9;
        r1.A05(QM.A02);
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final void A16() {
        float r1 = this.A07.A0P().getVolume();
        if (A18() == false) goto L10;
        C3554Pr r0 = this.A02;
        if (r0 == null) goto L11;
        float newVolume = r0.getVolume();
        if (r1 == newVolume) goto L12;
        this.A02.setVolume(r1);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final boolean A17() {
        if (A18() == false) goto L10;
        C3554Pr r0 = this.A02;
        if (r0 == null) goto L10;
        if (r0.A06() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.TS
    public final boolean A18() {
        return this.A03;
    }

    public final void A19(Map<String, String> extraParams) {
        C3554Pr r0 = this.A02;
        if (r0 == null) goto L8;
        r0.A02();
        if (A18() == false) goto L9;
        this.A02.A04(getAdEventManager(), this.A0E, extraParams);
        return;
    L9:
        return;
    }

    public final C3554Pr getVideoView() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.OL, android.view.View
    public final void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas r9) {
        this.A0G.reset();
        this.A0H.set(0.0f, 0.0f, getWidth(), getHeight());
        int r5 = 0;
        int radius = getResources().getConfiguration().orientation;
        boolean r6 = true;
        if (radius != 1) goto L11;
    L4:
        if (r6 == false) goto L6;
        r5 = A0K;
    L6:
        this.A0G.addRoundRect(this.A0H, r5, r5, Path.Direction.CW);
        r9.drawPath(this.A0G, this.A0F);
        RectF r4 = this.A0H;
        int r3 = A0L;
        int radius2 = getWidth();
        float r1 = radius2 - r3;
        int radius3 = getHeight();
        r4.set(r3, 0.0f, r1, radius3 - r3);
        if (r6 == false) goto L9;
        r5 = A0M;
    L9:
        this.A0G.addRoundRect(this.A0H, r5, r5, Path.Direction.CW);
        r9.clipPath(this.A0G);
        super.onDraw(r9);
        return;
    L11:
        r6 = false;
        goto L4
    }

    public void setCTAInfo(C1Q r3, Map<String, String> extraData) {
        getCtaButton().setCta(r3, this.A0E, extraData);
    }

    public void setImageUrl(String r4) {
        MZ r1 = this.A00;
        if (r1 == null) goto L5;
        r1.setVisibility(0);
        new AsyncTaskC3657Tq(this.A00, this.A08).A04().A06(new C3649Ti(this, null)).A07(r4);
    L5:
        C3554Pr r2 = this.A02;
        if (r2 == null) goto L9;
        r2.setVisibility(8);
        return;
    }

    public void setIsVideo(boolean r1) {
        this.A03 = r1;
    }

    public void setOnAssetsLoadedListener(InterfaceC3527Oq r1) {
        this.A01 = r1;
    }

    public void setUpImageView(C3780Yn r4) {
        this.A00 = new MZ(r4);
        if (C3369Ih.A16(r4) == false) goto L5;
        AbstractC3496Nl.A00(this.A00, C3369Ih.A17(r4), new ViewOnClickListenerC3507Nw(this));
    L5:
        A06(this.A00);
    }

    public void setUpMediaContainer(C3780Yn r3) {
        RelativeLayout r0 = new RelativeLayout(r3);
        this.A06 = r0;
        A06(r0);
        MZ r1 = this.A00;
        if (r1 == null) goto L5;
        this.A06.addView(r1);
        A05(this.A00);
    L5:
        C3554Pr r2 = this.A02;
        if (r2 == null) goto L8;
        this.A06.addView(r2);
        A05(this.A02);
    L8:
        addView(this.A06);
    }

    public void setUpVideoView(C3780Yn r4) {
        this.A02 = new C3554Pr(r4, new JA(this.A0E, getAdEventManager()));
        if (C3369Ih.A18(r4) == false) goto L5;
        AbstractC3496Nl.A00(this.A02, C3369Ih.A19(r4), new ViewOnClickListenerC3508Nx(this));
    L5:
        A06(this.A02);
    }

    private void setUpView(C3780Yn r1) {
        setUpImageView(r1);
        setUpVideoView(r1);
        setUpMediaContainer(r1);
    }

    public void setVideoPlaceholderUrl(String r2) {
        C3554Pr r0 = this.A02;
        if (r0 == null) goto L6;
        r0.setPlaceholderUrl(r2);
        return;
    }

    public void setVideoUrl(String r6) {
        MZ r4 = this.A00;
        if (r4 != null) goto L5;
    L7:
        C3554Pr r1 = this.A02;
        if (r1 == null) goto L13;
        r1.setVisibility(0);
        this.A02.setVideoURI(r6);
        this.A02.A03(this.A0D);
        this.A02.A03(this.A09);
        this.A02.A03(this.A0B);
        this.A02.A03(this.A0A);
        this.A02.A03(this.A0C);
        return;
    L13:
        return;
    L5:
        if (A0J[5].length() == 10) goto L12;
        A0J[2] = "s54OOOYMcUndmM7F";
        r4.setVisibility(8);
        goto L7
    L12:
        throw new RuntimeException();
    }
}
