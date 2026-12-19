package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EE implements XV {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public EE(long r4, long r6, By r8) {
        this.A04 = r6;
        this.A01 = r8.A02;
        this.A00 = r8.A00;
        if (r4 != (-1)) goto L6;
        this.A02 = -1;
        this.A03 = -9223372036854775807L;
        return;
    L6:
        this.A02 = r4 - r6;
        this.A03 = A88(r4);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r14) {
        long r11 = this.A02;
        if (r11 == (-1)) goto L5;
        long r7 = (((long) this.A00) * r14) / 8000000;
        int r2 = this.A01;
        long r9 = IF.A0E((r7 / ((long) r2)) * ((long) r2), 0, r11 - ((long) r2));
        long r3 = this.A04 + r9;
        long r0 = A88(r3);
        C2 seekPoint = new C2(r0, r3);
        if (r0 >= r14) goto L11;
        long r4 = this.A02;
        int r8 = this.A01;
        if (r9 == (r4 - ((long) r8))) goto L11;
        long r5 = ((long) r8) + r3;
        return new C0(seekPoint, new C2(A88(r5), r5));
    L11:
        return new C0(seekPoint);
    L5:
        return new C0(new C2(0, this.A04));
    }

    @Override // com.facebook.ads.redexgen.X.XV
    public final long A88(long r5) {
        return ((Math.max(0, r5 - this.A04) * 1000000) * 8) / ((long) this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        if (this.A02 == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
