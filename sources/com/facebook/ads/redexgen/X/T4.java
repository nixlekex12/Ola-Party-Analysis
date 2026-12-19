package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class T4 extends PQ {
    public static byte[] A0W;
    public static String[] A0X;
    public static final int A0Y = 0;
    public static final int A0Z = 0;
    public static final int A0a = 0;
    public static final int A0b = 0;
    public static final int A0c = 0;
    public static final int A0d = 0;
    public static final int A0e = 0;
    public static final int A0f = 0;
    public static final int A0g = 0;
    public static final int A0h = 0;
    public C1P A00;
    public L9 A01;
    public QM A02;
    public KI A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final C3780Yn A0C;
    public final AbstractC3499No A0D;
    public final ViewOnClickListenerC3652Tl A0E;
    public final InterfaceC3540Pd A0F;
    public final Q5 A0G;
    public final SF A0H;
    public final SA A0I;
    public final C9I A0J;
    public final AbstractC3557Pu A0K;
    public final AbstractC3555Ps A0L;
    public final AbstractC3524On A0M;
    public final O7 A0N;
    public final NX A0O;
    public final NQ A0P;
    public final LX A0Q;
    public final C3429Kw A0R;
    public final KP A0S;
    public final KA A0T;
    public final boolean A0U;
    public final boolean A0V;

    public static String A08(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0W, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0W = new byte[]{-55, -43, -45, -108, -52, -57, -55, -53, -56, -43, -43, -47, -108, -57, -54, -39, -108, -49, -44, -38, -53, -40, -39, -38, -49, -38, -49, -57, -46, -108, -55, -46, -49, -55, -47, -53, -54, 27, 14, 32, 10, 27, 13, 14, 13, 8, 31, 18, 13, 14, 24};
    }

    static {
        A0X = new String[]{"zF", "YuhgBsbCJ4GENG72FYuTSQ3UxVCmrs0t", "RSfzcHToFNO8jc1tX2m0S0AZ0vbf9kKl", "p", "lGjhRdALEILVIUsiuWCm6MXJK2R8L6Co", "wXQvDYR5huLQKlTsBS5mG0rN7ygrQvR2", "AYgBJnzxyMi9rrwHO3oB8yOhTSWVLxNu", "3k2Jytm7iEKA6X2jmmGhgFSNDYaf4AHR"};
        A0D();
        A0b = (int) (LD.A02 * 48.0f);
        int r2 = AbstractC29962p.A01(-1, 77);
        A0Z = r2;
        A0g = (int) (LD.A02 * 26.0f);
        A0h = (int) (LD.A02 * 12.0f);
        A0d = (int) (LD.A02 * 12.0f);
        A0e = (int) (LD.A02 * 44.0f);
        A0c = (int) (LD.A02 * 8.0f);
        A0f = (int) (LD.A02 * 16.0f);
        A0a = AbstractC29962p.A01(r2, 90);
        A0Y = (int) (LD.A02 * 4.0f);
    }

    public T4(C3780Yn r19, J2 r20, AbstractC3883b5 r21, C30856c r22, InterfaceC3468Mj r23, int r24, MC r25, JA r26, int r27, int r28, int r29, boolean r30, int r31, boolean r32, boolean r33, boolean r34, InterfaceC3540Pd r35) {
        super(r19, r23, r20, r21, r24, r33, r34, r25);
        this.A04 = false;
        this.A05 = false;
        this.A07 = false;
        AV r12 = new AV(this);
        this.A0O = r12;
        AO r11 = new AO(this);
        this.A0N = r11;
        A9 r10 = new A9(this);
        this.A0M = r10;
        A4 r9 = new A4(this);
        this.A0P = r9;
        A3 r8 = new A3(this);
        this.A0K = r8;
        A2 r6 = new A2(this);
        this.A0L = r6;
        this.A0C = r19;
        this.A0R = new C3429Kw(r19, r26);
        this.A0S = new KP(r19);
        this.A0A = r31;
        this.A0V = r32;
        this.A09 = r27;
        this.A0B = r28;
        this.A0F = r35;
        this.A08 = r29;
        this.A0U = r30;
        this.A0G = new Q5(r19, r20, this.A05);
        if (r28 != 1) goto L13;
        C1P r0 = this.A05.A0w().A01();
    L5:
        this.A00 = r0;
        SA r7 = new SA(r19);
        this.A0I = r7;
        r7.getEventBus().A03(new AbstractC31428s[]{r12, r11, r10, r9, r8, r6});
        C9I r13 = new C9I(r19, r20, r7, r21.A12());
        this.A0J = r13;
        A0C();
        r7.setVideoURI(r22.A0S(this.A05.A0x().A0D().A08()));
        A0B();
        C3648Th r14 = A05();
        this.A0D = r14;
        KA r1 = new KA(r14, 400, 100, 0);
        this.A0T = r1;
        r1.A3Y(true, false);
        this.A0Q = new LX(true);
        A0E();
        ViewOnClickListenerC3652Tl r2 = r14.getCTAButton();
        this.A0E = r2;
        AbstractC3447Lo.A0G(1001, r2);
        A0A();
        A09();
        r14.bringToFront();
        if (C3369Ih.A1W(r19) == false) goto L9;
        r19.A0A().AGv(r7, this.A05.A12(), true);
    L9:
        if (C3369Ih.A1X(r19) == false) goto L12;
        this.A0H = new SF(r19, r20, r7, this.A05.A12(), r13, null);
        return;
    L12:
        this.A0H = null;
        return;
    L13:
        r0 = this.A05.A0w().A00();
        goto L5
    }

    public static /* synthetic */ int A03(T4 r0) {
        return r0.A0A;
    }

    public static /* synthetic */ int A04(T4 r0) {
        return r0.A09;
    }

    private C3648Th A05() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(12);
        if (this.A05.A0P().equals(A08(37, 14, 125)) == false) goto L11;
        String r10 = QP.A04.A02();
    L5:
        C3780Yn r5 = this.A0C;
        int r6 = A0b;
        if (this.A05.A0x().A0E().A00() != C1L.A05) goto L10;
        boolean r7 = true;
    L8:
        C3648Th r4 = new C3648Th(r5, r6, r7, getColors(), this.A05.A0x().A0F().A06(), r10, this.A07, this.A09, this.A0B, this.A08, this.A05.A0y());
        AbstractC3447Lo.A0G(1008, r4);
        r4.A0A(this.A0B);
        addView(r4, r3);
        r4.setInfo(this.A05.A0x().A0E(), this.A05.A0x().A0F(), this.A05.A12(), this.A05.A10().A01(), null);
        return r4;
    L10:
        r7 = false;
        goto L8
    L11:
        r10 = A08(0, 37, 58);
        goto L5
    }

    public static /* synthetic */ InterfaceC3540Pd A06(T4 r0) {
        return r0.A0F;
    }

    public static /* synthetic */ SA A07(T4 r0) {
        return r0.A0I;
    }

    private void A09() {
        this.A0S.A06(-1, A0Z);
        KP r1 = this.A0S;
        int r0 = A0h;
        r1.setPadding(r0, r0, r0, r0);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, A0g);
        r2.addRule(12);
        addView(this.A0S, r2);
    }

    private void A0A() {
        C3429Kw r1 = this.A0R;
        int r0 = A0d;
        r1.setPadding(r0, r0, r0, r0);
        int r2 = A0e;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.setMargins(0, MB.A00, A0c, 0);
        r3.addRule(11);
        r3.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0I, videoViewParams);
        addView(this.A0R, r3);
    }

    private void A0B() {
        postDelayed(new T7(this), C3369Ih.A0L(this.A0C));
    }

    private void A0C() {
        this.A0I.A0c(this.A0S);
        this.A0I.A0c(this.A0R);
        if (TextUtils.isEmpty(this.A05.A0x().A0D().A07()) == true) goto L5;
        C7R r1 = new C7R(this.A0C);
        this.A0I.A0c(r1);
        r1.setImage(this.A05.A0x().A0D().A07());
    L5:
        this.A0I.A0c(new C7H(this.A0C));
    }

    private final void A0E() {
        View r5 = this.A0D.getExpandableLayout();
        if (r5 == null) goto L9;
        KI r1 = this.A03;
        if (r1 == null) goto L7;
        this.A0Q.A0I(r1);
    L7:
        C1P r8 = this.A05.A0w().A01();
        this.A0Q.A0I(new KC(this.A0D.getCTAButton(), 300, -1, r8.A09(true)));
        int r2 = A0Z;
        int r0 = A0a;
        int r3 = A0Y;
        Drawable r4 = AbstractC3447Lo.A08(r2, r0, r3);
        Drawable endDrawable = AbstractC3447Lo.A05(r8.A08(true), r3);
        this.A0Q.A0I(new KM(this.A0D.getCTAButton(), 300, r4, endDrawable));
        this.A0Q.A0I(new KF(r5, 150, false));
        this.A0Q.A9R(this.A0I);
        this.A0Q.A0H(2300);
        return;
    }

    public static /* synthetic */ void A0F(T4 r0, AnonymousClass93 r1) {
        r0.A0G(r1);
    }

    private void A0G(AnonymousClass93 r4) {
        if (this.A0I.getState() == RB.A02) goto L6;
        return;
    L6:
        if (C3369Ih.A1D(this.A0C) == false) goto L9;
        postDelayed(new T6(this, r4), 5000);
        return;
    }

    public static /* synthetic */ boolean A0H(T4 r0) {
        return r0.A07;
    }

    public static /* synthetic */ boolean A0I(T4 r0) {
        return r0.A0V;
    }

    public static /* synthetic */ boolean A0J(T4 r0, boolean r1) {
        r0.A07 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A0z() {
        L9 r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A06();
    L6:
        if (C3369Ih.A1W(this.A0C) == false) goto L8;
        this.A0C.A0A().AGk(this.A0I);
    L8:
        SF r1 = this.A0H;
        if (r1 == null) goto L11;
        r1.A0C();
    L11:
        SA r2 = this.A0I;
        if (r2 == null) goto L14;
        r2.getEventBus().A04(new AbstractC31428s[]{this.A0O, this.A0N, this.A0M, this.A0P, this.A0K, this.A0L});
        AbstractC3447Lo.A0H(this.A0I);
        this.A0I.A0V();
    L14:
        this.A0J.A0i();
        View[] r4 = new View[3];
        r4[0] = this.A0I;
        KP r3 = this.A0S;
        String[] r5 = A0X;
        if (r5[0].length() == r5[3].length()) goto L19;
        A0X[2] = "4e1dr9g4n9kT22ZIdoKy0n8REVoGbgbF";
        r4[1] = r3;
        r4[2] = this.A0R;
        AbstractC3447Lo.A0a(r4);
        this.A0B.A0V();
        return;
    L19:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A10() {
        this.A0C.A0E().A4F();
        this.A04 = true;
        AbstractC3447Lo.A0T(this);
        AbstractC3447Lo.A0H(this.A0I);
        AbstractC3447Lo.A0a(new View[]{this.A0I, this.A0S, this.A0R});
        Pair<Q4, View> r2 = this.A0G.A03(this.A0E);
        View r4 = (View) r2.second;
        AbstractC3447Lo.A0G(1101, r4);
        switch(PR.A00[((Q4) r2.first).ordinal()]) {
            case 1: goto L15;
            case 2: goto L14;
            default: goto L5;
        };
    L14:
        AbstractC3447Lo.A0a(new View[]{this.A0D});
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        int r0 = A0f;
        r1.setMargins(r0, r0, r0, r0);
        addView(r4, r1);
        goto L5
    L15:
        this.A0D.setVisibility(0);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r3.setMargins(0, MB.A00, 0, 0);
        r3.addRule(2, this.A0D.getId());
        addView(r4, r3);
    L5:
        if (this.A08 == 0) goto L7;
    L13:
        this.A05 = true;
        this.A0F.AD7(true);
        return;
    L7:
        if (this.A0U == false) goto L13;
        if (this.A0V == false) goto L11;
        this.A0F.AGq();
    L11:
        L9 r5 = new L9(this.A0A, 100.0f, 100, new Handler(Looper.getMainLooper()), new T5(this));
        this.A01 = r5;
        r5.A07();
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A11() {
        SA r1 = this.A0I;
        if (this.A05.A0x().A0D().A09() == false) goto L7;
        float r0 = 0.0f;
    L5:
        r1.setVolume(r0);
        this.A0I.A0b(QM.A02, 20);
        return;
    L7:
        r0 = 1.0f;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A12(boolean r4) {
        L9 r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A06();
    L6:
        if (this.A0I.A0i() == false) goto L8;
        return;
    L8:
        this.A02 = this.A0I.getVideoStartReason();
        this.A06 = r4;
        this.A0I.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A13(boolean r5) {
        L9 r0 = this.A01;
        if (r0 == null) goto L12;
        if (r0.A05() == true) goto L12;
        L9 r3 = this.A01;
        if (A0X[5].charAt(17) != 'S') goto L9;
        String[] r2 = A0X;
        r2[7] = "pObqmm4LdTsqTcUgL7kozPbufRCkwYZC";
        r2[6] = "5szeP9lNqMFVM0rzjOQcuK8NUDwg7u3G";
        r3.A07();
        goto L12
    L9:
        throw new RuntimeException();
    L12:
        if (this.A04 == false) goto L14;
        return;
    L14:
        if (this.A0I.getState() == RB.A06) goto L23;
        QM r4 = this.A02;
        if (r4 != null) goto L18;
        return;
    L18:
        if (this.A06 == false) goto L20;
        if (r5 == true) goto L20;
        return;
    L20:
        this.A0I.A0b(r4, 19);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A14() {
        if (this.A08 != 2) goto L5;
        return false;
    L5:
        if (this.A05.A0x().A0O() == true) goto L7;
        return false;
    L7:
        if (this.A04 == true) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A15() {
        return this.A04;
    }

    public C1P getColors() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public C3539Pc getFullScreenAdStyle() {
        return new C3539Pc(true, C3539Pc.A06, this.A05.A0w().A01(), ViewOnClickListenerC3652Tl.A08(this.A05), this.A05.A0w().A01().A07(true), this.A05.A0x().A0D().A07());
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public C3439Lg getTouchDataRecorder() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.PQ, android.view.View
    public final void onConfigurationChanged(Configuration r6) {
        super.onConfigurationChanged(r6);
        if (this.A04 == false) goto L5;
        return;
    L5:
        if (r6.orientation != 1) goto L9;
        C1P r0 = this.A05.A0w().A01();
    L7:
        this.A00 = r0;
        this.A0E.setViewShowsOverMedia(true);
        this.A0E.setUpButtonColors(this.A00);
        this.A0D.A0A(r6.orientation);
        return;
    L9:
        C1C r3 = this.A05.A0w();
        if (A0X[4].charAt(4) != 'R') goto L12;
        A0X[1] = "uYIsd2DhsQ91Wp0xmXJ9348eeMLtSRMf";
        r0 = r3.A00();
        goto L7
    L12:
        throw new RuntimeException();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        super.onLayout(r6, r7, r8, r9, r10);
        View r4 = this.A0D.getExpandableLayout();
        if (r4 == null) goto L9;
        if (r6 == true) goto L6;
        return;
    L6:
        if (this.A03 != null) goto L11;
        KI r1 = new KI(r4, 300, r4.getHeight(), 0);
        this.A03 = r1;
        this.A0Q.A0I(r1);
        this.A0Q.A0G();
        return;
    L11:
        return;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        if (r2 == false) goto L6;
        A13(false);
        return;
    L6:
        A12(false);
    }
}
