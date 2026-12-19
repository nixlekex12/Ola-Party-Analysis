package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3227Ce {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final Format A07;
    public final long[] A08;
    public final long[] A09;
    public final C3228Cf[] A0A;

    public C3227Ce(int r1, int r2, long r3, long r5, long r7, Format r9, int r10, C3228Cf[] r11, int r12, long[] r13, long[] r14) {
        this.A00 = r1;
        this.A03 = r2;
        this.A06 = r3;
        this.A05 = r5;
        this.A04 = r7;
        this.A07 = r9;
        this.A02 = r10;
        this.A0A = r11;
        this.A01 = r12;
        this.A08 = r13;
        this.A09 = r14;
    }

    public final C3228Cf A00(int r2) {
        C3228Cf[] r0 = this.A0A;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0[r2];
    }
}
