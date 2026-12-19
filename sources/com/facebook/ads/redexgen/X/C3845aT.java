package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3845aT implements AnonymousClass23 {
    public static byte[] A09;
    public static String[] A0A;
    public static final String A0B = null;
    public long A00;
    public InterstitialAd A01;
    public C1F A02;
    public FQ A03;
    public boolean A04;
    public boolean A05;
    public final C3780Yn A06;
    public final InterstitialAdExtendedListener A07;
    public final AnonymousClass26 A08;

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 110);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A09 = new byte[]{-59, -14, -92, -27, -24, -92, -16, -13, -27, -24, -92, -19, -9, -92, -27, -16, -10, -23, -27, -24, -3, -92, -19, -14, -92, -12, -10, -13, -21, -10, -23, -9, -9, -78, -92, -35, -13, -7, -92, -9, -20, -13, -7, -16, -24, -92, -5, -27, -19, -8, -92, -22, -13, -10, -92, -27, -24, -48, -13, -27, -24, -23, -24, -84, -83, -92, -8, -13, -92, -26, -23, -92, -25, -27, -16, -16, -23, -24, -4, 33, 39, 24, 37, 38, 39, 28, 39, 28, 20, 31, -45, 31, 34, 20, 23, -45, 22, 20, 31, 31, 24, 23, -45, 42, 27, 28, 31, 24, -45, 38, 27, 34, 42, 28, 33, 26, -45, 28, 33, 39, 24, 37, 38, 39, 28, 39, 28, 20, 31, -31, 13, 28, 21};
    }

    static {
        A0A = new String[]{"Q9RghtL5kPMxXUG2hlpmHrVaJwYYGwGq", "TIO3FaU0Mikock0w3rckrPhiuYRMfGhJ", "k6SAISDvmHdOF1rkjeEeymm6HvDlJVR0", "eDRhFd25R2oFsFg27vb0d5UADzs1KoZv", "MaVPWgska1IH7XOKtPwNB8GdxIWUIxDt", "dS1g8OO0fBonmOwqVSSlXi39LbvMIXQb", "JdFW5Fpsu4G", "QGzwgj8zvaLwI8"};
        A0A();
        A0B = C3845aT.class.getSimpleName();
    }

    public C3845aT(AnonymousClass26 r3, C2K r4, String r5) {
        this.A00 = -1;
        this.A08 = r3;
        this.A06 = r3.A05();
        this.A07 = new C3833aH(r5, r4, this);
    }

    public static /* synthetic */ long A00(C3845aT r1) {
        return r1.A00;
    }

    public static /* synthetic */ InterstitialAd A01(C3845aT r0) {
        return r0.A01;
    }

    public static /* synthetic */ InterstitialAd A02(C3845aT r0, InterstitialAd r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ InterstitialAdExtendedListener A03(C3845aT r0) {
        return r0.A07;
    }

    public static /* synthetic */ C1F A04(C3845aT r0) {
        return r0.A02;
    }

    public static /* synthetic */ C1F A05(C3845aT r0, C1F r1) {
        r0.A02 = r1;
        return r1;
    }

    public static /* synthetic */ FQ A06(C3845aT r0) {
        return r0.A03;
    }

    public static /* synthetic */ FQ A07(C3845aT r0, FQ r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ AnonymousClass26 A08(C3845aT r0) {
        return r0.A08;
    }

    public static /* synthetic */ boolean A0B(C3845aT r0, boolean r1) {
        r0.A05 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A0C(C3845aT r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    public final long A0D() {
        FQ r0 = this.A03;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.A0E();
    }

    public final AnonymousClass26 A0E() {
        return this.A08;
    }

    public final C3780Yn A0F() {
        return this.A06;
    }

    public final void A0G(EnumSet<CacheFlag> cacheFlags, String r15) {
        this.A00 = System.currentTimeMillis();
        if (this.A05 == false) goto L5;
    L7:
        this.A05 = false;
        if (this.A04 == true) goto L10;
    L13:
        FQ r1 = this.A03;
        if (r1 == null) goto L16;
        r1.A0P(new C3850aY(this));
        this.A03.A0K();
        this.A03 = null;
    L16:
        DisplayMetrics r2 = this.A06.getResources().getDisplayMetrics();
        C29751u r5 = new C29751u(this.A08.A0A(), AbstractC3392Ji.A00(r2), AdPlacementType.INTERSTITIAL, EnumC3388Je.A07, 1, cacheFlags, this.A08.A06());
        if (C3369Ih.A28(this.A06) == false) goto L25;
        String r4 = C3432Kz.A02(this.A06, this.A08.A08());
        if (r4 == null) goto L25;
        AnonymousClass26 r3 = this.A08;
        if (A0A[6].length() != 11) goto L23;
        String[] r6 = A0A;
        r6[3] = "6YCA3PHZSlLj0jmN2b2hvaW99ZyRMwjh";
        r6[5] = "7PoIPIeUN8KAt8vfreK3c69iBAU82q7R";
        r3.A0I(r4);
        goto L25
    L23:
        throw new RuntimeException();
    L25:
        r5.A06(this.A08.A08());
        r5.A07(this.A08.A09());
        r5.A04(this.A08.A03());
        FQ r7 = new FQ(this.A06, r5);
        this.A03 = r7;
        r7.A0P(new C3847aV(this));
        this.A03.A0T(r15);
        return;
    L10:
        if (C3369Ih.A0e(this.A06) == true) goto L13;
        AnonymousClass89 r8 = this.A06.A07();
        int r9 = C8A.A0L;
        C8B r10 = new C8B(A09(78, 52, 69));
        r8.A9a(A09(130, 3, 62), r9, r10);
        AdErrorType r11 = AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD;
        this.A06.A0E().A2m(C3438Lf.A01(this.A00), r11.getErrorCode(), r11.getDefaultErrorMessage());
        this.A07.onError(this.A08.A01(), new AdError(r11.getErrorCode(), r11.getDefaultErrorMessage()));
        return;
    L5:
        if (this.A03 == null) goto L7;
        Log.w(A0B, A09(0, 78, 22));
        goto L7
    }

    public final boolean A0H() {
        FQ r0 = this.A03;
        if (r0 != null) goto L5;
    L6:
        return true;
    L5:
        if (r0.A0W() == true) goto L6;
        return false;
    }

    public final boolean A0I() {
        return this.A05;
    }

    public final boolean A0J() {
        AdError r6 = AdError.SHOW_CALLED_BEFORE_LOAD_ERROR;
        if (this.A05 == true) goto L6;
        this.A06.A0E().A2m(C3438Lf.A01(this.A00), r6.getErrorCode(), r6.getErrorMessage());
        this.A07.onError(this.A08.A01(), r6);
        return false;
    L6:
        FQ r0 = this.A03;
        if (r0 != null) goto L10;
        AnonymousClass89 r7 = this.A06.A07();
        int r4 = C8A.A0S;
        C8B r3 = new C8B(AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL.getDefaultErrorMessage());
        r7.A9a(A09(130, 3, 62), r4, r3);
        this.A06.A0E().A2m(C3438Lf.A01(this.A00), r6.getErrorCode(), r6.getErrorMessage());
        this.A07.onError(this.A08.A01(), r6);
        return false;
    L10:
        r0.A0J();
        this.A04 = true;
        this.A05 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass23
    public final void destroy() {
        FQ r1 = this.A03;
        if (r1 == null) goto L6;
        r1.A0P(new C3846aU(this));
        this.A03.A0V(true);
        this.A03 = null;
        this.A05 = false;
        this.A04 = false;
        return;
    }
}
