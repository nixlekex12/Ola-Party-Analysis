package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31669s {
    public static byte[] A0F;
    public long A00;
    public C31669s A01;
    public C31679t A02;
    public TrackGroupArray A03;
    public C3321Gk A04;
    public boolean A05;
    public boolean A06;
    public C3321Gk A07;
    public final WP A08;
    public final Object A09;
    public final FB[] A0A;
    public final boolean[] A0B;
    public final InterfaceC3278Eq A0C;
    public final AbstractC3320Gj A0D;
    public final AA[] A0E;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 30);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0F = new byte[]{79, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102, 74, 109, 110, 102, 103, 112, 81, 100, 115, 104, 110, 101, 33, 115, 100, 109, 100, 96, 114, 100, 33, 103, 96, 104, 109, 100, 101, 47};
    }

    public C31669s(AA[] r15, long r16, AbstractC3320Gj r18, InterfaceC3323Gm r19, InterfaceC3278Eq r20, Object r21, C31679t r22) {
        this.A0E = r15;
        this.A00 = r16 - r22.A03;
        this.A0D = r18;
        this.A0C = r20;
        this.A09 = AbstractC3336Ha.A01(r21);
        this.A02 = r22;
        this.A0A = new FB[r15.length];
        this.A0B = new boolean[r15.length];
        WP r8 = r20.A4k(r22.A04, r19);
        if (r22.A02 == Long.MIN_VALUE) goto L5;
        r8 = new CI(r8, true, 0, r22.A02);
    L5:
        this.A08 = r8;
    }

    private void A02(C3321Gk r4) {
        int r2 = 0;
    L3:
        int i = r4.A00;
        if (r2 >= i) goto L10;
        boolean rendererEnabled = r4.A00(r2);
        InterfaceC3317Gg r0 = r4.A01.A00(r2);
        if (rendererEnabled == false) goto L9;
        if (r0 == null) goto L9;
        r0.A5U();
    L9:
        r2 = r2 + 1;
        goto L3
    }

    private void A03(C3321Gk r2) {
        C3321Gk r0 = this.A07;
        this.A07 = r2;
        if (r2 == null) goto L6;
        A02(r2);
        return;
    }

    private void A04(FB[] r4) {
        int r2 = 0;
    L3:
        AA[] r1 = this.A0E;
        int i = r1.length;
        if (r2 >= i) goto L11;
        if (r1[r2].A8C() != 5) goto L10;
        if (this.A04.A00(r2) == false) goto L10;
        r4[r2] = new WU();
    L10:
        r2 = r2 + 1;
        goto L3
    }

    private void A05(FB[] r4) {
        int r2 = 0;
    L3:
        AA[] r1 = this.A0E;
        int i = r1.length;
        if (r2 >= i) goto L9;
        if (r1[r2].A8C() != 5) goto L8;
        r4[r2] = null;
    L8:
        r2 = r2 + 1;
        goto L3
    }

    public final long A06() {
        if (this.A06 == true) goto L7;
        return 0;
    L7:
        return this.A08.A7U();
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long r3) {
        return r3 - A07();
    }

    public final long A09(long r3) {
        return A07() + r3;
    }

    public final long A0A(long r3, boolean r5) {
        return A0B(r3, r5, new boolean[this.A0E.length]);
    }

    public final long A0B(long r12, boolean r14, boolean[] r15) {
        int r4 = 0;
    L3:
        int i = this.A04.A00;
        boolean r1 = false;
        if (r4 >= i) goto L11;
        boolean[] r3 = this.A0B;
        if (r14 == true) goto L10;
        if (this.A04.A02(this.A07, r4) == false) goto L10;
        r1 = true;
    L10:
        r3[r4] = r1;
        r4 = r4 + 1;
        goto L3
    L11:
        A05(this.A0A);
        A03(this.A04);
        C3318Gh r5 = this.A04.A01;
        long r6 = this.A08.AFm(r5.A01(), this.A0B, this.A0A, r15, r12);
        A04(this.A0A);
        this.A05 = false;
        int r7 = 0;
    L12:
        FB[] r2 = this.A0A;
        if (r7 >= r2.length) goto L25;
        if (r2[r7] == null) goto L21;
        AbstractC3336Ha.A04(this.A04.A00(r7));
        int i2 = this.A0E[r7].A8C();
        if (i2 == 5) goto L19;
        this.A05 = true;
    L19:
        r7 = r7 + 1;
        goto L12
    L21:
        if (r5.A00(r7) != null) goto L24;
        boolean r0 = true;
    L23:
        AbstractC3336Ha.A04(r0);
        goto L19
    L24:
        r0 = false;
        goto L23
    L25:
        return r6;
    }

    public final long A0C(boolean r6) {
        if (this.A06 == false) goto L5;
        long r3 = this.A08.A6D();
        if (r3 != Long.MIN_VALUE) goto L11;
        if (r6 == true) goto L10;
        return r3;
    L10:
        return this.A02.A01;
    L11:
        return r3;
    L5:
        return this.A02.A03;
    }

    public final void A0D() {
        A03(null);
    L7:
        e = move-exception;
        Log.e(A00(0, 17, 28), A00(17, 22, 31), e);
        return;
    L4:
        if (this.A02.A02 == Long.MIN_VALUE) goto L6;
        this.A0C.AEa(((CI) this.A08).A05);     // Catch: RuntimeException -> L7
    L10:
        return;
    L6:
        this.A0C.AEa(this.A08);     // Catch: RuntimeException -> L7
        goto L10
    }

    public final void A0E(float r7) throws C31519c {
        this.A06 = true;
        this.A03 = this.A08.A8B();
        A0I(r7);
        long r2 = A0A(this.A02.A03, false);
        long r4 = this.A00;
        long newStartPositionUs = this.A02.A03;
        this.A00 = r4 + (newStartPositionUs - r2);
        this.A02 = this.A02.A01(r2);
    }

    public final void A0F(long r4) {
        long r1 = A08(r4);
        this.A08.A4T(r1);
    }

    public final void A0G(long r4) {
        if (this.A06 == false) goto L6;
        this.A08.AER(A08(r4));
        return;
    }

    public final boolean A0H() {
        if (this.A06 == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A05 == true) goto L7;
    L8:
        return true;
    L7:
        if (this.A08.A6D() != Long.MIN_VALUE) goto L10;
        goto L8
    }

    public final boolean A0I(float r5) throws C31519c {
        C3321Gk r1 = this.A0D.A0T(this.A0E, this.A03);
        C3321Gk selectorResult = this.A07;
        int r3 = 0;
        if (r1.A01(selectorResult) == false) goto L5;
        return false;
    L5:
        this.A04 = r1;
        InterfaceC3317Gg[] r2 = r1.A01.A01();
        int r4 = r2.length;
    L6:
        if (r3 >= r4) goto L11;
        InterfaceC3317Gg r0 = r2[r3];
        if (r0 == null) goto L10;
        r0.ACc(r5);
    L10:
        r3 = r3 + 1;
        goto L6
    L11:
        return true;
    }
}
