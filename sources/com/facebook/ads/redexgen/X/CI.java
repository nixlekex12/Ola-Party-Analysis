package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CI implements WP, WQ {
    public static String[] A06;
    public long A00;
    public long A01;
    public long A02;
    public WQ A03;
    public WV[] A04;
    public final WP A05;

    static {
        A06 = new String[]{"ZtwyXb21lqsDJdKT2ajh9JxAXgW69QuB", "FrcJuXyaSLrnc8pAXv2TAxnFyZgF4qHK", "0iGJizGlWH9", "qhteMkWWDojgH5n0mIn7zojGTGtfRfRL", "S4vRLIoihFPQ", "xoDrhUfozcoi1lbYtymgci4hovtTAG3t", "yhmtadr4WKeMx7Xbvtz69UkymvwaYHjB", "iiLQKF6aVsd0mv8Gzt0Boeru5TAZQ446"};
    }

    public CI(WP r3, boolean r4, long r5, long r7) {
        this.A05 = r3;
        this.A04 = new WV[0];
        if (r4 == false) goto L7;
        long r0 = r5;
    L5:
        this.A02 = r0;
        this.A01 = r5;
        this.A00 = r7;
        return;
    L7:
        r0 = -9223372036854775807L;
        goto L5
    }

    private AD A00(long r12, AD r14) {
        long toleranceBeforeUs = IF.A0E(r14.A01, 0, r12 - this.A01);
        long r5 = r14.A00;
        long r9 = this.A00;
        if (r9 != Long.MIN_VALUE) goto L10;
        long r10 = Long.MAX_VALUE;
    L5:
        long r3 = IF.A0E(r5, 0, r10);
        if (toleranceBeforeUs != r14.A01) goto L12;
        if (r3 != r14.A00) goto L12;
        return r14;
    L12:
        return new AD(toleranceBeforeUs, r3);
    L10:
        r10 = r9 - r12;
        goto L5
    }

    private final void A01(WP r2) {
        this.A03.ABC(this);
    }

    public static boolean A02(long r4, InterfaceC3317Gg[] r6) {
        if (r4 == 0) goto L13;
        int r2 = r6.length;
        int r1 = 0;
    L5:
        if (r1 >= r2) goto L13;
        InterfaceC3317Gg r0 = r6[r1];
        if (r0 == null) goto L12;
        if (AbstractC3354Hs.A09(r0.A7u().A0O) == true) goto L12;
        return true;
    L12:
        r1 = r1 + 1;
    L13:
        return false;
    }

    public final boolean A03() {
        if (this.A02 == (-9223372036854775807L)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final boolean A4T(long r2) {
        return this.A05.A4T(r2);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void A5A(long r2, boolean r4) {
        this.A05.A5A(r2, r4);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A5x(long r4, AD r6) {
        long r1 = this.A01;
        if (r4 != r1) goto L5;
        return r1;
    L5:
        AD r2 = A00(r4, r6);
        return this.A05.A5x(r4, r2);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A6D() {
        long r6 = this.A05.A6D();
        if (r6 == Long.MIN_VALUE) goto L10;
        long r1 = this.A00;
        if (r1 != Long.MIN_VALUE) goto L7;
    L13:
        return r6;
    L7:
        if (A06[2].length() == 17) goto L12;
        A06[5] = "DtDan6JMsc2D9dL8KrRs9GVt0cLu7T4O";
        if (r6 < r1) goto L13;
    L12:
        throw new RuntimeException();
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long A7U() {
        long r5 = this.A05.A7U();
        if (r5 == Long.MIN_VALUE) goto L8;
        long r1 = this.A00;
        if (r1 != Long.MIN_VALUE) goto L7;
    L9:
        return r5;
    L7:
        if (r5 < r1) goto L9;
    L8:
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final TrackGroupArray A8B() {
        return this.A05.A8B();
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AAN() throws IOException {
        this.A05.AAN();
    }

    @Override // com.facebook.ads.redexgen.X.FC
    public final /* bridge */ /* synthetic */ void ABC(FD r1) {
        A01((WP) r1);
    }

    @Override // com.facebook.ads.redexgen.X.WQ
    public final void ACj(WP r2) {
        this.A03.ACj(this);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AE4(WQ r2, long r3) {
        this.A03 = r2;
        this.A05.AE4(this, r3);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long AEL() {
        if (A03() == false) goto L12;
        long initialDiscontinuityUs = this.A02;
        if (A06[4].length() != 12) goto L7;
        A06[6] = "LhyfL76jA11YYofpKqTom8Rw5oMGbfG9";
        this.A02 = -9223372036854775807L;
        long r1 = AEL();
        if (r1 == (-9223372036854775807L)) goto L26;
        return r1;
    L26:
        return initialDiscontinuityUs;
    L7:
        throw new RuntimeException();
    L12:
        long r7 = this.A05.AEL();
        if (r7 != (-9223372036854775807L)) goto L15;
        return -9223372036854775807L;
    L15:
        boolean r5 = true;
        if (r7 < this.A01) goto L25;
        boolean r0 = true;
    L18:
        AbstractC3336Ha.A04(r0);
        long discontinuityUs = this.A00;
        if (discontinuityUs != Long.MIN_VALUE) goto L21;
    L22:
        AbstractC3336Ha.A04(r5);
        return r7;
    L21:
        if (r7 <= discontinuityUs) goto L22;
        r5 = false;
        goto L22
    L25:
        r0 = false;
        goto L18
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final void AER(long r2) {
        this.A05.AER(r2);
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long AFl(long r10) {
        this.A02 = -9223372036854775807L;
        WV[] r3 = this.A04;
        int r2 = r3.length;
        boolean r8 = false;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L8;
        WV r0 = r3[r1];
        if (r0 == null) goto L7;
        r0.A00();
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        long r6 = this.A05.AFl(r10);
        if (r6 != r10) goto L11;
    L20:
        r8 = true;
    L21:
        AbstractC3336Ha.A04(r8);
        return r6;
    L11:
        if (r6 < this.A01) goto L21;
        long r4 = this.A00;
        if (r4 == Long.MIN_VALUE) goto L20;
        if (A06[0].charAt(28) != '9') goto L17;
        A06[2] = "Q";
        if (r6 > r4) goto L21;
    L17:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.WP
    public final long AFm(InterfaceC3317Gg[] r16, boolean[] r17, FB[] r18, boolean[] r19, long r20) {
        this.A04 = new WV[r18.length];
        FB[] r11 = new FB[r18.length];
        int r2 = 0;
    L3:
        FB r3 = null;
        if (r2 >= r18.length) goto L9;
        WV[] r1 = this.A04;
        WV r0 = (WV) r18[r2];
        r1[r2] = r0;
        if (r0 == null) goto L8;
        r3 = r0.A01;
    L8:
        r11[r2] = r3;
        r2 = r2 + 1;
        goto L3
    L9:
        long r7 = this.A05.AFm(r16, r17, r11, r19, r20);
        if (A03() == false) goto L38;
        long r4 = this.A01;
        if (r20 != r4) goto L38;
        if (A02(r4, r16) == false) goto L38;
        long r5 = r7;
    L16:
        this.A02 = r5;
        if (r7 != r20) goto L19;
    L24:
        boolean r6 = true;
    L25:
        AbstractC3336Ha.A04(r6);
        int r8 = 0;
    L27:
        if (r8 >= r18.length) goto L39;
        if (r11[r8] != null) goto L33;
        FB[] childStreams = this.A04;
        childStreams[r8] = null;
    L31:
        FB[] childStreams2 = this.A04;
        r18[r8] = childStreams2[r8];
        r8 = r8 + 1;
        goto L27
    L33:
        if (r18[r8] != null) goto L35;
    L36:
        this.A04[r8] = new WV(this, r11[r8]);
        goto L31
    L35:
        if (this.A04[r8].A01 == r11[r8]) goto L31;
    L39:
        return r7;
    L19:
        if (r7 < this.A01) goto L37;
        long enablePositionUs = this.A00;
        if (enablePositionUs == Long.MIN_VALUE) goto L24;
        if (r7 <= enablePositionUs) goto L24;
    L37:
        r6 = false;
    L38:
        r5 = -9223372036854775807L;
        goto L16
    }
}
