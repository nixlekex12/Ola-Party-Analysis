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
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TT extends OL {
    public static byte[] A0k;
    public static String[] A0l;
    public static final int A0m = 0;
    public static final int A0n = 0;
    public static final int A0o = 0;
    public static final int A0p = 0;
    public static final int A0q = 0;
    public static final int A0r = 0;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Handler A09;
    public View A0A;
    public InputMethodManager A0B;
    public LinearLayout A0C;
    public LinearLayout A0D;
    public RelativeLayout A0E;
    public TextView A0F;
    public AbstractC3883b5 A0G;
    public NJ A0H;
    public NK A0I;
    public U1 A0J;
    public ViewOnClickListenerC3652Tl A0K;
    public OP A0L;
    public C3525Oo A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public final Handler A0a;
    public final View A0b;
    public final AbstractC29370h A0c;
    public final JA A0d;
    public final O0 A0e;
    public final O1 A0f;
    public final KP A0g;
    public final Runnable A0h;
    public final Runnable A0i;
    public final Set<String> A0j;

    public static String A0J(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0k, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 122);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0X() {
        A0k = new byte[]{125, 10, 5, 0, 10, 2, 54, 26, 6, 28, 27, 10, 12, 11, 9, 24, 62, 13, 27, 36, 9, 5, 11, 4, 24, 108, 107, 117, 112, 113, 90, 104, 96, 113, 109, 106, 97, 13, 11, 29, 10, 27, 20, 17, 27, 19, 39, 30, 17, 20, 12, 29, 10, 29, 28, 102, 120, 127, 117, 126, 102, 2, 27, 28, 42, 22, 1, 20, 42, 23, 0, 1, 1, 26, 27, 127, 102, 97, 87, 127, 109, 106, 87, 97, 102, 123, 124, 105, 100, 100, 87, 106, 125, 124, 124, 103, 102, 10};
    }

    static {
        A0l = new String[]{"E7d9V", "HfiTPdnQE6JsOHdYoOA4lRNnbQ3", "7AVXCU5oRbsgBqmorHmAVCwb6r5tuTQ8", "hoWzaZbN7yXesQFa", "a3ZYa3", "EXUfJIeYYGyfdCGOPOS2l0on83CPH94Z", "MYJwByDzw5bCUSkxw6qgTJ7WJbI", "X3l5ZIwYV4"};
        A0X();
        A0p = (int) (LD.A02 * 26.0f);
        A0m = (int) (LD.A02 * 4.0f);
        A0r = (int) (LD.A02 * 8.0f);
        A0n = (int) (LD.A02 * 24.0f);
        A0o = AbstractC29962p.A01(-1, 77);
        A0q = (int) (LD.A02 * 12.0f);
    }

    public TT(OP r22) {
        super(r22, true);
        this.A0X = false;
        this.A02 = -1;
        this.A0Y = false;
        this.A03 = 0;
        this.A0N = false;
        this.A0U = false;
        this.A0W = false;
        this.A0V = false;
        this.A0Z = false;
        this.A0R = false;
        this.A0T = false;
        this.A0S = false;
        this.A0Q = false;
        this.A08 = 0;
        this.A01 = 0;
        this.A0i = new RunnableC3517Og(this);
        this.A0P = false;
        this.A0j = new HashSet();
        this.A0a = new Handler(Looper.getMainLooper());
        this.A0h = new RunnableC3512Ob(this);
        this.A09 = new Handler(Looper.getMainLooper());
        this.A0B = (InputMethodManager) r22.A05().getSystemService(A0J(25, 12, 127));
        this.A0L = r22;
        this.A0G = r22.A04();
        this.A0d = new JA(r22.A04().A12(), r22.A06());
        KP r2 = this.A0L.A0A();
        this.A0g = r2;
        if (r2 == null) goto L5;
        AbstractC3447Lo.A0K(r2);
    L5:
        View r5 = this.A0L.A03();
        this.A0b = r5;
        this.A0c = C29380i.A01(r22.A05(), r22.A06(), r22.A04().A12(), AbstractC3431Ky.A00(r22.A04().A0x().A0F().A05()), new HashMap(), false, true, this.A0G.A0y());
        OA.A00(r22.A05(), this, r22.A04().A0x().A0D().A07());
        setupLayoutConfiguration(false);
        A0T();
        A0P();
        postDelayed(new TW(this), 1000);
        A0W();
        TV r9 = new TV(this);
        this.A0e = r9;
        SA r7 = null;
        if ((this.A0L.A02() instanceof SA) == false) goto L8;
        r7 = (SA) this.A0L.A02();
    L8:
        this.A0f = new O1(r22, this.A0G, r7, this.A0L.A09(), r9, new View[]{this.A0F, this.A0M, r2, r5});
        if (r7 != null) goto L11;
    L15:
        if (r7 == null) goto L17;
    L13:
        this.A0E = null;
        this.A0K = null;
        return;
    L17:
        if (this.A0A == null) goto L13;
        if (C3369Ih.A16(getAdContextWrapper()) == false) goto L13;
        AbstractC3496Nl.A00(this.A0A, C3369Ih.A17(getAdContextWrapper()), new ViewOnClickListenerC3519Oi(this));
        goto L13
    L11:
        if (C3369Ih.A18(getAdContextWrapper()) == false) goto L15;
        AbstractC3496Nl.A00(r7.getVideoImplView(), C3369Ih.A19(getAdContextWrapper()), new ViewOnClickListenerC3518Oh(this));
        goto L13
    }

    public TT(OP r7, boolean r8) {
        this(r7);
        this.A0X = r8;
        AbstractC3883b5 r5 = r7.A04();
        int r4 = 0;
        if (this.A0X == true) goto L5;
    L21:
        boolean r0 = false;
    L7:
        this.A0Y = r0;
        if (this.A0X == false) goto L22;
        int r1 = r5.A0E();
        this.A02 = r1;
        if (r1 != 0) goto L17;
        A0L();
    L12:
        String r3 = r5.A0U();
        if (TextUtils.isEmpty(r3) == true) goto L24;
        String[] r6 = r3.split(A0J(0, 1, 39));
        int r2 = r6.length;
    L15:
        if (r4 >= r2) goto L25;
        String stringToCheck = r6[r4];
        this.A0j.add(stringToCheck);
        r4 = r4 + 1;
        goto L15
    L25:
        return;
    L24:
        return;
    L17:
        if (r1 <= 0) goto L12;
        if (r1 > 10000) goto L12;
        this.A0a.postDelayed(this.A0h, r1);
        goto L12
    L22:
        return;
    L5:
        if (r5.A0o() == false) goto L21;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ float A00(TT r0) {
        return r0.A00;
    }

    public static /* synthetic */ float A01(TT r0, float r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ int A02(TT r0) {
        return r0.A01;
    }

    public static /* synthetic */ int A03(TT r2) {
        int r1 = r2.A01;
        r2.A01 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ int A04(TT r0) {
        return r0.A08;
    }

    public static /* synthetic */ int A05(TT r2) {
        int r1 = r2.A08;
        r2.A08 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ Handler A06(TT r0) {
        return r0.A09;
    }

    public static /* synthetic */ View A07(TT r0) {
        return r0.A0A;
    }

    public static /* synthetic */ InputMethodManager A08(TT r0) {
        return r0.A0B;
    }

    public static /* synthetic */ AbstractC29370h A09(TT r0) {
        return r0.A0c;
    }

    public static /* synthetic */ AbstractC3883b5 A0A(TT r0) {
        return r0.A0G;
    }

    public static /* synthetic */ JA A0B(TT r0) {
        return r0.A0d;
    }

    public static /* synthetic */ NJ A0C(TT r0) {
        return r0.A0H;
    }

    public static /* synthetic */ NK A0D(TT r0) {
        return r0.A0I;
    }

    public static /* synthetic */ U1 A0E(TT r0) {
        return r0.A0J;
    }

    public static /* synthetic */ OP A0F(TT r0) {
        return r0.A0L;
    }

    public static /* synthetic */ C3525Oo A0G(TT r0) {
        return r0.A0M;
    }

    public static /* synthetic */ KP A0H(TT r0) {
        return r0.A0g;
    }

    public static /* synthetic */ Runnable A0I(TT r0) {
        return r0.A0i;
    }

    private void A0K() {
        AbstractC3447Lo.A0J(this.A0D);
        LinearLayout r1 = new LinearLayout(this.A0L.A05());
        this.A0D = r1;
        AbstractC3447Lo.A0R(r1, getAdContextWrapper());
        if (this.A0N == false) goto L7;
        int r2 = this.A04 / 4;
    L5:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, r2);
        r3.addRule(12);
        this.A0D.setLayoutParams(r3);
        addView(this.A0D, 2);
        return;
    L7:
        r2 = this.A04 / 5;
        goto L5
    }

    private void A0L() {
        A0d(((C3293Ff) this.A0c).A0G().toString());
        A0g(true);
    }

    private void A0M() {
        ExecutorC3441Li.A00(new RunnableC3511Oa(this));
    }

    private void A0N() {
        if (this.A0G.A0l() == true) goto L5;
        return;
    L5:
        if (this.A0P == false) goto L9;
        this.A0P = false;
        A0e(A0J(37, 18, 2));
        return;
    }

    private void A0O() {
        if (this.A0G.A0l() == true) goto L5;
        return;
    L5:
        if (this.A0P == false) goto L9;
        this.A0P = false;
        Map<String, String> r4 = new C3493Ni().A03(null).A02(null).A05();
        r4.put(A0J(1, 12, 19), A0J(37, 18, 2));
        getAdEventManager().A9W(this.A0G.A12(), r4);
        return;
    }

    private void A0P() {
        AbstractC3447Lo.A0J(this.A0C);
        LinearLayout r1 = new LinearLayout(this.A0L.A05());
        this.A0C = r1;
        r1.setOrientation(1);
        AbstractC3447Lo.A0K(this.A0C);
        A0U();
        this.A0C.setBackgroundColor(-1);
        addView(this.A0C);
    }

    private void A0Q() {
        View r0 = this.A0b;
        if (r0 == null) goto L6;
        AbstractC3447Lo.A0J(r0);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(OL.A08, OL.A08);
        r4.addRule(10);
        r4.addRule(11);
        r4.setMargins(OL.A07, this.A07, OL.A07, OL.A07);
        addView(this.A0b, r4);
        return;
    }

    private void A0R() {
        KP r0 = this.A0g;
        if (r0 == null) goto L6;
        AbstractC3447Lo.A0J(r0);
        KP r1 = this.A0g;
        int r2 = A0q;
        r1.setPadding(r2, r2, r2, r2);
        this.A0g.A06(-1, A0o);
        this.A0g.setTranslationY(0.0f);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, A0p);
        r3.addRule(12);
        addView(this.A0g, r3);
        return;
    }

    private void A0S() {
        MB r1 = this.A0L.A08();
        if (r1 != null) goto L6;
        return;
    L6:
        if (this.A0O == false) goto L8;
    L12:
        boolean r0 = false;
    L10:
        r1.setPageDetailsVisible(r0);
        return;
    L8:
        if (r1.A07() == true) goto L12;
        r0 = true;
        goto L10
    }

    private void A0T() {
        this.A0A = this.A0L.A02();
        if (this.A0G.A0l() == false) goto L5;
        this.A0A.setOnClickListener(new ViewOnClickListenerC3520Oj(this));
    L5:
        AbstractC3447Lo.A0J(this.A0A);
        AbstractC3447Lo.A0K(this.A0A);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(15);
        addView(this.A0A, 1, r1);
        TextView r0 = new TextView(this.A0L.A05());
        this.A0F = r0;
        AbstractC3447Lo.A0K(r0);
        this.A0F.setGravity(17);
        this.A0F.setTextColor(getColors().A05(true));
        this.A0F.setEllipsize(TextUtils.TruncateAt.END);
        this.A0F.setMaxLines(2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(12);
        int r2 = A0r;
        int r4 = r2 / 2;
        if (this.A0g != null) goto L14;
        int r5 = r2;
    L8:
        r3.setMargins(r2, r4, r2, r5);
        addView(this.A0F, r3);
        AbstractC3447Lo.A0K(this.A0F);
        C3525Oo r6 = new C3525Oo(this.A0L.A05(), this.A0L.A04(), this.A0L.A06(), this.A0L.A09(), this.A0L.A0B(), this.A0L.A07(), getColors(), new TU(this));
        this.A0M = r6;
        r6.setAutoClickTime(this.A0L.A04(), this.A0L.A08());
        AbstractC3447Lo.A0G(1001, this.A0M);
        addView(this.A0M);
        A0V();
        A0K();
        if (C3369Ih.A0y(this.A0L.A05()) == false) goto L15;
        ViewOnClickListenerC3521Ok r7 = new ViewOnClickListenerC3521Ok(this);
        this.A0D.setOnClickListener(r7);
        if (this.A0L.A08() == null) goto L16;
        ViewOnClickListenerC3522Ol r8 = new ViewOnClickListenerC3522Ol(this);
        this.A0L.A08().setCTAClickListener(r8);
        return;
    L16:
        return;
    L15:
        return;
    L14:
        r5 = A0p;
        goto L8
    }

    private void A0U() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, this.A05);
        if (A19() == false) goto L9;
        r3.setMargins(0, this.A05 / 5, 0, 0);
        r3.addRule(12);
        String[] r2 = A0l;
        String r1 = r2[7];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L11;
        String[] r4 = A0l;
        r4[7] = "mOqhFUC5R4";
        r4[4] = "x2rQdK";
        this.A0C.setLayoutParams(r3);
    L7:
        this.A0C.setTranslationY(0.0f);
        this.A0C.setLayoutParams(r3);
        return;
    L11:
        throw new RuntimeException();
    L9:
        r3.setMargins(0, this.A05 + 1, 0, 0);
        goto L7
    }

    private void A0V() {
        if (this.A0N == false) goto L24;
        int r0 = this.A04 / 4;
    L5:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, r0);
        r2.addRule(14);
        r2.addRule(2, this.A0F.getId());
        r2.setMargins(0, 0, 0, 0);
        this.A0M.setLayoutParams(r2);
        if (this.A0Y == true) goto L8;
        return;
    L8:
        if (this.A0K == null) goto L28;
        boolean r4 = this.A0N;
        if (A0l[5].charAt(10) == 'N') goto L26;
        A0l[2] = "dOHlU7mObztTib9yLp7cTgFqT8sjFKca";
        if (r4 == false) goto L23;
        int r1 = -2;
    L14:
        RelativeLayout.LayoutParams installButtonLayoutParams = new RelativeLayout.LayoutParams(r1, -2);
        installButtonLayoutParams.addRule(12);
        installButtonLayoutParams.addRule(14);
        int r5 = A0n;
        installButtonLayoutParams.setMargins(r5, 0, r5, r5);
        if (getContext().getResources().getConfiguration().orientation != 1) goto L22;
        C1P r3 = this.A0L.A04().A0w().A01();
    L17:
        this.A0K.setUpButtonColors(r3);
        if (this.A0N == false) goto L20;
        this.A0K.setPadding(r5, 0, r5, 0);
    L20:
        this.A0K.setLayoutParams(installButtonLayoutParams);
        return;
    L22:
        r3 = this.A0L.A04().A0w().A00();
        goto L17
    L23:
        r1 = -1;
        goto L14
    L26:
        throw new RuntimeException();
    L28:
        return;
    L24:
        r0 = this.A04 / 5;
        goto L5
    }

    private void A0W() {
        A0R();
        A0Q();
        A0S();
    }

    public static /* synthetic */ void A0Y(TT r0) {
        r0.A0N();
    }

    public static /* synthetic */ void A0Z(TT r0) {
        r0.A0U();
    }

    public static /* synthetic */ void A0a(TT r0, String r1) {
        r0.A0f(r1);
    }

    public static /* synthetic */ void A0b(TT r0, String r1) {
        r0.A0d(r1);
    }

    public static /* synthetic */ void A0c(TT r0, boolean r1) {
        r0.A0g(r1);
    }

    private void A0d(String r18) {
        if (this.A0Y == false) goto L5;
        AbstractC3447Lo.A0J(this.A0E);
        AbstractC3447Lo.A0J(this.A0K);
    L5:
        AbstractC3447Lo.A0J(this.A0J);
        TY r4 = new TY(this);
        if (this.A0L.A05().A0D() != null) goto L9;
        this.A0L.A05().A0E().A8e();
    L9:
        if (AbstractC3370Ii.A02(this.A0L.A05()) == false) goto L11;
    L12:
        U1 r3 = new U1(this.A0L.A05(), r4);
    L13:
        this.A0J = r3;
        if (this.A0X == false) goto L17;
        r3.setInterceptRedirectRequest(new C3642Tb(this));
    L17:
        if (this.A0G.A0n() == true) goto L19;
    L21:
        this.A0J.setOnTouchListener(new ViewOnTouchListenerC3514Od(this));
        setUpBrowserControls(this.A0J);
        int r5 = -1;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -1);
        r6.weight = 0.9f;
        if (this.A0Y == false) goto L24;
    L25:
        C3780Yn r8 = this.A0L.A05();
        String r9 = this.A0L.A04().A0L();
        if (this.A0L.A00() != 1) goto L47;
        C1P r10 = this.A0L.A04().A0w().A01();
    L28:
        ViewOnClickListenerC3652Tl r7 = new ViewOnClickListenerC3652Tl(r8, r9, r10, this.A0L.A04().A0x().A0F().A06(), this.A0L.A06(), this.A0L.A09(), this.A0L.A0B(), this.A0L.A07(), this.A0L.A04().A0y());
        this.A0K = r7;
        r7.setCta(this.A0L.A04().A0x().A0F(), this.A0L.A04().A12(), new HashMap());
    L30:
        if (this.A0Y == true) goto L32;
    L46:
        this.A0C.addView(this.A0J, r6);
    L43:
        this.A0J.loadUrl(r18);
        return;
    L32:
        if (this.A0K == null) goto L46;
        this.A0E = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -1);
        this.A0E.addView(this.A0J, r11);
        AbstractC3447Lo.A0K(this.A0K);
        this.A0K.setRoundedCornersEnabled(A00());
        this.A0K.setViewShowsOverMedia(A0D());
        if (getContext().getResources().getConfiguration().orientation != 1) goto L45;
        C1P r1 = this.A0L.A04().A0w().A01();
    L36:
        this.A0K.setUpButtonColors(r1);
        if (this.A0N == false) goto L39;
        ViewOnClickListenerC3652Tl r2 = this.A0K;
        int r0 = A0n;
        r2.setPadding(r0, 0, r0, 0);
    L39:
        this.A0K.setOnClickListener(new OZ(this));
        if (this.A0N == false) goto L42;
        r5 = -2;
    L42:
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(r5, -2);
        r12.addRule(12);
        r12.addRule(14);
        int r13 = A0n;
        r12.setMargins(r13, 0, r13, r13);
        this.A0E.addView(this.A0K, r12);
        this.A0C.addView(this.A0E, r6);
        goto L43
    L45:
        r1 = this.A0L.A04().A0w().A00();
        goto L36
    L47:
        r10 = this.A0L.A04().A0w().A00();
        goto L28
    L24:
        if (this.A0G.A0n() == false) goto L30;
    L19:
        if (Build.VERSION.SDK_INT <= 16) goto L21;
        this.A0J.addJavascriptInterface(new OC(new OY(this), this.A0J, new C3641Ta(this)), OC.A01());
        goto L21
    L11:
        if (this.A0L.A05().A0D() == null) goto L12;
        r3 = new U1(this.A0L.A05(), this.A0L.A05().A0D(), r4);
        goto L13
    }

    private void A0e(String r5) {
        Map<String, String> r3 = new C3493Ni().A03(null).A02(null).A05();
        r3.put(A0J(1, 12, 19), r5);
        this.A0d.A04(J9.A0J, r3);
        this.A0L.A09().A43(this.A0G.A0L());
        getAdEventManager().A9j(this.A0G.A12(), r3);
        if (C3369Ih.A20(this.A0L.A05()) == false) goto L6;
        HashMap r2 = new HashMap();
        r2.put(AbstractC3913bZ.A03, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A04, Boolean.TRUE.toString());
        r2.put(AbstractC3913bZ.A05, Boolean.TRUE.toString());
        getAdEventManager().A9s(this.A0G.A12(), r2);
        return;
    }

    private void A0f(String r2) {
        if (this.A0G.A0u() <= 0) goto L11;
        if (this.A0G.A19() == true) goto L7;
    L9:
        this.A0Q = true;
        A0e(r2);
        return;
    L7:
        if (this.A0Q == false) goto L9;
        return;
    L11:
        if (this.A0G.A0k() == false) goto L15;
        A0N();
        return;
    }

    private void A0g(boolean r12) {
        this.A0O = r12;
        if (this.A0X == false) goto L6;
        if (r12 == false) goto L6;
        this.A0a.removeCallbacks(this.A0h);
    L6:
        ObjectAnimator r8 = null;
        if (r12 == false) goto L25;
        this.A01 = 0;
        this.A08 = 0;
        this.A0R = false;
        this.A0S = false;
        this.A0T = false;
        this.A0Q = false;
    L9:
        postDelayed(new TX(this, r12), 250);
        String r5 = A0J(97, 1, 9);
        if (r12 == false) goto L12;
        C3525Oo r2 = this.A0M;
        r8 = ObjectAnimator.ofFloat(r2, r5, new float[]{r2.getY(), this.A05 / 5});
    L12:
        LinearLayout r3 = this.A0C;
        float[] r1 = new float[2];
        r1[0] = r3.getY();
        int r0 = this.A05;
        if (r12 == false) goto L15;
        r0 = r0 / 5;
    L15:
        r1[1] = r0;
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r3, r5, r1);
        r6.setDuration(500);
        View r4 = this.A0A;
        ObjectAnimator browserTransAnim = ObjectAnimator.ofFloat(r4, r5, new float[]{r4.getY(), 0.0f});
        browserTransAnim.setDuration(500);
        int[] r7 = new int[2];
        r7[0] = this.A0A.getHeight();
        int r9 = this.A05;
        if (r12 == false) goto L18;
        r9 = r9 / 5;
    L18:
        r7[1] = r9;
        ValueAnimator r10 = ValueAnimator.ofInt(r7).setDuration(500);
        r10.addUpdateListener(new C3515Oe(this));
        AnimatorSet r11 = new AnimatorSet();
        r11.setInterpolator(new AccelerateDecelerateInterpolator());
        r11.playTogether(new Animator[]{r6, browserTransAnim, r10});
        if (r8 == null) goto L23;
        r8.setDuration(500);
        Animator[] r13 = {r8};
        String[] r14 = A0l;
        if (r14[3].length() == r14[0].length()) goto L27;
        String[] r15 = A0l;
        r15[6] = "3HcTndNMKO02itZ1YB9OuMlfPHE";
        r15[1] = "rUq8gYLqYGWwvrPw2H7I5hxcdAd";
        r11.playTogether(r13);
        goto L23
    L27:
        throw new RuntimeException();
    L23:
        r11.addListener(new C3516Of(this, r12));
        r11.start();
        return;
    L25:
        this.A09.removeCallbacksAndMessages(null);
        goto L9
    }

    private void A0h(boolean r8) {
        setupLayoutConfiguration(r8);
        AbstractC3447Lo.A0J(this.A0A);
        if (this.A0A != null) goto L5;
        View r0 = this.A0L.A02();
        this.A0A = r0;
        AbstractC3447Lo.A0K(r0);
    L5:
        boolean r4 = this.A0O;
        String[] r2 = A0l;
        String r1 = r2[3];
        String r3 = r2[0];
        if (r1.length() == r3.length()) goto L26;
        String[] r5 = A0l;
        r5[7] = "FZuJEB1DgE";
        r5[4] = "ioAK5D";
        if (r4 == false) goto L12;
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, this.A05 / 5);
        r6.addRule(14);
        r6.addRule(10);
    L10:
        this.A0A.setTranslationY(0.0f);
        addView(this.A0A, 1, r6);
        A0K();
        A0V();
        return;
    L12:
        r6 = new RelativeLayout.LayoutParams(-1, -2);
        if (C3369Ih.A16(getAdContextWrapper()) == false) goto L21;
        Resources r7 = getResources();
        if (A0l[2].charAt(2) == 'l') goto L23;
        String[] r9 = A0l;
        r9[6] = "pPe40HbQyCL07tY4s4c8j3Lf22g";
        r9[1] = "FpZU0oL4KOaHbXLVjTxOhAl2PJv";
        if (r7.getConfiguration().orientation != 2) goto L21;
    L19:
        if ((this.A0A instanceof SA) == true) goto L21;
        r6 = new RelativeLayout.LayoutParams(-2, -1);
        goto L21
    L23:
        if (r7.getConfiguration().orientation == 2) goto L19;
    L21:
        r6.addRule(13);
        A0P();
        goto L10
    L26:
        throw new RuntimeException();
    }

    private boolean A0i() {
        if (this.A0G.A0x().A0D().A0A() == false) goto L14;
        boolean r3 = this.A0V;
        String[] r2 = A0l;
        String r1 = r2[3];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L16;
        String[] r4 = A0l;
        r4[7] = "WvW0Ef6T7c";
        r4[4] = "9KXIlI";
        if (r3 == false) goto L14;
        if (this.A0Z == true) goto L14;
        if (this.A0W == true) goto L14;
        return true;
    L16:
        throw new RuntimeException();
    L14:
        return false;
    }

    public static /* synthetic */ boolean A0j(TT r0) {
        return r0.A0O;
    }

    public static /* synthetic */ boolean A0k(TT r0) {
        return r0.A0U;
    }

    public static /* synthetic */ boolean A0l(TT r0) {
        return r0.A0T;
    }

    public static /* synthetic */ boolean A0m(TT r0) {
        return r0.A0Z;
    }

    public static /* synthetic */ boolean A0n(TT r0) {
        return r0.A0S;
    }

    public static /* synthetic */ boolean A0o(TT r0) {
        return r0.A0R;
    }

    public static /* synthetic */ boolean A0p(TT r0, boolean r1) {
        r0.A0U = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0q(TT r0, boolean r1) {
        r0.A0T = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0r(TT r0, boolean r1) {
        r0.A0Z = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0s(TT r0, boolean r1) {
        r0.A0S = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0t(TT r0, boolean r1) {
        r0.A0R = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0u(TT r0, boolean r1) {
        r0.A0P = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0v() {
        if (this.A0X == false) goto L5;
        this.A0a.removeCallbacks(this.A0h);
    L5:
        A0O();
        super.A0v();
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0w() {
        MB r2 = this.A0L.A08();
        if (r2 != null) goto L5;
    L10:
        this.A0V = false;
        return;
    L5:
        if (A19() == false) goto L7;
    L12:
        boolean r0 = false;
    L9:
        r2.setPageDetailsVisible(r0);
        goto L10
    L7:
        if (r2.A07() == true) goto L12;
        r0 = true;
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0x() {
        if (this.A0L.A08() == null) goto L9;
        MB r3 = this.A0L.A08();
        String[] r2 = A0l;
        String r1 = r2[6];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L7;
        String[] r4 = A0l;
        r4[3] = "MMiJw7TNUivh7iTB";
        r4[0] = "GEB80";
        r3.setPageDetailsVisible(false);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        this.A0V = true;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0y() {
        this.A0W = false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A0z() {
        if (this.A0G.A0x().A0D().A03() <= 0) goto L7;
        boolean r0 = true;
    L5:
        this.A0W = r0;
        return;
    L7:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void A10(C1G r6, String r7, double r8, Bundle r10) {
        super.A10(r6, r7, r8, r10);
        String r1 = r6.A0E().A05();
        if (r1 == null) goto L6;
        String description = r1.trim();
        if (description.length() == 0) goto L6;
        this.A0F.setText(r1);
        if (C3369Ih.A0y(this.A0L.A05()) == false) goto L10;
        LinearLayout r4 = this.A0D;
        String[] r2 = A0l;
        String r3 = r2[3];
        String description2 = r2[0];
        if (r3.length() == description2.length()) goto L21;
        A0l[2] = "Tti1ERh3982vMPWOgwyCGNbTUdK6PILe";
        r4.setClickable(true);
        goto L10
    L21:
        A0l[2] = "fnWnWSkw0ES4UX172ZpEF9XfJQ6oKenC";
        r4.setClickable(true);
    L10:
        if (r8 <= 0.0d) goto L12;
        this.A03 = (int) (((double) this.A06) / r8);
    L12:
        boolean r5 = this.A0N;
        String[] r9 = A0l;
        String r11 = r9[6];
        String description3 = r9[1];
        if (r11.length() != description3.length()) goto L15;
        A0l[2] = "7Lq3s7aOnX5NGbRVe2GBF9HLZ2EE6fpE";
        if (r5 == false) goto L27;
        int r0 = this.A04;
    L25:
        this.A03 = r0;
        return;
    L27:
        r0 = this.A03;
        goto L25
    L15:
        throw new RuntimeException();
    L6:
        AbstractC3447Lo.A0N(this.A0D, 8);
        if (C3369Ih.A0y(this.A0L.A05()) == false) goto L10;
        this.A0D.setClickable(false);
        goto L10
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A11() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final boolean A12(boolean r4) {
        if (A19() == false) goto L7;
        A0g(false);
        return true;
    L7:
        if (A0i() == false) goto L10;
        this.A0f.A07(this);
        return true;
    L10:
        return false;
    }

    public final /* synthetic */ void A13() {
        this.A0L.A05().A0E().AAD();
    }

    public final /* synthetic */ void A14() {
        if (this.A0K == null) goto L6;
        this.A0L.A05().A0E().AAC();
        this.A0K.A09(A0J(61, 14, 15));
        return;
    }

    public final /* synthetic */ void A15() {
        if (this.A0K == null) goto L10;
        this.A0L.A05().A0E().AAG();
        String[] r2 = A0l;
        String r1 = r2[3];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L9;
        String[] r3 = A0l;
        r3[3] = "tCgjPTcwsN2cZ99v";
        r3[0] = "Ilqrg";
        this.A0K.A09(A0J(75, 22, 114));
        return;
    L9:
        throw new RuntimeException();
    }

    public final /* synthetic */ void A16() {
        A0L();
    }

    public final /* synthetic */ void A17(View r1) {
        A0M();
    }

    public final /* synthetic */ void A18(View r2) {
        ExecutorC3441Li.A00(new OX(this));
    }

    public final boolean A19() {
        return this.A0O;
    }

    public final /* synthetic */ boolean A1A(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return false;
    L6:
        if (this.A0j.isEmpty() == false) goto L8;
        return true;
    L8:
        Iterator<String> r4 = this.A0j.iterator();
    L10:
        if (r4.hasNext() == false) goto L18;
        boolean r3 = r8.contains(r4.next());
        if (A0l[2].charAt(2) == 'l') goto L17;
        A0l[5] = "Sf20Awxc2HRh1lAKHxXJmSVrTf5ojylw";
        if (r3 == true) goto L10;
        return true;
    L17:
        throw new RuntimeException();
    L18:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public int getCloseButtonStyle() {
        if (A19() == false) goto L7;
        return 3;
    L7:
        if (this.A0W == false) goto L11;
        return 2;
    L11:
        if (this.A0G.A0x().A0D().A0A() == false) goto L15;
        return 1;
    L15:
        if (this.A0V == false) goto L23;
        if (A0l[5].charAt(10) == 'N') goto L21;
        String[] r2 = A0l;
        r2[6] = "NhzVRhgvHrOwM64xV2PIAOEbNcq";
        r2[1] = "xEzMNY3CkayGfsMDFyAKLsf22gx";
        return 4;
    L21:
        throw new RuntimeException();
    L23:
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.OL, android.view.View
    public final void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        A0h(A19());
        A0W();
        setupLayoutConfiguration(A19());
        A0U();
    }

    private void setUpBrowserControls(U1 r6) {
        AbstractC3447Lo.A0J(this.A0H);
        NJ r0 = new NJ(this.A0L.A05(), r6, true);
        this.A0H = r0;
        r6.setBrowserNavigationListener(r0.getBrowserNavigationListener());
        AbstractC3447Lo.A0K(this.A0H);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        r2.weight = 0.1f;
        this.A0H.setListener(new TZ(this));
        this.A0H.setOnTouchListener(new ViewOnTouchListenerC3513Oc(this));
        this.A0C.addView(this.A0H, r2);
        AbstractC3447Lo.A0J(this.A0I);
        this.A0I = new NK(this.A0L.A05(), null, R.attr.progressBarStyleHorizontal);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, A0m);
        this.A0C.addView(this.A0I, r3);
    }

    private void setupLayoutConfiguration(boolean r8) {
        int r4 = 0;
        if (getResources().getConfiguration().orientation != 2) goto L27;
        boolean r0 = true;
    L5:
        this.A0N = r0;
        if (this.A0L.A08() != null) goto L26;
        int r1 = 0;
    L8:
        this.A07 = r1;
        this.A0O = r8;
        this.A04 = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
        Point r6 = new Point();
        WindowManager r2 = (WindowManager) getAdContextWrapper().getSystemService(A0J(55, 6, 107));
        if (r2 == null) goto L14;
        if (Build.VERSION.SDK_INT < 30) goto L19;
        WindowMetrics windowMetrics = r2.getCurrentWindowMetrics();
        r6.y = windowMetrics.getBounds().bottom - windowMetrics.getBounds().top;
        goto L14
    L19:
        Display r5 = r2.getDefaultDisplay();
        if (Build.VERSION.SDK_INT < 17) goto L29;
        r5.getRealSize(r6);
        goto L14
    L29:
        Integer r3 = (Integer) Display.class.getMethod(A0J(13, 12, 22), new Class[0]).invoke(r5, new Object[0]);     // Catch: Exception -> L28
        if (r3 == null) goto L25;
        r4 = r3.intValue();     // Catch: Exception -> L28
    L25:
        r6.y = r4;     // Catch: Exception -> L28
    L14:
        if (r6.y <= 0) goto L18;
        int r7 = r6.y;
    L16:
        this.A05 = r7;
        this.A03 = this.A04;
        return;
    L18:
        r7 = this.A04;
        goto L16
    L26:
        r1 = this.A0L.A08().getToolbarHeight();
        goto L8
    L27:
        r0 = false;
        goto L5
    }
}
