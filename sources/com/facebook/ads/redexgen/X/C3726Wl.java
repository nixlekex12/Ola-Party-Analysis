package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3726Wl implements C1 {
    public long A00;
    public long A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;

    public C3726Wl(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.A06 = r1;
        this.A07 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A03 = r5;
        this.A05 = r6;
    }

    public final int A00() {
        return (this.A07 * this.A03) * this.A06;
    }

    public final int A01() {
        return this.A04;
    }

    public final int A02() {
        return this.A05;
    }

    public final int A03() {
        return this.A06;
    }

    public final int A04() {
        return this.A07;
    }

    public final long A05(long r5) {
        long positionOffset = Math.max(0, r5 - this.A01);
        long r2 = 1000000 * positionOffset;
        long positionOffset2 = this.A02;
        return r2 / positionOffset2;
    }

    public final void A06(long r1, long r3) {
        this.A01 = r1;
        this.A00 = r3;
    }

    public final boolean A07() {
        if (this.A01 != 0) goto L5;
    L8:
        return false;
    L5:
        if (this.A00 == 0) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        long r2 = 1000000 * (this.A00 / ((long) this.A04));
        long numFrames = this.A07;
        return r2 / numFrames;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r12) {
        long r3 = (((long) this.A02) * r12) / 1000000;
        int r2 = this.A04;
        long positionOffset = r2;
        long r4 = r3 / positionOffset;
        long positionOffset2 = r2;
        long r9 = IF.A0E(r4 * positionOffset2, 0, this.A00 - ((long) r2));
        long r1 = this.A01 + r9;
        long r5 = A05(r1);
        C2 seekPoint = new C2(r5, r1);
        if (r5 >= r12) goto L7;
        long r7 = this.A00;
        int r6 = this.A04;
        if (r9 == (r7 - ((long) r6))) goto L7;
        long seekTimeUs = ((long) r6) + r1;
        long seekPosition = A05(seekTimeUs);
        return new C0(seekPoint, new C2(seekPosition, seekTimeUs));
    L7:
        return new C0(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }
}
