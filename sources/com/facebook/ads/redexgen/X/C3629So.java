package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.So, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3629So extends FrameLayout implements MD {
    public static byte[] A0L;
    public static String[] A0M;
    public static final RelativeLayout.LayoutParams A0N = null;
    public int A00;
    public int A01;
    public int A02;
    public C3505Nu A03;
    public PQ A04;
    public Q7 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C3881b3 A0A;
    public final C5T A0B;
    public final C30856c A0C;
    public final C3780Yn A0D;
    public final J2 A0E;
    public final JA A0F;
    public final ViewOnSystemUiVisibilityChangeListenerC3434Lb A0G;
    public final MC A0H;
    public final FullScreenAdToolbar A0I;
    public final InterfaceC3468Mj A0J;
    public final ArrayList<C3539Pc> A0K;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private PQ A08(boolean r26, int r27) {
        C3631Sq r1 = new C3631Sq(this, r27);
        AbstractC3883b5 r10 = this.A0A.A0v(this.A00);
        if (this.A0A.A13() == false) goto L8;
        int r7 = this.A00;
        String[] r5 = A0M;
        String r4 = r5[3];
        String r2 = r5[4];
        if (r4.length() != r2.length()) goto L7;
        A0M[2] = "bDB0WKM3tjeRkIfEXbhmbXqmjWoJ3lp1";
        if (r7 <= 0) goto L8;
        boolean r22 = true;
    L13:
        if (this.A0A.A12() == true) goto L15;
    L24:
        boolean r23 = false;
    L17:
        String r6 = this.A0A.A0x();
        if (A0V(r10) == false) goto L26;
        int r24 = A01(this.A00);
        if (r24 != 0) goto L22;
        this.A09 = true;
    L22:
        this.A0D.A0E().AGG(EnumC29340e.A05);
        this.A0D.A0E().AFv(this.A00);
        this.A0D.A0E().A4D(r6);
        return new T8(this.A0D, this.A0J, this.A00, this.A0E, r10, this.A0H, this.A0I, r22, r23, r1, r24);
    L26:
        if (r10.A0x().A0N() == false) goto L29;
        this.A0D.A0E().AGG(EnumC29340e.A06);
        this.A0D.A0E().AFv(this.A00);
        this.A0D.A0E().A4D(r6);
        return new C3638Sx(this.A0D, this.A0E, this.A0I, r10, this.A0C, this.A0J, this.A00, this.A0H, this.A0F, r27, r22, r23, r1);
    L29:
        this.A0D.A0E().AGG(EnumC29340e.A06);
        this.A0D.A0E().AFv(this.A00);
        this.A0D.A0E().A4D(r6);
        return new T4(this.A0D, this.A0E, r10, this.A0C, this.A0J, this.A00, this.A0H, this.A0F, this.A0A.A0G(), r27, this.A0A.A0r(), r26, this.A0A.A0t(), this.A0A.A14(), r22, r23, r1);
    L15:
        if (this.A00 <= 0) goto L24;
        r23 = true;
        goto L17
    L7:
        throw new RuntimeException();
    L8:
        r22 = false;
        goto L13
    }

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0L, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 39);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0L = new byte[]{113, -64, -73, 113, -62, -27, -95};
        String[] r2 = A0M;
        String r1 = r2[3];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L5;
        A0M[2] = "BvaU1dA3vF4hXYIjQV5InfWnSlZ4OmYy";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0M = new String[]{"n8b1XAz0kHAkpiWEmzC3t1pF5U", "eWK394xXCAUBfgpESuKIG56NqbrNFWJq", "5CdOn8t3diym6HDjOq5Y6uNvOx4lt5g3", "HN0pIlpAYl374dQUYji0gU", "nPJn2NzIeBIJ0ob92wkGV5", "7vv965TmOe", "OL6PAd", "N5PSCRASy1"};
        A0D();
        A0N = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C3629So(C3780Yn r5, InterfaceC3468Mj r6, J2 r7, C3881b3 r8, C30856c r9, MC r10) {
        super(r5);
        this.A0K = new ArrayList();
        this.A09 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = true;
        this.A02 = 1;
        this.A00 = 0;
        this.A01 = 0;
        this.A0B = new C3632Sr(this);
        this.A0D = r5;
        this.A0J = r6;
        this.A0E = r7;
        this.A0A = r8;
        this.A0C = r9;
        this.A0H = r10;
        this.A0F = new JA(r8.A0v(0).A12(), r7);
        ViewOnSystemUiVisibilityChangeListenerC3434Lb r1 = new ViewOnSystemUiVisibilityChangeListenerC3434Lb(this);
        this.A0G = r1;
        r1.A05(EnumC3433La.A03);
        this.A05 = new Q7(r5, r6, r8.A0T(), r10);
        FullScreenAdToolbar r3 = A05();
        this.A0I = r3;
        addView(r3, new FrameLayout.LayoutParams(-1, r3.getToolbarHeight()));
    }

    private int A00() {
        if (this.A09 == true) goto L18;
        PQ r0 = this.A04;
        if (r0 != null) goto L7;
    L16:
        return 0;
    L7:
        if (r0.A15() == false) goto L16;
        if (this.A0A.A0r() != 1) goto L16;
        int r5 = this.A02;
        String[] r2 = A0M;
        String r1 = r2[7];
        String r3 = r2[5];
        if (r1.length() != r3.length()) goto L13;
        A0M[1] = "h3DELnp0sNRc9bbpqXLt3U6CPzizCup7";
        A0R(false, r5);
        return 1;
    L13:
        throw new RuntimeException();
    L18:
        if (A0S() == false) goto L37;
        PQ r6 = this.A04;
        String[] r4 = A0M;
        String r7 = r4[6];
        String r8 = r4[0];
        if (r7.length() == r8.length()) goto L34;
        A0M[2] = "PfeCIYv3PZ6V9ed6Ac8a5BK1jHBlhn63";
        if (r6 == null) goto L37;
    L24:
        if (r6.A15() == true) goto L30;
        if (this.A0A.A0r() == 2) goto L30;
        if (this.A04.A14() == true) goto L37;
    L30:
        if (this.A0A.A14() == true) goto L32;
        this.A08 = true;
    L32:
        A0R(false, this.A02);
        return 2;
    L34:
        String[] r9 = A0M;
        r9[7] = "uk3hUwbnz5";
        r9[5] = "FBSNZaACy9";
        if (r6 != null) goto L24;
    L37:
        PQ r10 = this.A04;
        if (r10 == null) goto L48;
        if (r10.A14() == false) goto L48;
        FullScreenAdToolbar r11 = this.A0I;
        String[] r12 = A0M;
        String r13 = r12[7];
        String r14 = r12[5];
        if (r13.length() == r14.length()) goto L45;
        String[] r15 = A0M;
        r15[6] = "XNlvih";
        r15[0] = "F6xo912A6Q9UlQk1GkOWqLDA82";
        r11.setToolbarActionMode(0);
        this.A0D.A0E().A4F();
        this.A04.A10();
        return 0;
    L45:
        String[] r16 = A0M;
        r16[7] = "jW6HqSaxZ9";
        r16[5] = "bsBLZCHN0w";
        r11.setToolbarActionMode(0);
        this.A0D.A0E().A4F();
        this.A04.A10();
        return 3;
    L48:
        if (A0T() == false) goto L58;
        boolean r17 = A0U();
        String[] r18 = A0M;
        String r19 = r18[6];
        String r20 = r18[0];
        if (r19.length() == r20.length()) goto L56;
        String[] r21 = A0M;
        r21[6] = "4cWKRp";
        r21[0] = "mDqcFWF9PWFdOJ8RIxKoy3CWob";
        if (r17 == true) goto L58;
        A0C();
        return 4;
    L56:
        throw new RuntimeException();
    L58:
        if ((this.A04 instanceof T8) == true) goto L60;
    L63:
        JA r22 = this.A0F;
        if (A0M[2].charAt(7) == '3') goto L67;
        r22.A04(J9.A07, null);
        A0H(4);
        return 6;
    L67:
        String[] r23 = A0M;
        r23[6] = "m8cXZ3";
        r23[0] = "vuCqBh4GGcmIEOdpzcwHlLdLjb";
        r22.A04(J9.A07, null);
        A0H(4);
        return 6;
    L60:
        if (A0S() == false) goto L63;
        A0R(false, this.A02);
        return 5;
    }

    private int A01(int r2) {
        if (this.A0A.A14() == false) goto L10;
        if (r2 >= this.A0A.A0z().size()) goto L10;
        if (r2 < 0) goto L10;
        return this.A0A.A0z().get(r2).intValue();
    L10:
        return this.A0A.A0G();
    }

    public static /* synthetic */ int A02(C3629So r1, int r2) {
        int r0 = r1.A01 + r2;
        r1.A01 = r0;
        return r0;
    }

    public static /* synthetic */ C3780Yn A03(C3629So r0) {
        return r0.A0D;
    }

    public static /* synthetic */ MC A04(C3629So r0) {
        return r0.A0H;
    }

    private FullScreenAdToolbar A05() {
        FullScreenAdToolbar r1 = new FullScreenAdToolbar(this.A0D, this.A0H, this.A0F, 2);
        r1.setFullscreen(true);
        r1.setToolbarListener(new C3630Sp(this));
        return r1;
    }

    public static /* synthetic */ FullScreenAdToolbar A06(C3629So r0) {
        return r0.A0I;
    }

    public static /* synthetic */ InterfaceC3468Mj A07(C3629So r0) {
        return r0.A0J;
    }

    private void A0A() {
        int r1 = A00();
        if (r1 == 0) goto L6;
        this.A0D.A0E().A4G(r1);
        return;
    }

    private void A0B() {
        int r0 = this.A00;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.A0A.A0v(r0 - 1).A12()) == true) goto L16;
        J2 r4 = this.A0E;
        String r3 = this.A0A.A0v(this.A00 - 1).A12();
        C3493Ni r1 = new C3493Ni();
        PQ r2 = this.A04;
        C3439Lg r5 = null;
        if (r2 == null) goto L14;
        RE r6 = r2.getAdViewabilityChecker();
    L9:
        C3493Ni r7 = r1.A03(r6);
        PQ r8 = this.A04;
        if (r8 == null) goto L12;
        r5 = r8.getTouchDataRecorder();
    L12:
        r4.A9X(r3, r7.A02(r5).A05());
        return;
    L14:
        r6 = null;
        goto L9
    }

    private void A0C() {
        this.A0D.A0E().A4E();
        this.A07 = true;
        this.A03 = new C3505Nu(this.A0D, this.A0A, this.A0E, this.A0H, this.A0I.getToolbarHeight(), this.A02);
        C3539Pc r5 = null;
        Iterator<C3539Pc> r6 = this.A0K.iterator();
    L3:
        boolean r4 = r6.hasNext();
        if (A0M[1].charAt(22) != '6') goto L6;
        String[] r2 = A0M;
        r2[7] = "ZPnrdglx3i";
        r2[5] = "Z92DtyKnO3";
        if (r4 == false) goto L13;
        C3539Pc r3 = r6.next();
        if (r3.A00 != C3539Pc.A06) goto L3;
        r5 = r3;
    L13:
        if (r5 == null) goto L21;
        A0I(this.A03, r5);
    L15:
        A0Q(true);
        this.A0I.setOnlyPageDetails(null);
        PQ r0 = this.A04;
        if (r0 == null) goto L18;
        AbstractC3447Lo.A0J(r0);
        this.A04.A0z();
        this.A04 = null;
    L18:
        AbstractC3447Lo.A0J(this.A03);
        AbstractC3447Lo.A0G(1102, this.A03);
        addView(this.A03, 0, new FrameLayout.LayoutParams(-1, -1));
        return;
    L21:
        if (this.A0K.isEmpty() == true) goto L15;
        A0I(this.A03, this.A0K.get(0));
        goto L15
    L6:
        throw new RuntimeException();
    }

    private final void A0E() {
        if (Build.VERSION.SDK_INT >= 19) goto L5;
        return;
    L5:
        EnumC3433La r1 = EnumC3433La.A04;
        this.A0G.A05(r1);
    }

    private synchronized void A0F() {
        monitor-enter(this);
        this.A0H.A43(this.A0J.A5s());     // Catch: Throwable -> L6
        this.A05.A05();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void A0G(float r7) {
        float r5 = A01(this.A00 - 1);
        if (this.A0A.A14() == false) goto L20;
        int r0 = 0;
    L5:
        float seenCurrentPosMS = r0 + r7;
        if (r5 <= 0.0f) goto L19;
        float seenCurrentPosMS2 = seenCurrentPosMS / r5;
    L9:
        if (this.A06 == true) goto L11;
    L13:
        float unskippableSeconds = 100.0f * seenCurrentPosMS2;
        this.A0I.setProgress(unskippableSeconds);
        if (seenCurrentPosMS2 >= 1.0f) goto L16;
        return;
    L16:
        if (this.A09 == true) goto L22;
        this.A09 = true;
        this.A0I.setToolbarActionMode(1);
        return;
    L22:
        return;
    L11:
        if (this.A0A.A14() == false) goto L13;
        this.A06 = false;
        this.A0I.setProgressImmediate(0.0f);
        goto L13
    L19:
        seenCurrentPosMS2 = 1.0f;
        goto L9
    L20:
        r0 = this.A01;
        goto L5
    }

    private void A0H(int r3) {
        this.A0D.A0E().A4B(r3);
        this.A09 = true;
        A0F();
        A0B();
        this.A0H.A43(this.A0J.A6u());
    }

    private void A0I(ViewGroup r4, C3539Pc r5) {
        if (r5.A00 == C3539Pc.A06) goto L5;
    L9:
        AbstractC3447Lo.A0M(r4, r5.A01);
    L7:
        this.A0I.setFullscreen(r5.A05);
        this.A0I.A06(r5.A02, r5.A04);
        return;
    L5:
        if (r5.A03 == null) goto L9;
        OA.A00(this.A0D, r4, r5.A03);
        goto L7
    }

    private void A0J(AbstractC3883b5 r5) {
        if (A0V(r5) == false) goto L8;
        int r3 = this.A02;
        if (A0M[2].charAt(7) != '3') goto L7;
        A0M[2] = "vyv5r133RkdgG8M1gH7WIgZDBjsgq9Je";
        if (r3 != 2) goto L8;
        this.A0I.setOnlyPageDetails(r5.A10());
        return;
    L7:
        throw new RuntimeException();
    L8:
        this.A0I.setOnlyPageDetails(null);
    }

    private final void A0K(C5V r3) {
        r3.A0N(this.A0B);
        int r1 = r3.A0J().getResources().getConfiguration().orientation;
        this.A02 = r1;
        A0R(this.A0A.A11(), r1);
        A0E();
    }

    public static /* synthetic */ void A0L(C3629So r0) {
        r0.A0A();
    }

    public static /* synthetic */ void A0M(C3629So r0, float r1) {
        r0.A0G(r1);
    }

    public static /* synthetic */ void A0N(C3629So r0, int r1) {
        r0.A0H(r1);
    }

    public static /* synthetic */ void A0O(C3629So r0, boolean r1) {
        r0.A0Q(r1);
    }

    public static /* synthetic */ void A0P(C3629So r0, boolean r1, int r2) {
        r0.A0R(r1, r2);
    }

    private void A0Q(boolean r8) {
        if (A0T() == true) goto L5;
    L13:
        boolean r6 = false;
    L9:
        boolean r5 = A0S();
        if (A0M[1].charAt(22) != '6') goto L12;
        String[] r2 = A0M;
        r2[7] = "fhNsXNJVUA";
        r2[5] = "wXa0tVX5fv";
        if (r5 == true) goto L22;
        if (r6 == true) goto L22;
        this.A09 = true;
        if (r8 == false) goto L20;
        this.A0I.setToolbarActionMessage(A09(0, 0, 66));
    L20:
        this.A0I.setToolbarActionMode(0);
        return;
    L22:
        this.A0I.setToolbarActionMode(1);
        return;
    L12:
        throw new RuntimeException();
    L5:
        if (A0S() == true) goto L13;
        if (A0U() == true) goto L13;
        r6 = true;
        goto L9
    }

    private void A0R(boolean r6, int r7) {
        PQ r0 = this.A04;
        if (r0 == null) goto L10;
        r0.A0z();
        PQ r3 = this.A04;
        if (A0M[1].charAt(22) != '6') goto L7;
        A0M[2] = "W3TlfOl3oEXDpQnuuCTH10eCcUmU4b3A";
        r3.removeAllViews();
        AbstractC3447Lo.A0J(this.A04);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (A0S() == true) goto L18;
        this.A09 = true;
        if (A0T() == false) goto L15;
        A0C();
        return;
    L15:
        A0H(1);
        return;
    L18:
        if (this.A0A.A14() == false) goto L20;
        this.A09 = false;
        this.A0I.setProgressImmediate(0.0f);
    L20:
        boolean isLoaded = this.A0D.A00().A8x(this.A0A.A0v(this.A00).A12(), this.A0A.A0w());
        if (isLoaded == true) goto L24;
        this.A0D.A0E().A4C();
        A0H(2);
        return;
    L24:
        PQ r1 = A08(r6, r7);
        this.A04 = r1;
        setupToolbarForAd(r1);
        addView(this.A04, 0, A0N);
        this.A00++;
        this.A04.A11();
    }

    private boolean A0S() {
        if (this.A00 >= this.A0A.A0s()) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0T() {
        if (this.A0A.A0r() != 2) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0U() {
        return this.A07;
    }

    public static boolean A0V(AbstractC3883b5 r0) {
        return TextUtils.isEmpty(r0.A0x().A0D().A08());
    }

    public static /* synthetic */ boolean A0W(C3629So r0) {
        return r0.A08;
    }

    public static /* synthetic */ boolean A0X(C3629So r0, boolean r1) {
        r0.A09 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r3, Bundle r4, C5V r5) {
        this.A0H.A3U(this, A0N);
        A0K(r5);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r2) {
        PQ r0 = this.A04;
        if (r0 == null) goto L6;
        r0.A12(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r2) {
        PQ r0 = this.A04;
        if (r0 == null) goto L6;
        r0.A13(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    public PQ getContentView() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        this.A02 = r3.orientation;
        PQ r0 = this.A04;
        if (r0 == null) goto L5;
        r0.onConfigurationChanged(r3);
    L5:
        PQ r1 = this.A04;
        if ((r1 instanceof T8) == false) goto L9;
        A0I(r1, r1.getFullScreenAdStyle());
        A0J(this.A04.getAdDataBundle());
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        PQ r0 = this.A04;
        if (r0 == null) goto L5;
        r0.A0z();
        this.A04 = null;
    L5:
        this.A0D.A00().A4H(this.A0A.A0w());
        this.A0G.A03();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r2) {
        return super.onInterceptTouchEvent(r2);
    }

    public void setListener(MC r1) {
    }

    public void setServerSideRewardHandler(Q7 r1) {
        this.A05 = r1;
    }

    private void setupToolbarForAd(PQ r8) {
        if (this.A0I != null) goto L5;
        return;
    L5:
        this.A06 = true;
        AbstractC3883b5 r4 = this.A0A.A0v(this.A00);
        this.A0I.A09(this.A0D, r4.A0r());
        this.A0I.A08(r4.A10(), r4.A12(), A01(this.A00));
        C3539Pc r1 = r8.getFullScreenAdStyle();
        A0I(r8, r1);
        this.A0K.add(r1);
        this.A0I.setToolbarActionMessage(A09(4, 3, 90) + (this.A00 + 1) + A09(0, 4, 42) + this.A0A.A0s());
        if (this.A08 == false) goto L8;
        this.A0I.setToolbarActionMode(1);
    L8:
        A0J(r4);
    }
}
