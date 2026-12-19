package com.facebook.ads.redexgen.X;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3638Sx extends PQ {
    public static byte[] A0k;
    public static String[] A0l;
    public static final int A0m = 0;
    public static final int A0n = 0;
    public static final int A0o = 0;
    public static final int A0p = 0;
    public static final int A0q = 0;
    public static final int A0r = 0;
    public static final int A0s = 0;
    public static final int A0t = 0;
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Handler A08;
    public InputMethodManager A09;
    public LinearLayout A0A;
    public LinearLayout A0B;
    public TextView A0C;
    public C1P A0D;
    public NJ A0E;
    public NK A0F;
    public U1 A0G;
    public C3525Oo A0H;
    public QM A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final AbstractC29370h A0T;
    public final C3780Yn A0U;
    public final JA A0V;
    public final FullScreenAdToolbar A0W;
    public final InterfaceC3540Pd A0X;
    public final SF A0Y;
    public final SA A0Z;
    public final C9I A0a;
    public final AbstractC3557Pu A0b;
    public final AbstractC3555Ps A0c;
    public final AbstractC3524On A0d;
    public final O7 A0e;
    public final NX A0f;
    public final NQ A0g;
    public final C3429Kw A0h;
    public final KP A0i;
    public final Runnable A0j;

    public static String A0M(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0k, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 48);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0Y() {
        A0k = new byte[]{-28, -19, -22, -28, -20, -32, -12, -16, -10, -13, -28, -26, -65, -67, -52, -86, -71, -49, -96, -67, -63, -65, -64, -52, -50, -45, -43, -38, -39, -60, -46, -54, -39, -51, -44, -55, 23, 21, 7, 20, 5, 14, 11, 5, 13, 1, 8, 11, 14, 22, 7, 20, 7, 6, 1, -13, -8, -18, -7, 1, 14};
    }

    static {
        A0l = new String[]{"b5G1zrconZ3ixGT2ifmSYAvyf5qvuioM", "E7ePxMRKQj8Nsj11XAZX", "RYnvJIfy7H", "sKG7dsg9roBnaoP9H0Iom", "yy1EwMPcWWjeWCkN0IqWpK5f1Ty7r3W9", "FDFB", "dmJ0BH5on1aQmIo20RUb8HXj8gaX6ja3", "K5zlHDBh8uRMDNRgQaLPbhL7f5pOjpiq"};
        A0Y();
        A0m = (int) (LD.A02 * 4.0f);
        A0n = (int) (LD.A02 * 8.0f);
        A0o = AbstractC29962p.A01(-1, 77);
        A0s = (int) (LD.A02 * 26.0f);
        A0t = (int) (LD.A02 * 12.0f);
        A0q = (int) (LD.A02 * 12.0f);
        A0r = (int) (LD.A02 * 44.0f);
        A0p = (int) (LD.A02 * 8.0f);
    }

    public C3638Sx(C3780Yn r24, J2 r25, FullScreenAdToolbar r26, AbstractC3883b5 r27, C30856c r28, InterfaceC3468Mj r29, int r30, MC r31, JA r32, int r33, boolean r34, boolean r35, InterfaceC3540Pd r36) {
        super(r24, r29, r25, r27, r30, r34, r35, r31);
        this.A03 = 0;
        this.A0J = false;
        this.A0Q = false;
        this.A0N = false;
        this.A0P = false;
        this.A0O = false;
        this.A0M = false;
        this.A07 = 0;
        this.A02 = 0;
        this.A0j = new PZ(this);
        this.A0L = false;
        this.A0S = false;
        this.A01 = 0.0f;
        A1 r7 = new A1(this);
        this.A0f = r7;
        O7 r4 = new C31739z(this);
        this.A0e = r4;
        AbstractC3524On r3 = new C31729y(this);
        this.A0d = r3;
        NQ r2 = new C31529d(this);
        this.A0g = r2;
        AbstractC3557Pu r1 = new C31509b(this);
        this.A0b = r1;
        C31499a r0 = new C31499a(this);
        this.A0c = r0;
        this.A0W = r26;
        this.A08 = new Handler(Looper.getMainLooper());
        this.A09 = (InputMethodManager) r24.getSystemService(A0M(24, 12, 53));
        this.A0T = C29380i.A01(r24, r25, r27.A12(), AbstractC3431Ky.A00(r27.A0x().A0F().A05()), new HashMap(), false, true, r27.A0y());
        this.A0U = r24;
        this.A0V = r32;
        this.A0h = new C3429Kw(r24, r32);
        this.A0i = new KP(r24);
        this.A0X = r36;
        if (r33 != 1) goto L14;
        C1P r9 = this.A05.A0w().A01();
    L5:
        this.A0D = r9;
        SA r10 = new SA(r24);
        this.A0Z = r10;
        r10.getEventBus().A03(new AbstractC31428s[]{r7, r4, r3, r2, r1, r0});
        C9I r5 = new C9I(r24, r25, r10, r27.A12());
        this.A0a = r5;
        A0V();
        r10.setVideoURI(r28.A0S(this.A05.A0x().A0D().A08()));
        A0S();
        A0P();
        A0O();
        OA.A00(r24, this, r27.A0x().A0D().A07());
        setupLayoutConfiguration(false);
        A0U();
        A0T();
        postDelayed(new C3639Sy(this), 1000);
        if (C3369Ih.A1W(r24) == false) goto L9;
        r24.A0A().AGv(r10, this.A05.A12(), true);
    L9:
        if (C3369Ih.A1X(r24) == false) goto L13;
        this.A0Y = new SF(r24, r25, r10, this.A05.A12(), r5, null);
    L11:
        A0Z(r27.A0x());
        return;
    L13:
        this.A0Y = null;
        goto L11
    L14:
        r9 = this.A05.A0w().A00();
        goto L5
    }

    public static /* synthetic */ float A03(C3638Sx r0) {
        return r0.A00;
    }

    public static /* synthetic */ float A04(C3638Sx r0) {
        return r0.A01;
    }

    public static /* synthetic */ float A05(C3638Sx r0, float r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ float A06(C3638Sx r1, float r2) {
        float r0 = r1.A01 + r2;
        r1.A01 = r0;
        return r0;
    }

    public static /* synthetic */ int A07(C3638Sx r0) {
        return r0.A02;
    }

    public static /* synthetic */ int A08(C3638Sx r2) {
        int r1 = r2.A02;
        r2.A02 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ int A09(C3638Sx r0) {
        return r0.A07;
    }

    public static /* synthetic */ int A0A(C3638Sx r2) {
        int r1 = r2.A07;
        r2.A07 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ Handler A0B(C3638Sx r0) {
        return r0.A08;
    }

    public static /* synthetic */ InputMethodManager A0C(C3638Sx r0) {
        return r0.A09;
    }

    public static /* synthetic */ AbstractC29370h A0D(C3638Sx r0) {
        return r0.A0T;
    }

    public static /* synthetic */ JA A0E(C3638Sx r0) {
        return r0.A0V;
    }

    public static /* synthetic */ NJ A0F(C3638Sx r0) {
        return r0.A0E;
    }

    public static /* synthetic */ NK A0G(C3638Sx r0) {
        return r0.A0F;
    }

    public static /* synthetic */ U1 A0H(C3638Sx r0) {
        return r0.A0G;
    }

    public static /* synthetic */ C3525Oo A0I(C3638Sx r0) {
        return r0.A0H;
    }

    public static /* synthetic */ InterfaceC3540Pd A0J(C3638Sx r0) {
        return r0.A0X;
    }

    public static /* synthetic */ SA A0K(C3638Sx r0) {
        return r0.A0Z;
    }

    public static /* synthetic */ Runnable A0L(C3638Sx r0) {
        return r0.A0j;
    }

    private void A0N() {
        AbstractC3447Lo.A0J(this.A0B);
        LinearLayout r1 = new LinearLayout(this.A0U);
        this.A0B = r1;
        AbstractC3447Lo.A0R(r1, this.A0U);
        if (this.A0J == false) goto L9;
        int r3 = this.A04;
        String[] r2 = A0l;
        String r4 = r2[6];
        String r5 = r2[4];
        if (r4.charAt(10) == r5.charAt(10)) goto L11;
        String[] r6 = A0l;
        r6[3] = "eARj3wLLoGbDJmJ7QaGG8";
        r6[2] = "iGp5YEz0aP";
        int r0 = r3 / 4;
    L7:
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, r0);
        r7.addRule(12);
        this.A0B.setLayoutParams(r7);
        addView(this.A0B, 2);
        return;
    L11:
        throw new RuntimeException();
    L9:
        r0 = this.A04 / 5;
        goto L7
    }

    private void A0O() {
        this.A0i.A06(-1, A0o);
        KP r1 = this.A0i;
        int r0 = A0t;
        r1.setPadding(r0, r0, r0, r0);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, A0s);
        r2.addRule(12);
        addView(this.A0i, r2);
    }

    private void A0P() {
        C3429Kw r1 = this.A0h;
        int r0 = A0q;
        r1.setPadding(r0, r0, r0, r0);
        int r2 = A0r;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.setMargins(0, MB.A00, A0p, 0);
        r3.addRule(11);
        r3.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0Z, videoViewParams);
        addView(this.A0h, r3);
    }

    private void A0Q() {
        if (this.A05.A0l() == true) goto L5;
        return;
    L5:
        if (this.A0L == false) goto L9;
        this.A0L = false;
        A0i(A0M(36, 18, 114));
        return;
    }

    private void A0R() {
        if (this.A05.A0l() == false) goto L12;
        boolean r3 = this.A0L;
        String[] r2 = A0l;
        String r1 = r2[3];
        String r0 = r2[2];
        if (r1.length() == r0.length()) goto L11;
        A0l[1] = "kkPn6UZbIf4yuCbsGSZ";
        if (r3 == false) goto L13;
        this.A0L = false;
        Map<String, String> r4 = new C3493Ni().A03(null).A02(null).A05();
        r4.put(A0M(0, 12, 81), A0M(36, 18, 114));
        this.A07.A9W(this.A05.A12(), r4);
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    private void A0S() {
        postDelayed(new T0(this), C3369Ih.A0L(this.A0U));
    }

    private void A0T() {
        AbstractC3447Lo.A0J(this.A0A);
        LinearLayout r1 = new LinearLayout(this.A0U);
        this.A0A = r1;
        r1.setOrientation(1);
        AbstractC3447Lo.A0K(this.A0A);
        A0W();
        this.A0A.setBackgroundColor(-1);
        addView(this.A0A);
    }

    private void A0U() {
        View r3 = this.A0Z;
        if (this.A05.A0l() == false) goto L5;
        r3.setOnClickListener(new ViewOnClickListenerC3538Pb(this));
    L5:
        AbstractC3447Lo.A0J(r3);
        AbstractC3447Lo.A0K(r3);
        RelativeLayout.LayoutParams mediaLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
        mediaLayoutParams.addRule(15);
        addView(r3, 1, mediaLayoutParams);
        TextView r0 = new TextView(this.A0U);
        this.A0C = r0;
        AbstractC3447Lo.A0K(r0);
        this.A0C.setGravity(17);
        this.A0C.setTextColor(getColors().A05(true));
        this.A0C.setEllipsize(TextUtils.TruncateAt.END);
        this.A0C.setMaxLines(2);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(12);
        int r2 = A0n;
        r4.setMargins(r2, r2 / 2, r2, A0s);
        View mMediaView = this.A0C;
        addView(mMediaView, r4);
        View mMediaView2 = this.A0C;
        AbstractC3447Lo.A0K(mMediaView2);
        C3525Oo r1 = new C3525Oo(this.A0U, this.A05, this.A07, this.A09, this.A0B, this.A08, getColors(), new T3(this));
        this.A0H = r1;
        AbstractC3447Lo.A0G(1001, r1);
        View mMediaView3 = this.A0H;
        addView(mMediaView3);
        A0X();
        A0N();
        if (C3369Ih.A0y(this.A0U) == false) goto L11;
        PT r5 = new PT(this);
        this.A0B.setOnClickListener(r5);
        View mMediaView4 = this.A0W;
        if (mMediaView4 == null) goto L12;
        PU r6 = new PU(this);
        this.A0W.setCTAClickListener(r6);
        return;
    L12:
        return;
    }

    private void A0V() {
        this.A0Z.A0c(this.A0i);
        this.A0Z.A0c(this.A0h);
        if (TextUtils.isEmpty(this.A05.A0x().A0D().A07()) == true) goto L5;
        C7R r1 = new C7R(this.A0U);
        this.A0Z.A0c(r1);
        r1.setImage(this.A05.A0x().A0D().A07());
    L5:
        this.A0Z.A0c(new C7H(this.A0U));
    }

    private void A0W() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, this.A05);
        if (this.A0K == false) goto L9;
        int r5 = this.A05;
        String[] r2 = A0l;
        String r1 = r2[6];
        String r4 = r2[4];
        if (r1.charAt(10) == r4.charAt(10)) goto L11;
        A0l[5] = "KzfN";
        r3.setMargins(0, r5 / 5, 0, 0);
        r3.addRule(12);
        this.A0A.setLayoutParams(r3);
    L7:
        this.A0A.setTranslationY(0.0f);
        this.A0A.setLayoutParams(r3);
        return;
    L11:
        throw new RuntimeException();
    L9:
        r3.setMargins(0, this.A05 + 1, 0, 0);
        goto L7
    }

    private void A0X() {
        if (this.A0J == false) goto L7;
        int r1 = this.A04 / 4;
    L5:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, r1);
        r2.addRule(14);
        r2.addRule(2, this.A0C.getId());
        r2.setMargins(0, 0, 0, 0);
        this.A0H.setLayoutParams(r2);
        return;
    L7:
        int r3 = this.A04;
        String[] r4 = A0l;
        String r5 = r4[7];
        String r6 = r4[0];
        if (r5.charAt(25) != r6.charAt(25)) goto L10;
        A0l[5] = "tQDw";
        r1 = r3 / 5;
        goto L5
    L10:
        throw new RuntimeException();
    }

    private void A0Z(C1G r7) {
        double r2 = OI.A00(r7);
        String r1 = r7.A0E().A05();
        if (r1 != null) goto L5;
    L6:
        AbstractC3447Lo.A0N(this.A0B, 8);
        if (C3369Ih.A0y(this.A0U) == false) goto L10;
        this.A0B.setClickable(false);
    L10:
        if (r2 <= 0.0d) goto L13;
        this.A03 = (int) (((double) this.A06) / r2);
    L13:
        if (this.A0J == false) goto L17;
        int r0 = this.A04;
    L15:
        this.A03 = r0;
        return;
    L17:
        r0 = this.A03;
        goto L15
    L5:
        if (r1.trim().length() == 0) goto L6;
        this.A0C.setText(r1);
        if (C3369Ih.A0y(this.A0U) == false) goto L10;
        this.A0B.setClickable(true);
        goto L10
    }

    public static /* synthetic */ void A0a(C3638Sx r0) {
        r0.A0Q();
    }

    public static /* synthetic */ void A0b(C3638Sx r0) {
        r0.A0W();
    }

    public static /* synthetic */ void A0c(C3638Sx r0, AnonymousClass93 r1) {
        r0.A0g(r1);
    }

    public static /* synthetic */ void A0d(C3638Sx r0, String r1) {
        r0.A0h(r1);
    }

    public static /* synthetic */ void A0e(C3638Sx r0, String r1) {
        r0.A0j(r1);
    }

    public static /* synthetic */ void A0f(C3638Sx r0, boolean r1) {
        r0.A0k(r1);
    }

    private void A0g(AnonymousClass93 r4) {
        if (this.A0Z.getState() == RB.A02) goto L6;
        return;
    L6:
        if (C3369Ih.A1D(this.A0U) == false) goto L9;
        postDelayed(new C3640Sz(this, r4), 5000);
        return;
    }

    private void A0h(String r5) {
        AbstractC3447Lo.A0J(this.A0G);
        T2 r3 = new T2(this);
        if (this.A0U.A0D() != null) goto L6;
        this.A0U.A0E().A8e();
    L6:
        if (AbstractC3370Ii.A02(this.A0U) == false) goto L8;
    L9:
        U1 r2 = new U1(this.A0U, r3);
    L10:
        this.A0G = r2;
        r2.setOnTouchListener(new PV(this));
        setUpBrowserControls(this.A0G);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -1);
        r4.weight = 0.9f;
        this.A0A.addView(this.A0G, r4);
        this.A0G.loadUrl(r5);
        return;
    L8:
        if (this.A0U.A0D() == null) goto L9;
        C3780Yn r1 = this.A0U;
        r2 = new U1(r1, r1.A0D(), r3);
        goto L10
    }

    private void A0i(String r5) {
        Map<String, String> r3 = new C3493Ni().A03(null).A02(null).A05();
        r3.put(A0M(0, 12, 81), r5);
        this.A0V.A04(J9.A0J, r3);
        this.A09.A43(this.A05.A0L());
        this.A07.A9j(this.A05.A12(), r3);
        if (C3369Ih.A20(this.A0U) == false) goto L6;
        HashMap r2 = new HashMap();
        r2.put(AbstractC3913bZ.A03, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A04, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A05, Boolean.TRUE.toString());
        this.A07.A9s(this.A05.A12(), r2);
        return;
    }

    private void A0j(String r2) {
        if (this.A05.A0u() <= 0) goto L11;
        if (this.A05.A19() == true) goto L7;
    L9:
        this.A0M = true;
        A0i(r2);
        return;
    L7:
        if (this.A0M == false) goto L9;
        return;
    L11:
        if (this.A05.A0k() == false) goto L15;
        A0Q();
        return;
    }

    private void A0k(boolean r12) {
        this.A0K = r12;
        ObjectAnimator r8 = null;
        if (r12 == false) goto L19;
        this.A02 = 0;
        this.A07 = 0;
        this.A0N = false;
        this.A0O = false;
        this.A0P = false;
        this.A0M = false;
    L5:
        String r5 = A0M(60, 1, 101);
        if (r12 == false) goto L8;
        C3525Oo r2 = this.A0H;
        r8 = ObjectAnimator.ofFloat(r2, r5, new float[]{r2.getY(), this.A05 / 5});
    L8:
        LinearLayout r3 = this.A0A;
        float[] r1 = new float[2];
        r1[0] = r3.getY();
        int r0 = this.A05;
        if (r12 == false) goto L11;
        r0 = r0 / 5;
    L11:
        r1[1] = r0;
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r3, r5, r1);
        r6.setDuration(500);
        SA r4 = this.A0Z;
        ObjectAnimator browserTransAnim = ObjectAnimator.ofFloat(r4, r5, new float[]{r4.getY(), 0.0f});
        browserTransAnim.setDuration(500);
        int[] r7 = new int[2];
        r7[0] = this.A0Z.getHeight();
        int r9 = this.A05;
        if (r12 == false) goto L14;
        r9 = r9 / 5;
    L14:
        r7[1] = r9;
        ValueAnimator r10 = ValueAnimator.ofInt(r7).setDuration(500);
        r10.addUpdateListener(new PX(this));
        AnimatorSet r11 = new AnimatorSet();
        r11.setInterpolator(new AccelerateDecelerateInterpolator());
        r11.playTogether(new Animator[]{r6, browserTransAnim, r10});
        if (r8 == null) goto L17;
        r8.setDuration(500);
        r11.playTogether(new Animator[]{r8});
    L17:
        r11.addListener(new PY(this, r12));
        r11.start();
        return;
    L19:
        this.A08.removeCallbacksAndMessages(null);
        goto L5
    }

    private void A0l(boolean r4) {
        setupLayoutConfiguration(r4);
        AbstractC3447Lo.A0J(this.A0Z);
        if (this.A0K == false) goto L7;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, this.A05 / 5);
        r2.addRule(14);
        r2.addRule(10);
    L5:
        this.A0Z.setTranslationY(0.0f);
        addView(this.A0Z, 1, r2);
        A0N();
        A0X();
        return;
    L7:
        r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(13);
        A0T();
        goto L5
    }

    private final boolean A0m() {
        return this.A0K;
    }

    public static /* synthetic */ boolean A0n(C3638Sx r0) {
        return r0.A0K;
    }

    public static /* synthetic */ boolean A0o(C3638Sx r0) {
        return r0.A0Q;
    }

    public static /* synthetic */ boolean A0p(C3638Sx r0) {
        return r0.A0P;
    }

    public static /* synthetic */ boolean A0q(C3638Sx r0) {
        return r0.A0S;
    }

    public static /* synthetic */ boolean A0r(C3638Sx r0) {
        return r0.A0O;
    }

    public static /* synthetic */ boolean A0s(C3638Sx r0) {
        return r0.A0N;
    }

    public static /* synthetic */ boolean A0t(C3638Sx r0, boolean r1) {
        r0.A0Q = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0u(C3638Sx r0, boolean r1) {
        r0.A0P = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0v(C3638Sx r0, boolean r1) {
        r0.A0S = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0w(C3638Sx r0, boolean r1) {
        r0.A0O = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0x(C3638Sx r0, boolean r1) {
        r0.A0N = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0y(C3638Sx r0, boolean r1) {
        r0.A0L = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A0z() {
        A0R();
        if (C3369Ih.A1W(this.A0U) == false) goto L5;
        this.A0U.A0A().AGk(this.A0Z);
    L5:
        SF r0 = this.A0Y;
        if (r0 == null) goto L8;
        r0.A0C();
    L8:
        SA r1 = this.A0Z;
        if (r1 == null) goto L13;
        C31418r<AbstractC31428s, C31408q> r5 = r1.getEventBus();
        AbstractC31428s[] r4 = new AbstractC31428s[6];
        r4[0] = this.A0f;
        r4[1] = this.A0e;
        r4[2] = this.A0d;
        NQ r6 = this.A0g;
        String[] r2 = A0l;
        if (r2[6].charAt(10) == r2[4].charAt(10)) goto L16;
        A0l[5] = "F6CS";
        r4[3] = r6;
        r4[4] = this.A0b;
        r4[5] = this.A0c;
        r5.A04(r4);
        AbstractC3447Lo.A0H(this.A0Z);
        this.A0Z.A0V();
        goto L13
    L16:
        throw new RuntimeException();
    L13:
        this.A0a.A0i();
        AbstractC3447Lo.A0a(new View[]{this.A0Z, this.A0i, this.A0h});
        this.A0B.A0V();
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A10() {
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A11() {
        SA r1 = this.A0Z;
        if (this.A05.A0x().A0D().A09() == false) goto L7;
        float r0 = 0.0f;
    L5:
        r1.setVolume(r0);
        this.A0Z.A0b(QM.A02, 20);
        return;
    L7:
        r0 = 1.0f;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A12(boolean r4) {
        if (this.A0Z.A0i() == false) goto L5;
        return;
    L5:
        this.A0I = this.A0Z.getVideoStartReason();
        this.A0R = r4;
        this.A0Z.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final void A13(boolean r4) {
        if (this.A0Z.getState() == RB.A06) goto L11;
        QM r2 = this.A0I;
        if (r2 != null) goto L7;
        return;
    L7:
        if (this.A0R == false) goto L9;
        if (r4 == true) goto L9;
        return;
    L9:
        this.A0Z.A0b(r2, 19);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A14() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.PQ
    public final boolean A15() {
        return false;
    }

    public C1P getColors() {
        return this.A0D;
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
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        A0l(A0m());
        setupLayoutConfiguration(A0m());
        A0W();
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

    private void setUpBrowserControls(U1 r6) {
        AbstractC3447Lo.A0J(this.A0E);
        NJ r0 = new NJ(this.A0U, r6);
        this.A0E = r0;
        r6.setBrowserNavigationListener(r0.getBrowserNavigationListener());
        AbstractC3447Lo.A0K(this.A0E);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        r2.weight = 0.1f;
        this.A0E.setListener(new T1(this));
        this.A0E.setOnTouchListener(new PW(this));
        this.A0A.addView(this.A0E, r2);
        AbstractC3447Lo.A0J(this.A0F);
        this.A0F = new NK(this.A0U, null, R.attr.progressBarStyleHorizontal);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, A0m);
        this.A0A.addView(this.A0F, r3);
    }

    private void setupLayoutConfiguration(boolean r8) {
        int r6 = 0;
        if (getResources().getConfiguration().orientation != 2) goto L23;
        boolean r0 = true;
    L5:
        this.A0J = r0;
        this.A0K = r8;
        this.A04 = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
        Point r5 = new Point();
        WindowManager r2 = (WindowManager) this.A0U.getSystemService(A0M(54, 6, 90));
        if (r2 == null) goto L11;
        if (Build.VERSION.SDK_INT < 30) goto L16;
        WindowMetrics windowMetrics = r2.getCurrentWindowMetrics();
        r5.y = windowMetrics.getBounds().bottom - windowMetrics.getBounds().top;
        goto L11
    L16:
        Display r4 = r2.getDefaultDisplay();
        if (Build.VERSION.SDK_INT < 17) goto L25;
        r4.getRealSize(r5);
        goto L11
    L25:
        Integer r1 = (Integer) Display.class.getMethod(A0M(12, 12, 40), new Class[0]).invoke(r4, new Object[0]);     // Catch: Exception -> L24
        if (r1 == null) goto L22;
        r6 = r1.intValue();     // Catch: Exception -> L24
    L22:
        r5.y = r6;     // Catch: Exception -> L24
    L11:
        if (r5.y <= 0) goto L15;
        int r3 = r5.y;
    L13:
        this.A05 = r3;
        this.A03 = this.A04;
        return;
    L15:
        r3 = this.A04;
        goto L13
    L23:
        r0 = false;
        goto L5
    }
}
