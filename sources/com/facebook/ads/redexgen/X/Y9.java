package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y9 implements InterfaceC31659r {
    public static byte[] A0A;
    public static String[] A0B;
    public int A00;
    public boolean A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final W2 A07;
    public final I3 A08;
    public final boolean A09;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 83);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0A = new byte[]{-97, -30, -32, -19, -19, -18, -13, -97, -31, -28, -97, -21, -28, -14, -14, -97, -13, -25, -32, -19, -97, -55, -27, -8, -23, -23, -24, -11, -55, -14, -11, -45, -17, -28, -4, -27, -28, -26, -18, -60, -23, -9, -24, -11, -43, -24, -27, -8, -23, -23, -24, -11, -48, -10, 3, 22, 7, 7, 6, 19, -25, 16, 19, -15, 13, 2, 26, 3, 2, 4, 12, -18, 20, 25, 13, 36, -18, 33, 18, 18, 17, 30, -7, 31, -64, -68, -63, -107, -56, -71, -71, -72, -59, -96, -58};
    }

    static {
        A0B = new String[]{"QBw2naITCC87BBmeZEHB", "QG9qcoN67OZ9HCiBeCwQ37yZ8k9VzRIx", "huClURZcVSvs210svchTpygB", "SPjUxwmyMxCkovVHB3ukUPObWP0MyL9L", "Qo3gDbJmZiOUOvD4YrLGADsp8gVNY68y", "aCbITSFANaeoynFt6tlPTZT3Ud0BkJzi", "LC42BZreN0Trrj0tndAjNl8pur2kDdxK", "yIqlj0SUGgDzqSotNJk32MbE6gj6YGfF"};
        A02();
    }

    public Y9() {
        this(new W2(true, 65536));
    }

    @Deprecated
    public Y9(W2 r9) {
        this(r9, 15000, 50000, 2500, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, -1, true);
    }

    @Deprecated
    public Y9(W2 r10, int r11, int r12, int r13, int r14, int r15, boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, null);
    }

    @Deprecated
    public Y9(W2 r8, int r9, int r10, int r11, int r12, int r13, boolean r14, I3 r15) {
        String r5 = A01(54, 19, 78);
        String r3 = A01(21, 1, 70);
        A03(r11, 0, r5, r3);
        String r4 = A01(22, 32, 48);
        A03(r12, 0, r4, r3);
        String r6 = A01(84, 11, 0);
        A03(r9, r11, r6, r5);
        A03(r9, r12, r6, r4);
        A03(r10, r9, A01(73, 11, 89), r6);
        this.A07 = r8;
        this.A06 = ((long) r9) * 1000;
        this.A05 = ((long) r10) * 1000;
        this.A04 = ((long) r11) * 1000;
        this.A03 = ((long) r12) * 1000;
        this.A02 = r13;
        this.A09 = r14;
        this.A08 = r15;
    }

    private final int A00(Y5[] r4, C3318Gh r5) {
        int r2 = 0;
        int i = 0;
    L3:
        int targetBufferSize = r4.length;
        if (i >= targetBufferSize) goto L9;
        if (r5.A00(i) == null) goto L8;
        int targetBufferSize2 = r4[i].A8C();
        r2 = r2 + IF.A01(targetBufferSize2);
    L8:
        i = i + 1;
        goto L3
    L9:
        return r2;
    }

    public static void A03(int r3, int r4, String r5, String r6) {
        if (r3 < r4) goto L6;
        boolean r7 = true;
    L4:
        AbstractC3336Ha.A05(r7, r5 + A01(0, 21, 44) + r6);
        return;
    L6:
        r7 = false;
        goto L4
    }

    private void A04(boolean r4) {
        this.A00 = 0;
        I3 r1 = this.A08;
        if (r1 != null) goto L5;
    L7:
        this.A01 = false;
        if (r4 == false) goto L11;
        this.A07.A03();
        return;
    L11:
        return;
    L5:
        if (this.A01 == false) goto L7;
        r1.A03(0);
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final W2 A60() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final long A65() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final void ACr() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final void ADF() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final void ADN(Y5[] r3, TrackGroupArray r4, C3318Gh r5) {
        int r1 = this.A02;
        if (r1 != (-1)) goto L5;
        r1 = A00(r3, r5);
    L5:
        this.A00 = r1;
        this.A07.A04(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final boolean AFO() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final boolean AGI(long r9, float r11) {
        boolean r6 = true;
        if (this.A07.A02() < this.A00) goto L23;
        boolean r7 = true;
    L5:
        boolean r4 = this.A01;
        long r0 = this.A06;
        if (r11 <= 1.0f) goto L9;
        r0 = Math.min(IF.A0C(r0, r11), this.A05);
    L9:
        if (r9 >= r0) goto L20;
        boolean targetBufferSizeReached = this.A09;
        if (targetBufferSizeReached == true) goto L13;
        if (r7 == false) goto L13;
        r6 = false;
    L13:
        this.A01 = r6;
    L14:
        I3 r3 = this.A08;
        if (A0B[0].length() != 20) goto L17;
        String[] r2 = A0B;
        r2[1] = "QKQzs8A5eNnCMvZO6Czn4VC5jQwn3nPR";
        r2[4] = "QpEe5JzrMZm1KKJ9dYBmwnmG628Fesko";
        if (r3 == null) goto L31;
        boolean targetBufferSizeReached2 = this.A01;
        if (targetBufferSizeReached2 == r4) goto L31;
        if (targetBufferSizeReached2 == false) goto L32;
        r3.A00(0);
        goto L31
    L32:
        r3.A03(0);
    L31:
        return this.A01;
    L17:
        throw new RuntimeException();
    L20:
        if (r9 > this.A05) goto L22;
        if (r7 == false) goto L14;
    L22:
        this.A01 = false;
        goto L14
    L23:
        r7 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final boolean AGL(long r8, float r10, boolean r11) {
        long r5 = IF.A0D(r8, r10);
        if (r11 == false) goto L16;
        long r3 = this.A03;
    L6:
        if (r3 > 0) goto L8;
    L13:
        return true;
    L8:
        if (r5 >= r3) goto L13;
        if (this.A09 == false) goto L12;
    L15:
        return false;
    L12:
        if (this.A07.A02() < this.A00) goto L15;
    L16:
        r3 = this.A04;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31659r
    public final void onPrepared() {
        A04(false);
    }
}
