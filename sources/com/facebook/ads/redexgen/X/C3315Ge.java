package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3315Ge {

    @Deprecated
    public final int A00;
    public final int A01;
    public final TrackGroupArray A02;
    public final int[] A03;
    public final int[] A04;
    public final TrackGroupArray[] A05;
    public final int[][][] A06;

    public C3315Ge(int[] r2, TrackGroupArray[] r3, int[] r4, int[][][] r5, TrackGroupArray r6) {
        this.A04 = r2;
        this.A05 = r3;
        this.A06 = r5;
        this.A03 = r4;
        this.A02 = r6;
        int r0 = r2.length;
        this.A01 = r0;
        this.A00 = r0;
    }

    public final int A00() {
        return this.A01;
    }

    public final int A01(int r2) {
        return this.A04[r2];
    }

    public final TrackGroupArray A02(int r2) {
        return this.A05[r2];
    }
}
