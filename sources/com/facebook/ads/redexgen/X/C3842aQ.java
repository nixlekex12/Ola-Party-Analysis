package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3842aQ implements AnonymousClass23 {
    public static byte[] A0A;
    public static String[] A0B;
    public static final String A0C = null;
    public int A00;
    public long A01;
    public long A02;
    public RewardedVideoAd A03;
    public C1F A04;
    public FG A05;
    public boolean A06;
    public final C3780Yn A07;
    public final S2SRewardedVideoAdExtendedListener A08;
    public final C2F A09;

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A0A = new byte[]{120, 87, 25, 88, 93, 25, 85, 86, 88, 93, 25, 80, 74, 25, 88, 85, 75, 92, 88, 93, 64, 25, 80, 87, 25, 73, 75, 86, 94, 75, 92, 74, 74, 23, 25, 96, 86, 76, 25, 74, 81, 86, 76, 85, 93, 25, 78, 88, 80, 77, 25, 95, 86, 75, 25, 88, 93, 117, 86, 88, 93, 92, 93, 17, 16, 25, 77, 86, 25, 91, 92, 25, 90, 88, 85, 85, 92, 93, 47, 24, 24, 5, 24, 74, 6, 5, 11, 14, 3, 4, 13, 74, 24, 15, 29, 11, 24, 14, 15, 14, 74, 28, 3, 14, 15, 5, 74, 11, 14, 92, 77, 84};
        if (A0B[6].length() != 24) goto L5;
        String[] r2 = A0B;
        r2[4] = "OGOVhUIoezz1oHK";
        r2[0] = "xl2MkcRK0CWEWUY";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0B = new String[]{"gd6Snq8TqC5qGLc", "5Vo8FrFWo5Fl4YG5W1yHT6ZfMsOXSACT", "HYpFHiAeuVvng5d4eXQK0awgijL0SEef", "zgL9OdntC9Jt", "c4pha1QVXZPHNWU", "oPtBq8V8zceab2K03f0YSkruz1vfGvQp", "tGZii7gSURWSZ1CI0FSKqsks", "YmWpveYB3lCv"};
        A0A();
        A0C = C3842aQ.class.getSimpleName();
    }

    public C3842aQ(C2F r3, C2K r4, String r5) {
        this.A00 = 0;
        this.A06 = false;
        this.A01 = -1;
        this.A09 = r3;
        this.A07 = r3.A0B;
        this.A08 = new C3832aG(r5, r4, this, r3);
    }

    public static /* synthetic */ long A00(C3842aQ r1) {
        return r1.A01;
    }

    public static /* synthetic */ long A01(C3842aQ r1) {
        return r1.A02;
    }

    public static /* synthetic */ RewardedVideoAd A02(C3842aQ r0) {
        return r0.A03;
    }

    public static /* synthetic */ RewardedVideoAd A03(C3842aQ r0, RewardedVideoAd r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ S2SRewardedVideoAdExtendedListener A04(C3842aQ r0) {
        return r0.A08;
    }

    public static /* synthetic */ C1F A05(C3842aQ r0) {
        return r0.A04;
    }

    public static /* synthetic */ C1F A06(C3842aQ r0, C1F r1) {
        r0.A04 = r1;
        return r1;
    }

    public static /* synthetic */ FG A07(C3842aQ r0) {
        return r0.A05;
    }

    public static /* synthetic */ C2F A08(C3842aQ r0) {
        return r0.A09;
    }

    public static /* synthetic */ void A0B(C3842aQ r0, boolean r1) {
        r0.A0D(r1);
    }

    private void A0C(String r13, AdExperienceType r14, boolean r15) {
        if (this.A06 == false) goto L5;
    L7:
        A0D(false);
        this.A06 = false;
        C29751u r5 = new C29751u(this.A09.A0D, EnumC3390Jg.A06, AdPlacementType.REWARDED_VIDEO, EnumC3388Je.A07, 1, this.A09.A0C);
        r5.A08(r15);
        if (C3369Ih.A28(this.A07) == false) goto L16;
        String r4 = C3432Kz.A02(this.A07, this.A09.A06);
        if (r4 == null) goto L16;
        C2F r3 = this.A09;
        String[] r2 = A0B;
        String extraHints = r2[2];
        String r6 = r2[1];
        if (extraHints.charAt(28) != r6.charAt(28)) goto L14;
        A0B[6] = "NRWBzlFLQPOGySbiiYXSLDN6";
        r3.A06 = r4;
        goto L16
    L14:
        throw new RuntimeException();
    L16:
        r5.A06(this.A09.A06);
        r5.A07(this.A09.A07);
        FG r1 = new FG(this.A09.A0B, r5);
        this.A05 = r1;
        r1.A0P(new C3844aS(this));
        this.A05.A0U(r13, r14);
        return;
    L5:
        if (this.A05 == null) goto L7;
        Log.w(A0C, A09(0, 78, 100));
        goto L7
    }

    private void A0D(boolean r3) {
        FG r1 = this.A05;
        if (r1 == null) goto L6;
        r1.A0P(new C3843aR(this));
        this.A05.A0V(r3);
        this.A05 = null;
        return;
    }

    public static /* synthetic */ boolean A0E(C3842aQ r0, boolean r1) {
        r0.A06 = r1;
        return r1;
    }

    public final long A0F() {
        FG r0 = this.A05;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.A0E();
    }

    public final C2F A0G() {
        return this.A09;
    }

    public final C3780Yn A0H() {
        return this.A07;
    }

    public final void A0I(RewardData r2) {
        this.A09.A03 = r2;
        if (this.A06 == false) goto L8;
        FG r0 = this.A05;
        if (r0 == null) goto L9;
        r0.A0X(r2);
        return;
    L9:
        return;
    }

    public final void A0J(String r8, AdExperienceType r9, boolean r10) {
        this.A01 = System.currentTimeMillis();
        A0C(r8, r9, r10);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e(A0C, A09(78, 31, 55), e);
        AnonymousClass89 r5 = this.A09.A0B.A07();
        int r4 = C8A.A0b;
        C8B r3 = new C8B(e);
        r5.A9a(A09(109, 3, 96), r4, r3);
        AdError r6 = AdError.internalError(AdError.INTERNAL_ERROR_2004);
        this.A09.A0B.A0E().A2m(C3438Lf.A01(this.A01), r6.getErrorCode(), r6.getErrorMessage());
        this.A08.onError(this.A09.A00(), r6);
    }

    public final boolean A0K() {
        FG r0 = this.A05;
        if (r0 != null) goto L5;
    L6:
        return true;
    L5:
        if (r0.A0W() == true) goto L6;
        return false;
    }

    public final boolean A0L() {
        return this.A06;
    }

    public final boolean A0M(int r5, long r6) {
        if (this.A06 == true) goto L7;
        this.A08.onError(this.A09.A00(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
        return false;
    L7:
        if (this.A05 == null) goto L10;
        this.A02 = System.currentTimeMillis();
        this.A05.A07.A02(r5);
        this.A05.A07.A03(r6);
        this.A05.A0J();
        this.A06 = false;
        return true;
    L10:
        this.A06 = false;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass23
    public final void destroy() {
        A0D(true);
    }
}
