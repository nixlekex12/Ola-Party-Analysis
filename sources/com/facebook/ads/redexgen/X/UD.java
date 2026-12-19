package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UD extends RelativeLayout implements MD {
    public static byte[] A0X;
    public static String[] A0Y;
    public static final int A0Z = 0;
    public static final int A0a = 0;
    public static final int A0b = 0;
    public static final int A0c = 0;
    public static final int A0d = 0;
    public static final int A0e = 0;
    public static final int A0f = 0;
    public static final int A0g = 0;
    public static final int A0h = 0;
    public static final RelativeLayout.LayoutParams A0i = null;
    public View A00;
    public RelativeLayout A01;
    public RelativeLayout A02;
    public Toast A03;
    public C5V A04;
    public L9 A05;
    public ViewOnClickListenerC3652Tl A06;
    public Q0 A07;
    public Q7 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final AbstractC3883b5 A0F;
    public final C29571c A0G;
    public final C5T A0H;
    public final C3780Yn A0I;
    public final J2 A0J;
    public final JA A0K;
    public final L9 A0L;
    public final ViewOnSystemUiVisibilityChangeListenerC3434Lb A0M;
    public final MC A0N;
    public final InterfaceC3468Mj A0O;
    public final O0 A0P;
    public final O1 A0Q;
    public final Q5 A0R;
    public final AtomicBoolean A0S;
    public final AtomicBoolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final MB A0W;

    public static String A0D(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0X, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 40);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0N() {
        A0X = new byte[]{-110, -97, -94, -70, -84, -86, -70, -92, 4, 13, 10, 4, 12, 0, 16, 19, 10, 8, 10, 15, -77, -68, -71, -77, -69, -81, -61, -65, -59, -62, -77, -75, -11, -6, 0, -15, -2, -1, 0, -11, 0, -11, -19, -8, -55, -68, -49, -60, -47, -64, -70, -66, -57, -60, -66, -58, -43, -47, -58, -56, -54, -46, -54, -45, -39, -65, -78, -60, -82, -65, -79, -78, -79, -84, -61, -74, -79, -78, -68, -80, -98, -101, -81, -94, -98, -80, -104, -100, -91, -94, -100, -92};
    }

    static {
        A0Y = new String[]{"57rzzR6raHrat8cHk0n2c9utIvWN6OL8", "vZo4DQACnHxpUIABCEPhLIrXR", "3pKkUgRnbq5D8", "3oPHUcYdGBLGT6sjvwgTS6nCZs8dHXKK", "yMOWmEDq6oq3Yf8aoY", "BRjJ0geTmUVj6Aeo1VqVThKYcHpwhF7A", "bCnfD5Zsza6fNT9UI62TNCVdI9Gt63Qd", "0XbQU4AacrxlEwxF12eBigHvJ8"};
        A0N();
        A0g = (int) (LD.A02 * 64.0f);
        A0b = (int) (LD.A02 * 16.0f);
        A0h = (int) (LD.A02 * 12.0f);
        A0Z = (int) (LD.A02 * 10.0f);
        A0i = new RelativeLayout.LayoutParams(-1, -1);
        A0c = (int) (LD.A02 * 48.0f);
        A0d = (int) (LD.A02 * 16.0f);
        A0f = (int) (LD.A02 * 14.0f);
        A0e = AbstractC29962p.A01(-1, 77);
        A0a = (int) (LD.A02 * 8.0f);
    }

    public UD(C3780Yn r23, J2 r24, MC r25, AbstractC3883b5 r26, String r27, InterfaceC3468Mj r28) {
        super(r23);
        this.A0H = new UK(this);
        AtomicBoolean r1 = new AtomicBoolean(false);
        this.A0T = r1;
        this.A0S = new AtomicBoolean(false);
        this.A0C = false;
        this.A0E = true;
        this.A0A = false;
        this.A09 = false;
        this.A0I = r23;
        this.A0N = r25;
        this.A0J = r24;
        this.A0F = r26;
        C29571c r5 = r26.A0x().A0D().A06();
        this.A0G = r5;
        this.A0K = new JA(r26.A12(), r24);
        this.A0O = r28;
        this.A08 = new Q7(r23, r28, r27, r25);
        if (r26.A0x().A0M() == true) goto L5;
    L20:
        boolean r0 = false;
    L7:
        this.A0B = r0;
        boolean r7 = r26.A0x().A0D().A0A();
        this.A0V = r7;
        if (r5 != null) goto L11;
        r25.A43(r28.A6y());
        r25.A43(r28.A6u());
    L11:
        if (this.A0B == false) goto L19;
        if (r7 == false) goto L19;
        int r8 = r26.A0x().A0D().A02();
    L14:
        r1.set(!r5.A0I());
        UK r9 = null;
        this.A0L = new L9(r8, new UF(this, r9));
        this.A0U = C3369Ih.A0j(r23);
        FullScreenAdToolbar r11 = A07();
        this.A0W = r11;
        this.A0R = new Q5(r23, r24, r26);
        OA.A00(r23, this, r26.A0x().A0D().A07());
        ViewOnSystemUiVisibilityChangeListenerC3434Lb r2 = new ViewOnSystemUiVisibilityChangeListenerC3434Lb(this);
        this.A0M = r2;
        r2.A05(EnumC3433La.A03);
        if (C3369Ih.A1q(r23) == false) goto L17;
        r11.setProgressSpinnerInvisible(true);
    L17:
        HashMap r3 = new HashMap();
        r3.put(A0D(56, 9, 61), r28.A7f());
        this.A07 = new Q0(r23, r26, r5, r24, new UE(this, r9), r3);
        A0K();
        r25.A3U(this, new RelativeLayout.LayoutParams(-1, -1));
        A0H();
        UJ r15 = new UJ(this);
        this.A0P = r15;
        this.A0Q = new O1(r23, r11, r26, null, r25, r15, new View[]{this.A06, this.A01, this.A07});
        return;
    L19:
        r8 = r5.A07();
        goto L14
    L5:
        if (r26.A0x().A0D().A02() <= 0) goto L20;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ AbstractC3883b5 A00(UD r0) {
        return r0.A0F;
    }

    public static /* synthetic */ C29571c A01(UD r0) {
        return r0.A0G;
    }

    public static /* synthetic */ C3780Yn A02(UD r0) {
        return r0.A0I;
    }

    public static /* synthetic */ J2 A03(UD r0) {
        return r0.A0J;
    }

    public static /* synthetic */ JA A04(UD r0) {
        return r0.A0K;
    }

    public static /* synthetic */ L9 A05(UD r0) {
        return r0.A0L;
    }

    public static /* synthetic */ MC A06(UD r0) {
        return r0.A0N;
    }

    private FullScreenAdToolbar A07() {
        FullScreenAdToolbar r4 = new FullScreenAdToolbar(this.A0I, this.A0N, this.A0K, 0, this.A0F.A0r());
        r4.setFullscreen(true);
        r4.A06(this.A0F.A0w().A01(), ViewOnClickListenerC3652Tl.A08(this.A0F));
        r4.setPageDetailsVisible(false);
        r4.setPageDetails(this.A0F.A10(), this.A0F.A12(), this.A0G.A07(), this.A0F.A11());
        r4.setToolbarListener(new UG(this));
        return r4;
    }

    public static /* synthetic */ InterfaceC3468Mj A08(UD r0) {
        return r0.A0O;
    }

    private ViewOnClickListenerC3652Tl A09() {
        Q0 r0 = this.A07;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.getViewabilityChecker() != null) goto L7;
        return null;
    L7:
        if (this.A07.getTouchDataRecorder() == null) goto L13;
        C1P r4 = this.A0F.A0w().A01();
        ViewOnClickListenerC3652Tl button = new ViewOnClickListenerC3652Tl(this.A0I, this.A0O.A6R(), r4, this.A0J, this.A0N, this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0F.A0y());
        AbstractC3447Lo.A0K(button);
        button.setText(this.A0F.A0x().A0F().A04());
        button.setTextSize(14.0f);
        button.setIncludeFontPadding(false);
        int r1 = A0Z;
        button.setPadding(r1, r1, r1, r1);
        button.setOnClickListener(new MS(this));
        return button;
    L13:
        return null;
    }

    public static /* synthetic */ O1 A0A(UD r0) {
        return r0.A0Q;
    }

    private O9 A0B() {
        O9 r3 = new O9(this.A0I, this.A0F.A0w().A01(), true, 16, 14, 0);
        r3.A03(this.A0F.A0x().A0E().A06(), this.A0F.A0x().A0E().A05(), null, false, true);
        TextView descriptionTv = r3.getDescriptionTextView();
        descriptionTv.setAlpha(0.8f);
        descriptionTv.setMaxLines(1);
        descriptionTv.setEllipsize(TextUtils.TruncateAt.END);
        TextView descriptionTv2 = r3.getTitleTextView();
        descriptionTv2.setMaxLines(1);
        descriptionTv2.setEllipsize(TextUtils.TruncateAt.END);
        return r3;
    }

    public static /* synthetic */ Q0 A0C(UD r0) {
        return r0.A07;
    }

    public static /* synthetic */ AtomicBoolean A0E(UD r0) {
        return r0.A0S;
    }

    public static /* synthetic */ AtomicBoolean A0F(UD r0) {
        return r0.A0T;
    }

    private void A0G() {
        int r3 = A0c;
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r3, r3);
        r7.addRule(15);
        r7.addRule(9);
        O3 r6 = new O3(this.A0I);
        AbstractC3447Lo.A0M(r6, 0);
        AbstractC3447Lo.A0K(r6);
        new AsyncTaskC3657Tq(r6, this.A0I).A05(r3, r3).A07(this.A0F.A10().A01());
        TextView r1 = new TextView(this.A0I);
        AbstractC3447Lo.A0K(r1);
        r1.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r1.setTextColor(this.A0F.A0w().A01().A06(true));
        r1.setText(this.A0F.A0x().A0E().A06());
        r1.setTextSize(16.0f);
        r1.setMaxLines(1);
        r1.setEllipsize(TextUtils.TruncateAt.END);
        O5 r15 = new O5(this.A0I, A0f, 5, A0e, -1);
        r15.setGravity(16);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -1);
        TextView r4 = new TextView(this.A0I);
        r4.setTextColor(this.A0F.A0w().A01().A06(true));
        r4.setGravity(16);
        r4.setIncludeFontPadding(false);
        LinearLayout.LayoutParams starRatingContainerParams = new LinearLayout.LayoutParams(-2, -1);
        int r12 = A0a;
        starRatingContainerParams.leftMargin = r12;
        LinearLayout r5 = new LinearLayout(this.A0I);
        r5.setOrientation(0);
        r5.setGravity(16);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, A0d);
        r11.topMargin = r12 / 2;
        r11.addRule(3, r1.getId());
        r5.addView(r15, r13);
        r5.addView(r4, starRatingContainerParams);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-2, -2);
        r10.leftMargin = r12;
        r10.addRule(1, r6.getId());
        r10.addRule(15);
        RelativeLayout r9 = new RelativeLayout(getContext());
        r9.addView(r5, r11);
        r9.addView(r1);
        RelativeLayout r0 = this.A02;
        if (r0 == null) goto L10;
        r0.removeAllViews();
        RelativeLayout r8 = this.A02;
        if (A0Y[4].length() != 18) goto L7;
        A0Y[4] = "bsFsSO04IJ4eZVQxRT";
        r8.addView(r9, r10);
        this.A02.addView(r6, r7);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (TextUtils.isEmpty(this.A0F.A0x().A0E().A03()) == false) goto L13;
        r5.setVisibility(8);
        return;
    L13:
        r5.setVisibility(0);
        r15.setRating(Float.parseFloat(this.A0F.A0x().A0E().A03()));
        if (this.A0F.A0x().A0E().A02() == null) goto L16;
        r4.setText(A0D(0, 1, 66) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A0F.A0x().A0E().A02())) + A0D(1, 1, 78));
        return;
    }

    private void A0H() {
        if (this.A0G.A0I() == false) goto L9;
        A0J();
    L6:
        if (Build.VERSION.SDK_INT < 19) goto L10;
        this.A0M.A05(EnumC3433La.A04);
        return;
    L10:
        return;
    L9:
        A0M();
        goto L6
    }

    private void A0I() {
        this.A0D = true;
        if (this.A0F.A0x().A0M() == false) goto L6;
        this.A08.A05();
        this.A0N.A44(this.A0O.A5s(), new C9H(0, 0));
        return;
    }

    private void A0J() {
        C3543Pg r2 = new C3541Pe(this.A0I, this.A0F.A0x().A0E(), this.A0F.A10()).A08(this.A0F.A0w().A01()).A0A(this.A0G.A0G()).A09(this.A0G.A0D()).A07(AdError.SERVER_ERROR_CODE).A0B();
        JC.A04(r2, this.A0K, J9.A0U);
        addView(r2, A0i);
        r2.A04(new UI(this));
    }

    private void A0K() {
        this.A06 = A09();
        RelativeLayout r0 = new RelativeLayout(getContext());
        this.A01 = r0;
        AbstractC3447Lo.A0K(r0);
        RelativeLayout.LayoutParams iconAndMetaDataContainerParams = new RelativeLayout.LayoutParams(-2, -2);
        int r5 = A0b;
        int r1 = A0h;
        iconAndMetaDataContainerParams.setMargins(r5, r1, r5, r1);
        iconAndMetaDataContainerParams.addRule(12);
        RelativeLayout r2 = new RelativeLayout(getContext());
        this.A02 = r2;
        AbstractC3447Lo.A0K(r2);
        if (this.A0U == false) goto L12;
        A0G();
    L5:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.setMargins(0, 0, r5, 0);
        this.A01.addView(this.A02, r3);
        ViewOnClickListenerC3652Tl r4 = this.A06;
        if (r4 == null) goto L8;
        r3.addRule(0, r4.getId());
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(11);
        r6.addRule(6, this.A02.getId());
        r6.addRule(8, this.A02.getId());
        this.A01.addView(this.A06, r6);
    L8:
        AbstractC3447Lo.A0K(this.A0W);
        RelativeLayout.LayoutParams adWebViewParams = new RelativeLayout.LayoutParams(-1, -2);
        adWebViewParams.addRule(10);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -1);
        r7.setMargins(r5, 0, r5, 0);
        r7.addRule(3, this.A0W.getId());
        r7.addRule(2, this.A01.getId());
        this.A0W.setVisibility(4);
        this.A07.setVisibility(4);
        this.A01.setVisibility(4);
        addView(this.A0W, adWebViewParams);
        addView(this.A07, r7);
        addView(this.A01, iconAndMetaDataContainerParams);
        if (this.A0G.A0J() == false) goto L13;
        this.A07.A0B();
        return;
    L13:
        return;
    L12:
        RelativeLayout r8 = this.A02;
        O9 r9 = A0B();
        RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        r8.addView(r9, appMetadataLayoutParams);
        goto L5
    }

    private void A0L() {
        new JA(this.A0F.A12(), this.A0J).A04(J9.A0r, null);
        this.A0S.set(true);
        AbstractC3447Lo.A0T(this);
        AbstractC3447Lo.A0H(this.A07);
        AbstractC3447Lo.A0a(new View[]{this.A0Q, this.A00, this.A07});
        AbstractC3447Lo.A0L(this.A0W);
        AbstractC3447Lo.A0L(this.A06);
        Pair<Q4, View> r2 = this.A0R.A03(this.A06);
        this.A00 = (View) r2.second;
        switch(MT.A00[((Q4) r2.first).ordinal()]) {
            case 1: goto L9;
            case 2: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        RelativeLayout r1 = this.A01;
        if (r1 == null) goto L8;
        AbstractC3447Lo.A0a(new View[]{r1});
    L8:
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        return;
    L9:
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        r4.setMargins(0, this.A0W.getToolbarHeight(), 0, 0);
        AbstractC3447Lo.A0L(this.A01);
        RelativeLayout r0 = this.A01;
        if (r0 == null) goto L14;
        int r3 = r0.getId();
        if (A0Y[5].charAt(2) == 'm') goto L16;
        A0Y[0] = "6k4i0rLafWNu6HrnPvo1bAEbeaagXJGg";
        r4.addRule(2, r3);
        goto L14
    L16:
        throw new RuntimeException();
    L14:
        addView(this.A00, r4);
    }

    private void A0M() {
        AbstractC3447Lo.A0T(this);
        if (this.A0G.A0J() == true) goto L9;
        Q0 r3 = this.A07;
        if (A0Y[4].length() != 18) goto L7;
        String[] r2 = A0Y;
        r2[1] = "xj34PAIXy0BC0JvFurkBkOtWc";
        r2[2] = "hWQrQPNffHRqy";
        r3.A0B();
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        this.A0W.setVisibility(0);
        this.A07.setVisibility(0);
        RelativeLayout r0 = this.A01;
        if (r0 == null) goto L13;
        r0.setVisibility(0);
    L13:
        if (this.A06 != null) goto L15;
    L19:
        this.A0L.A07();
        return;
    L15:
        if (this.A0F.A0u() <= 0) goto L19;
        if (this.A05 != null) goto L19;
        L9 r1 = new L9(this.A0F.A0u(), new UH(this));
        this.A05 = r1;
        r1.A07();
        goto L19
    }

    private void A0O(int r7) {
        String r5 = String.valueOf(r7);
        Toast r4 = this.A03;
        String r3 = this.A0G.A0C();
        String progress = A0D(2, 6, 31);
        AbstractC3447Lo.A0Y(r4, r3.replace(progress, r5), 49, 0, A0g);
    }

    public static /* synthetic */ void A0P(UD r0) {
        r0.A0I();
    }

    public static /* synthetic */ void A0Q(UD r0) {
        r0.A0L();
    }

    public static /* synthetic */ void A0R(UD r0) {
        r0.A0M();
    }

    public static /* synthetic */ void A0S(UD r0, int r1) {
        r0.A0O(r1);
    }

    public static /* synthetic */ void A0T(UD r0, boolean r1, String r2) {
        r0.A0U(r1, r2);
    }

    private void A0U(boolean r13, String r14) {
        this.A0A = true;
        HashMap r3 = new HashMap();
        if (r13 == false) goto L7;
        String r4 = A0D(79, 13, 17);
    L5:
        r3.put(A0D(8, 12, 121), r4);
        r3.put(A0D(20, 12, 40), r14);
        new C3502Nr(this.A0I, this.A0O.A6R(), this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0J, this.A0F.A0y(), this.A0N).A07(this.A0F.A12(), this.A0F.A0x().A0F().A05(), r3);
        return;
    L7:
        r4 = A0D(44, 12, 51);
        goto L5
    }

    private boolean A0V() {
        if (this.A0F.A0P().equals(A0D(65, 14, 37)) == false) goto L5;
    L12:
        return true;
    L5:
        if (this.A0F.A0P().equals(A0D(32, 12, 100)) == false) goto L14;
        AbstractC3883b5 r3 = this.A0F;
        if (A0Y[4].length() != 18) goto L9;
        A0Y[0] = "r5y7OBqhAYVA47bIfl4AlIWKO2XfiX80";
        if (r3.A0x().A0O() == false) goto L14;
    L9:
        throw new RuntimeException();
    L14:
        return false;
    }

    private boolean A0W() {
        if (this.A0V == true) goto L5;
    L12:
        return false;
    L5:
        if (this.A0C == true) goto L12;
        if (this.A0E == true) goto L12;
        if (this.A0G.A07() >= this.A0F.A0x().A0D().A02()) goto L12;
        return true;
    }

    public static /* synthetic */ boolean A0X(UD r0) {
        return r0.A0D;
    }

    public static /* synthetic */ boolean A0Y(UD r0) {
        return r0.A09;
    }

    public static /* synthetic */ boolean A0Z(UD r0) {
        return r0.A0W();
    }

    public static /* synthetic */ boolean A0a(UD r0) {
        return r0.A0U;
    }

    public static /* synthetic */ boolean A0b(UD r0) {
        return r0.A0V;
    }

    public static /* synthetic */ boolean A0c(UD r0) {
        return r0.A0B;
    }

    public static /* synthetic */ boolean A0d(UD r0) {
        return r0.A0E;
    }

    public static /* synthetic */ boolean A0e(UD r0) {
        return r0.A0V();
    }

    public static /* synthetic */ boolean A0f(UD r0) {
        return r0.A0A;
    }

    public static /* synthetic */ boolean A0g(UD r0, boolean r1) {
        r0.A0E = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0h(UD r0, boolean r1) {
        r0.A0C = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r2, Bundle r3, C5V r4) {
        this.A04 = r4;
        r4.A0N(this.A0H);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r2) {
        this.A0L.A06();
        this.A09 = true;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r5) {
        if (this.A0V == true) goto L5;
    L6:
        boolean r3 = this.A0C;
        if (A0Y[5].charAt(2) == 'm') goto L17;
        A0Y[0] = "UQp6GtSKm4mkcrS1rXAjxFqYQJcA6U4M";
        if (r3 == false) goto L11;
        return;
    L11:
        if (this.A0T.get() == true) goto L13;
        return;
    L13:
        if (this.A0L.A05() == true) goto L21;
        this.A0L.A07();
        return;
    L21:
        return;
    L17:
        throw new RuntimeException();
    L5:
        if (this.A0E == false) goto L6;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A0F.A12();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        this.A0M.A03();
        C5V r1 = this.A04;
        if (r1 == null) goto L6;
        r1.A0O(this.A0H);
    L6:
        if (this.A07 == null) goto L13;
        AbstractC3883b5 r3 = this.A0F;
        if (A0Y[0].charAt(29) == 'D') goto L16;
        A0Y[0] = "voPpcOtL9PQSCLq1wYvqOCQr8JaLbGKq";
        if (TextUtils.isEmpty(r3.A12()) == true) goto L12;
        this.A0J.A9X(this.A0F.A12(), new C3493Ni().A03(this.A07.getViewabilityChecker()).A02(this.A07.getTouchDataRecorder()).A05());
    L12:
        this.A07.A0C();
        goto L13
    L16:
        throw new RuntimeException();
    L13:
        this.A0L.A06();
        this.A0W.setToolbarListener(null);
        this.A03 = null;
        this.A04 = null;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        if (r2 == false) goto L6;
        ACu(false);
        return;
    L6:
        ACW(false);
    }

    public void setListener(MC r1) {
    }

    public void setServerSideRewardHandler(Q7 r1) {
        this.A08 = r1;
    }
}
