package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VE extends C30575a implements DefaultMediaViewVideoRendererApi {
    public static byte[] A0F;
    public static String[] A0G;
    public static final String A0H = null;
    public MediaViewVideoRenderer A00;
    public C3780Yn A01;
    public JK A02;
    public JU A03;
    public C3200Ba A04;
    public C7R A05;
    public C7I A06;
    public RD A07;
    public RE A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final QI A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 127);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0E() {
        A0F = new byte[]{7, 32, 56, 47, 34, 39, 42, 110, 60, 43, 32, 42, 43, 60, 43, 60, 110, 45, 38, 39, 34, 42, 110, 45, 33, 32, 40, 39, 41, 96, 14, 38, 39, 42, 34, 21, 42, 38, 52, 21, 42, 39, 38, 44, 99, 42, 48, 99, 45, 54, 47, 47, 120, 99, 54, 45, 34, 33, 47, 38, 99, 55, 44, 99, 37, 42, 45, 39, 99, 42, 55, 109, 16, 43, 36, 39, 41, 32, 101, 49, 42, 101, 35, 44, 43, 33, 101, 8, 32, 33, 44, 36, 19, 44, 32, 50, 19, 44, 33, 32, 42, 101, 38, 45, 44, 41, 33, 107};
    }

    static {
        A0G = new String[]{"mcYgxpLQMmIwsDd5yEmcOVEUvqtoI", "GHoJM0N9xHnxy27wJlEicj6316JJBG", "sAgmez8xlBVRjdgohc9cPNZKpCHjl", "UXd4O0RMEZeMz8rPKuZc9Jx8", "lkMSGOb1N9f2znZPpxO7v43dGPgWn", "ZJq7h5cFUWj9FCmvTSQNl6xA6rnC8", "yifDfgH7QVrqMR4w0vNHSMY9h4Ewh", "QZpfE8IVFABXRQwraZ"};
        A0E();
        A0H = VE.class.getSimpleName();
    }

    public VE() {
        this.A0C = new VK(this);
        this.A0D = new AtomicBoolean(false);
        this.A0E = new AtomicBoolean(false);
        this.A03 = JU.A03;
    }

    private VJ A00(MediaViewVideoRendererApi r2) {
        return new VJ(this, r2);
    }

    private VI A01(MediaViewVideoRendererApi r2) {
        return new VI(this, r2);
    }

    private VG A02() {
        return new VG(this);
    }

    public static /* synthetic */ JK A03(VE r0) {
        return r0.A02;
    }

    public static /* synthetic */ C3200Ba A04(VE r0) {
        return r0.A04;
    }

    private RE A05() {
        return new RE(this.A00, 50, true, new WeakReference(this.A07), this.A01);
    }

    public static /* synthetic */ AtomicBoolean A07(VE r0) {
        return r0.A0E;
    }

    public static /* synthetic */ AtomicBoolean A08(VE r0) {
        return r0.A0D;
    }

    private void A09() {
        C3200Ba r0 = this.A04;
        if (r0 == null) goto L10;
        QJ r3 = (QJ) r0.getVideoView();
        if (A0G[3].length() != 24) goto L7;
        String[] r2 = A0G;
        r2[2] = "uL1T6UePNJ7Kw1irCYcqiA1GlgiEZ";
        r2[0] = "2BZHbySyGqLzqR4K5b7TQMpiAd64K";
        r3.setViewImplInflationListener(this.A0C);
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0A() {
        C3200Ba r0 = this.A04;
        if (r0 == null) goto L6;
        r0.getVideoView().setOnTouchListener(new JJ(this));
        return;
    }

    private void A0B() {
        C3200Ba r0 = this.A04;
        if (r0 == null) goto L10;
        QJ r3 = (QJ) r0.getVideoView();
        String[] r2 = A0G;
        String r1 = r2[4];
        String r4 = r2[1];
        if (r1.length() == r4.length()) goto L9;
        A0G[7] = "MUEPyY1MJMWvhU3XHu";
        r3.setViewImplInflationListener(null);
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0C() {
        if (this.A00.getVisibility() == 0) goto L5;
    L12:
        C3200Ba r0 = this.A04;
        if (r0 != null) goto L15;
    L17:
        this.A08.A0V();
        return;
    L15:
        if (r0.getState() != RB.A05) goto L17;
        this.A0B = true;
        goto L17
    L5:
        if (this.A09 == false) goto L12;
        MediaViewVideoRenderer r3 = this.A00;
        String[] r2 = A0G;
        String r1 = r2[4];
        String r4 = r2[1];
        if (r1.length() == r4.length()) goto L19;
        String[] r5 = A0G;
        r5[4] = "vtumVYeB8x7vkBeCNzRl37Vgwgf5m";
        r5[1] = "l5c2Nb35iHyego1JNAmcVzJY15xyfp";
        if (r3.hasWindowFocus() == false) goto L12;
        this.A08.A0U();
        return;
    L19:
        throw new RuntimeException();
    }

    private void A0D() {
        this.A03 = JU.A03;
        A0B();
    }

    public static /* synthetic */ void A0F(VE r0) {
        r0.A0D();
    }

    public static /* synthetic */ void A0G(VE r0, V2 r1, JK r2) {
        r0.A0I(r1, r2);
    }

    public static /* synthetic */ void A0H(VE r0, QM r1) {
        r0.A0J(r1);
    }

    private void A0I(V2 r6, JK r7) {
        this.A0A = false;
        this.A0B = false;
        this.A02 = r7;
        A09();
        C7R r3 = this.A05;
        if (r6 == null) goto L8;
        JP r4 = r6.A13();
        String[] r2 = A0G;
        String r1 = r2[2];
        String r0 = r2[0];
        if (r1.length() != r0.length()) goto L7;
        A0G[3] = "zpp3cHPhluFOPvL30kkcY8af";
        if (r4 == null) goto L8;
        String r5 = r6.A13().getUrl();
    L12:
        r3.setImage(r5, new VH(this));
        this.A03 = r6.A18();
        this.A06.setPlayAccessibilityLabel(r6.A1E());
        this.A06.setPauseAccessibilityLabel(r6.A1D());
        this.A08.A0U();
        return;
    L7:
        throw new RuntimeException();
    L8:
        r5 = null;
        goto L12
    }

    private void A0J(QM r5) {
        C3200Ba r1 = this.A04;
        if (r1 == null) goto L7;
        r1.A0b(r5, 24);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.e(A0H, A06(30, 42, 60));
        return;
    }

    private boolean A0K() {
        C3200Ba r0 = this.A04;
        if (r0 != null) goto L5;
    L6:
        return false;
    L5:
        if (r0.getState() == RB.A06) goto L6;
        if (this.A03 != JU.A05) goto L10;
    L11:
        return true;
    L10:
        if (this.A03 == JU.A03) goto L11;
        return false;
    }

    public static /* synthetic */ boolean A0L(VE r0) {
        return r0.A0B;
    }

    public static /* synthetic */ boolean A0M(VE r0) {
        return r0.A0A;
    }

    public static /* synthetic */ boolean A0N(VE r0) {
        return r0.A0K();
    }

    public static /* synthetic */ boolean A0O(VE r0, boolean r1) {
        r0.A0B = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0P(VE r0, boolean r1) {
        r0.A0A = r1;
        return r1;
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void initialize(Context r7, MediaViewVideoRenderer r8, MediaViewVideoRendererApi r9, int r10) {
        ((C30575a) r9.getAdComponentViewApi()).A00(this);
        switch(r10) {
            case 0: goto L7;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        JM r3 = A00(r9);
    L8:
        ((C30645h) r9).A06(r3);
        this.A01 = C30595c.A03(r7);
        this.A00 = r8;
        this.A05 = new C7R(this.A01);
        this.A07 = A02();
        this.A08 = A05();
        float density = LD.A02;
        int r4 = (int) (2.0f * density);
        int smallPadding = (int) (25.0f * density);
        this.A06 = new C7I(this.A01);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        r1.addRule(9);
        r1.addRule(12);
        this.A06.setPadding(r4, smallPadding, smallPadding, r4);
        this.A06.setLayoutParams(r1);
        int r2 = 0;
    L10:
        if (r2 >= this.A00.getChildCount()) goto L16;
        View r5 = this.A00.getChildAt(0);
        if ((r5 instanceof C3200Ba) == true) goto L13;
        r2 = r2 + 1;
        goto L10
    L13:
        C3200Ba r6 = (C3200Ba) r5;
        String[] r11 = A0G;
        String r12 = r11[4];
        String r0 = r11[1];
        if (r12.length() == r0.length()) goto L19;
        A0G[3] = "bzrDqpY4LpZuK9aeaZZijHYv";
        this.A04 = r6;
    L19:
        throw new RuntimeException();
    L16:
        C3200Ba r13 = this.A04;
        String[] r14 = A0G;
        String r15 = r14[2];
        String r16 = r14[0];
        if (r15.length() != r16.length()) goto L19;
        String[] r17 = A0G;
        r17[6] = "2aK7TrzSKlLOXQMMYyslcv3rZKnIT";
        r17[5] = "rJ0uIs3irNdkufru0tgAA9z3l7YlJ";
        if (r13 == null) goto L24;
        r13.A0c(this.A05);
        C3200Ba r18 = this.A04;
        String[] r19 = A0G;
        String r20 = r19[6];
        String r21 = r19[5];
        if (r20.length() != r21.length()) goto L31;
        A0G[3] = "N5wNlZvELtjdUjcESL7VUEU7";
        r18.A0c(this.A06);
    L26:
        this.A08.A0W(0);
        this.A08.A0X(250);
        r3.AG3();
        return;
    L31:
        throw new RuntimeException();
    L24:
        if (AdInternalSettings.isDebugBuild() == false) goto L26;
        Log.e(A0H, A06(72, 36, 58));
        goto L26
    L7:
        r3 = A01(r9);
        goto L8
    L5:
        throw new IllegalArgumentException(A06(0, 30, 49));
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09 = true;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A09 = false;
        A0C();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void onPrepared() {
        boolean r2 = C3369Ih.A0n(this.A01);
        this.A00.setOnTouchListener(new JI(this, r2));
        if (r2 == true) goto L6;
        A0A();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentView
    public final void onWindowFocusChanged(boolean r1) {
        super.onWindowFocusChanged(r1);
        A0C();
    }
}
