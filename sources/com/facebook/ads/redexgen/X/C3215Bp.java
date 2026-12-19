package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3215Bp extends W7 {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public final float A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final InterfaceC3326Gp A0A;
    public final InterfaceC3339Hd A0B;

    public C3215Bp(TrackGroup r4, int[] r5, InterfaceC3326Gp r6, long r7, long r9, long r11, float r13, float r14, long r15, InterfaceC3339Hd r17) {
        super(r4, r5);
        this.A0A = r6;
        this.A07 = r7 * 1000;
        this.A06 = r9 * 1000;
        this.A08 = 1000 * r11;
        this.A04 = r13;
        this.A05 = r14;
        this.A09 = r15;
        this.A0B = r17;
        this.A00 = 1.0f;
        this.A01 = 1;
        this.A03 = -9223372036854775807L;
        this.A02 = A00(Long.MIN_VALUE);
    }

    private int A00(long r8) {
        long r3 = (long) (this.A0A.A67() * this.A04);
        int r6 = 0;
        int r5 = 0;
    L4:
        if (r5 >= this.A03) goto L14;
        if (r8 == Long.MIN_VALUE) goto L10;
        if (A00(r5, r8) == false) goto L10;
    L13:
        r5 = r5 + 1;
    L10:
        if (Math.round(A76(r5).A04 * this.A00) <= r3) goto L11;
        r6 = r5;
        goto L13
    L11:
        return r5;
    L14:
        return r6;
    }

    @Override // com.facebook.ads.redexgen.X.W7, com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final void A5U() {
        this.A03 = -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final int A7v() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.W7, com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final void ACc(float r1) {
        this.A00 = r1;
    }
}
