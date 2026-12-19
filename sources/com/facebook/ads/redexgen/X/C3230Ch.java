package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3230Ch {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C3227Ce A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public C3230Ch(C3227Ce r4, long[] r5, int[] r6, int r7, long[] r8, int[] r9, long r10) {
        boolean r2 = true;
        if (r6.length != r8.length) goto L14;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r5.length != r8.length) goto L13;
        boolean r1 = true;
    L8:
        AbstractC3336Ha.A03(r1);
        if (r9.length != r8.length) goto L12;
    L10:
        AbstractC3336Ha.A03(r2);
        this.A03 = r4;
        this.A06 = r5;
        this.A05 = r6;
        this.A00 = r7;
        this.A07 = r8;
        this.A04 = r9;
        this.A02 = r10;
        this.A01 = r5.length;
        return;
    L12:
        r2 = false;
        goto L10
    L13:
        r1 = false;
        goto L8
    L14:
        r0 = false;
        goto L5
    }

    public final int A00(long r4) {
        int i = IF.A0B(this.A07, r4, true, false);
    L3:
        if (i < 0) goto L8;
        int startIndex = this.A04[i];
        if ((startIndex & 1) != 0) goto L6;
        i = i - 1;
        goto L3
    L6:
        return i;
    L8:
        return -1;
    }

    public final int A01(long r4) {
        int i = IF.A0A(this.A07, r4, true, false);
    L3:
        int startIndex = this.A07.length;
        if (i >= startIndex) goto L9;
        int startIndex2 = this.A04[i];
        if ((startIndex2 & 1) != 0) goto L7;
        i = i + 1;
        goto L3
    L7:
        return i;
    L9:
        return -1;
    }
}
