package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31589j implements Comparable<C31589j> {
    public int A00;
    public long A01;
    public Object A02;
    public final A8 A03;

    public C31589j(A8 r1) {
        this.A03 = r1;
    }

    private final int A00(C31589j r6) {
        Object r4 = this.A02;
        if (r4 != null) goto L13;
        boolean r1 = true;
    L6:
        if (r6.A02 != null) goto L12;
        boolean r0 = true;
    L8:
        if (r1 == r0) goto L14;
        if (r4 == null) goto L21;
        return -1;
    L21:
        return 1;
    L14:
        if (r4 != null) goto L16;
        return 0;
    L16:
        int r2 = this.A00 - r6.A00;
        if (r2 == 0) goto L19;
        return r2;
    L19:
        int comparePeriodIndex = IF.A07(this.A01, r6.A01);
        return comparePeriodIndex;
    L12:
        r0 = false;
        goto L8
    L13:
        r1 = false;
        goto L6
    }

    public final void A01(int r1, long r2, Object r4) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = r4;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C31589j r2) {
        return A00(r2);
    }
}
