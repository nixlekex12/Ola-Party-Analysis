package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9Q extends AbstractC3633Ss {
    public static byte[] A0L;
    public static String[] A0M;
    public OL A00;
    public Q7 A01;
    public QM A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final C5T A09;
    public final SF A0A;
    public final SA A0B;
    public final C9I A0C;
    public final AbstractC3557Pu A0D;
    public final AbstractC3555Ps A0E;
    public final AbstractC3524On A0F;
    public final O7 A0G;
    public final NX A0H;
    public final NQ A0I;
    public final C3429Kw A0J;
    public final KP A0K;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0L, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0L = new byte[]{-3, 21, 7, 5, 21, -1};
    }

    static {
        A0M = new String[]{"Mriq29lS8vjEPztqvg4mnlhqPa1pf4jw", "J0ebGdEZD5oKohgNzUxMA3JiHaSF4bRJ", "IT9tvlYp44pYwsfxgtsksFS", "El43mrOkb3qqMjbYlNbneDDC3riKbt8u", "SsyQgLhJr8BA6K4Jeu0226NIXlotTSUK", "5pKSfcHcmxRzGJ6MCKbxSHPk9j0pnkgf", "vZ9Xs81YGHnjRjGsoTeSsIOHxP", "Y9Sammkz"};
        A08();
    }

    public C9Q(C3780Yn r17, InterfaceC3468Mj r18, J2 r19, AbstractC3883b5 r20, C30856c r21, MC r22) {
        super(r17, r18, r19, r20, r21, r22);
        this.A09 = new C3622Sh(this);
        NX r1 = new C9X(this);
        this.A0H = r1;
        O7 r12 = new C9V(this);
        this.A0G = r12;
        AbstractC3524On r11 = new C9U(this);
        this.A0F = r11;
        NQ r10 = new C9T(this);
        this.A0I = r10;
        AbstractC3557Pu r9 = new C9S(this);
        this.A0D = r9;
        C9R r7 = new C9R(this);
        this.A0E = r7;
        boolean r3 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = false;
        this.A05 = false;
        this.A04 = false;
        SA r5 = new SA(this.A03);
        this.A0B = r5;
        r5.setFunnelLoggingHandler(this.A05);
        r5.getEventBus().A03(new AbstractC31428s[]{r1, r12, r11, r10, r9, r7});
        C9I r4 = new C9I(this.A03, this.A04, r5, this.A01.A12());
        this.A0C = r4;
        if (C3369Ih.A1X(this.A03) == false) goto L24;
        this.A0A = new SF(this.A03, this.A04, r5, this.A01.A12(), r4, null);
    L5:
        this.A01 = new Q7(this.A03, this.A09, this.A01.A0T(), r22);
        this.A0J = new C3429Kw(this.A03, this.A05);
        this.A0K = new KP(this.A03);
        A07();
        r5.setVideoURI(this.A02.A0S(this.A01.A0x().A0D().A08()));
        A05();
        int r6 = this.A01.A0x().A0D().A03();
        if (C3369Ih.A1w(this.A03) == false) goto L20;
        if (r6 != 0) goto L19;
        boolean r0 = true;
    L9:
        this.A05 = r0;
    L11:
        if (this.A01.A0x().A0M() == true) goto L13;
    L15:
        this.A03 = r3;
        AbstractC3447Lo.A0M(this, this.A01.A0w().A01().A07(true));
        if (C3369Ih.A1q(this.A03) == false) goto L25;
        this.A07.setProgressSpinnerInvisible(true);
        return;
    L25:
        return;
    L13:
        if (this.A01.A0x().A0D().A02() <= 0) goto L15;
        r3 = true;
        goto L15
    L19:
        r0 = false;
        goto L9
    L20:
        if (r6 > 0) goto L23;
        boolean r2 = true;
    L22:
        this.A05 = r2;
        goto L11
    L23:
        r2 = false;
        goto L22
    L24:
        this.A0A = null;
        goto L5
    }

    private OL A00(int r10) {
        return OM.A00(new OO(this.A03, this.A04, this.A08, this.A01, this.A0B, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(r10).A0F(this.A0J).A0I(this.A0K).A0K(), null, true);
    }

    public static /* synthetic */ OL A01(C9Q r0) {
        return r0.A00;
    }

    public static /* synthetic */ SA A02(C9Q r0) {
        return r0.A0B;
    }

    private void A04() {
        this.A0B.postDelayed(new C3621Sg(this), C3369Ih.A0K(this.A03));
    }

    private void A05() {
        this.A0B.postDelayed(new C3620Sf(this), C3369Ih.A0L(this.A03));
    }

    private void A06() {
        this.A05 = true;
        this.A07.A04();
        OL r0 = this.A00;
        if (r0 == null) goto L6;
        r0.A0y();
        return;
    }

    private void A07() {
        this.A0B.A0c(this.A0K);
        this.A0B.A0c(this.A0J);
        if (TextUtils.isEmpty(this.A01.A0x().A0D().A07()) == true) goto L5;
        C7R r1 = new C7R(this.A03);
        this.A0B.A0c(r1);
        r1.setImage(this.A01.A0x().A0D().A07());
    L5:
        C7C r3 = new C7C(this.A03, true, this.A05);
        this.A0B.A0c(r3);
        this.A0B.A0c(new L7(r3, QZ.A03, true));
        this.A0B.A0c(new C7H(this.A03));
    }

    public static /* synthetic */ void A09(C9Q r0, C9H r1, boolean r2, boolean r3) {
        r0.A0D(r1, r2, r3);
    }

    public static /* synthetic */ void A0A(C9Q r0, AnonymousClass93 r1) {
        r0.A0F(r1);
    }

    public static /* synthetic */ void A0B(C9Q r0, AnonymousClass93 r1) {
        r0.A0E(r1);
    }

    public static /* synthetic */ void A0C(C9Q r0, String r1) {
        r0.A0G(r1);
    }

    private void A0D(C9H r5, boolean r6, boolean r7) {
        if (this.A06 == false) goto L6;
        return;
    L6:
        if (A0M[6].length() != 26) goto L8;
        String[] r2 = A0M;
        r2[2] = "N5ZIPH8mvSXK1CHoPTlSEsF";
        r2[7] = "PVGkj9Ta";
        this.A06 = true;
        if (this.A05 == true) goto L12;
        A06();
    L12:
        OL r0 = this.A00;
        if (r0 == null) goto L15;
        r0.A0B(r5);
    L15:
        this.A07.setToolbarActionMessage(A03(0, 0, 25));
        A0H(r6, r7);
        this.A07.setToolbarActionMode(getCloseButtonStyle());
        return;
    L8:
        throw new RuntimeException();
    }

    private void A0E(AnonymousClass93 r5) {
        if (this.A0B.getState() == RB.A02) goto L6;
        return;
    L6:
        if (C3369Ih.A1D(this.A03) == false) goto L9;
        this.A0B.postDelayed(new C3623Si(this, r5), 5000);
        return;
    }

    private void A0F(AnonymousClass93 r8) {
        int r4 = r8.A00();
        if (this.A03 == false) goto L12;
        int currentPosMs = r4 / 1000;
        int r6 = this.A01.A0x().A0D().A02() - currentPosMs;
        if (ViewOnClickListenerC3652Tl.A08(this.A01) == true) goto L8;
        if (r6 <= 0) goto L18;
        this.A07.setToolbarActionMessage(this.A01.A11().A02().replace(A03(0, 6, 74), String.valueOf(r6)));
        goto L8
    L18:
        this.A07.setToolbarActionMessage(A03(0, 0, 25));
    L8:
        if (r6 > 0) goto L12;
        String[] r2 = A0M;
        String r1 = r2[2];
        String r0 = r2[7];
        int totalSecondsForReward = r1.length();
        int currentPosMs2 = r0.length();
        if (totalSecondsForReward == currentPosMs2) goto L20;
        String[] r3 = A0M;
        r3[0] = "PXM0w4DTcyhv6xVVxlaJPbpxowOdlGPl";
        r3[4] = "ZagmJHoPVKqTZKI94Zh80WtjAbW4VeCE";
        A0H(false, false);
        goto L12
    L20:
        throw new RuntimeException();
    L12:
        int currentPosMs3 = this.A01.A0x().A0D().A03();
        float r5 = currentPosMs3 * 1000.0f;
        int currentPosMs4 = this.A0B.getDuration();
        float seenPercentage = r4 / Math.min(r5, currentPosMs4);
        this.A07.setProgress(100.0f * seenPercentage);
        if (seenPercentage >= 1.0f) goto L15;
        return;
    L15:
        if (this.A05 == true) goto L22;
        A06();
        MB r7 = this.A07;
        int currentPosMs5 = getCloseButtonStyle();
        r7.setToolbarActionMode(currentPosMs5);
        return;
    }

    private void A0G(String r6) {
        int r4 = 0;
        int r3 = 0;
        SA r0 = this.A0B;
        if (r0 == null) goto L5;
        r4 = r0.getCurrentPositionInMillis();
        r3 = this.A0B.getDuration();
        this.A0B.A0Z(3);
    L5:
        this.A03.A0E().A2z(r6);
        if (C3369Ih.A1E(this.A03) == false) goto L9;
        A0D(new C9H(r4, r3), false, true);
        return;
    L9:
        MC r5 = this.A08;
        int duration = A0M[3].charAt(0);
        if (duration == 122) goto L13;
        A0M[3] = "uhCmlX27t5rzSWT78KYVdoY12DutI5Be";
        r5.A43(this.A09.A6y());
        this.A08.A43(this.A09.A6u());
        return;
    L13:
        throw new RuntimeException();
    }

    private synchronized void A0H(boolean r4, boolean r5) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == false) goto L13;
        if (r4 == true) goto L13;
        if (r5 == true) goto L13;
        this.A08.A43(this.A09.A5s());     // Catch: Throwable -> L16
        this.A01.A05();     // Catch: Throwable -> L16
        this.A03 = false;     // Catch: Throwable -> L16
        OL r0 = this.A00;     // Catch: Throwable -> L16
        if (r0 == null) goto L11;
        r0.A0w();     // Catch: Throwable -> L16
    L11:
        monitor-exit(this);
        return;
    L13:
        this.A03 = false;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public static /* synthetic */ boolean A0I(C9Q r0) {
        return r0.A05;
    }

    public static /* synthetic */ boolean A0J(C9Q r0) {
        return r0.A07;
    }

    public static /* synthetic */ boolean A0K(C9Q r0) {
        return r0.A08;
    }

    public static /* synthetic */ boolean A0L(C9Q r0, boolean r1) {
        r0.A07 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0M(C9Q r0, boolean r1) {
        r0.A08 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final void A0Q() {
        AbstractC3447Lo.A0L(this.A00);
        AbstractC3447Lo.A0L(this.A07);
        SA r1 = this.A0B;
        if (this.A01.A0x().A0D().A09() == false) goto L17;
        float r0 = 0.0f;
    L5:
        r1.setVolume(r0);
        this.A0B.A0b(QM.A02, 20);
        OL r2 = this.A00;
        if (r2 != null) goto L8;
    L10:
        OL r3 = this.A00;
        if (r3 != null) goto L13;
    L15:
        A04();
        return;
    L13:
        if (this.A05 == true) goto L15;
        r3.A0z();
        goto L15
    L8:
        if (this.A03 == false) goto L10;
        r2.A0x();
        goto L10
    L17:
        r0 = 1.0f;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final void A0S(C5V r5) {
        r5.A0N(this.A09);
        int orientation = r5.A0J().getResources().getConfiguration().orientation;
        OL r1 = A00(orientation);
        this.A00 = r1;
        addView(r1, AbstractC3633Ss.A0E);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        AbstractC3447Lo.A0H(this.A00);
        AbstractC3447Lo.A0H(this.A07);
        OL r0 = this.A00;
        if (r0 != null) goto L5;
    L9:
        boolean r2 = false;
    L7:
        setUpFullscreenMode(r2);
        return;
    L5:
        if (r0.A11() == false) goto L9;
        r2 = true;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss
    public final boolean A0T() {
        OL r1 = this.A00;
        if (r1 != null) goto L5;
    L8:
        return false;
    L5:
        if (r1.A12(this.A03) == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r4) {
        if (this.A0B.A0i() == false) goto L5;
        return;
    L5:
        this.A02 = this.A0B.getVideoStartReason();
        this.A04 = r4;
        this.A0B.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r7) {
        if (this.A0B.A0j() == false) goto L5;
        return;
    L5:
        if (this.A06 == false) goto L8;
        return;
    L8:
        if (this.A0B.getState() == RB.A06) goto L21;
        QM r5 = this.A02;
        if (r5 != null) goto L12;
        return;
    L12:
        if (this.A04 == false) goto L14;
        if (r7 == true) goto L14;
        return;
    L14:
        SA r4 = this.A0B;
        String[] r2 = A0M;
        String r1 = r2[0];
        String r3 = r2[4];
        if (r1.charAt(8) == r3.charAt(8)) goto L19;
        A0M[1] = "5vrQw9TAnlgebYwA7tbvLzoGHglPMjBr";
        r4.A0b(r5, 19);
        return;
    L19:
        throw new RuntimeException();
    }

    private int getCloseButtonStyle() {
        OL r0 = this.A00;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3633Ss, com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        super.onDestroy();
        if (C3369Ih.A1W(this.A03) == false) goto L5;
        this.A03.A0A().AGk(this.A0B);
    L5:
        OL r0 = this.A00;
        if (r0 == null) goto L8;
        r0.A0v();
    L8:
        SA r1 = this.A0B;
        if (r1 != null) goto L11;
    L14:
        SF r2 = this.A0A;
        if (r2 == null) goto L17;
        r2.A0C();
    L17:
        this.A0C.A0i();
        return;
    L11:
        if (this.A06 == true) goto L13;
        r1.A0a(QH.A05);
    L13:
        this.A0B.getEventBus().A04(new AbstractC31428s[]{this.A0H, this.A0G, this.A0F, this.A0I, this.A0D, this.A0E});
        this.A0B.A0V();
        goto L14
    }

    public void setServerSideRewardHandler(Q7 r1) {
        this.A01 = r1;
    }
}
