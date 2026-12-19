package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WN extends AH {
    public static final Object A09 = null;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Object A06;
    public final boolean A07;
    public final boolean A08;

    static {
        A09 = new Object();
    }

    public WN(long r1, long r3, long r5, long r7, long r9, long r11, boolean r13, boolean r14, Object r15) {
        this.A01 = r1;
        this.A05 = r3;
        this.A00 = r5;
        this.A03 = r7;
        this.A04 = r9;
        this.A02 = r11;
        this.A08 = r13;
        this.A07 = r14;
        this.A06 = r15;
    }

    public WN(long r17, long r19, long r21, long r23, boolean r25, boolean r26, Object r27) {
        this(-9223372036854775807L, -9223372036854775807L, r17, r19, r21, r23, r25, r26, r27);
    }

    public WN(long r13, boolean r15, boolean r16, Object r17) {
        this(r13, r13, 0, 0, r15, r16, r17);
    }

    @Override // com.facebook.ads.redexgen.X.AH
    public final int A00() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.AH
    public final int A01() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.AH
    public final int A04(Object r2) {
        if (A09.equals(r2) == false) goto L6;
        return 0;
    L6:
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.AH
    public final AF A0A(int r10, AF r11, boolean r12) {
        AbstractC3336Ha.A00(r10, 0, 1);
        if (r12 == false) goto L7;
        Object uid = A09;
    L6:
        return r11.A0B(null, uid, 0, this.A00, -this.A04);
    L7:
        uid = null;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.AH
    public final AG A0D(int r22, AG r23, boolean r24, long r25) {
        AbstractC3336Ha.A00(r22, 0, 1);
        if (r24 == false) goto L17;
        Object r6 = this.A06;
    L5:
        long r13 = this.A02;
        boolean r12 = this.A07;
        if (r12 == false) goto L13;
        if (r25 == 0) goto L13;
        long windowDefaultStartPositionUs = this.A03;
        if (windowDefaultStartPositionUs != (-9223372036854775807L)) goto L14;
        r13 = -9223372036854775807L;
        goto L13
    L14:
        r13 = r13 + r25;
        if (r13 <= windowDefaultStartPositionUs) goto L13;
        r13 = -9223372036854775807L;
    L13:
        return r23.A04(r6, this.A01, this.A05, this.A08, r12, r13, this.A03, 0, 0, this.A04);
    L17:
        r6 = null;
        goto L5
    }
}
