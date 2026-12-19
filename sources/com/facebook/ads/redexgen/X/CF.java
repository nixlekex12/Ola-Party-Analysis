package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CF {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05;

    public CF() {
        this.A05 = new byte[10];
    }

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(InterfaceC3219Bt r4, int r5, int r6) throws IOException, InterruptedException {
        if (this.A04 == true) goto L9;
        r4.ADv(this.A05, 0, 10);
        r4.AFM();
        if (AQ.A06(this.A05) != (-1)) goto L7;
        return;
    L7:
        this.A04 = true;
        this.A02 = 0;
    L9:
        if (this.A02 != 0) goto L11;
        this.A00 = r5;
        this.A01 = 0;
    L11:
        this.A01 += r6;
    }

    public final void A02(CE r8) {
        if (this.A04 == true) goto L5;
        return;
    L5:
        if (this.A02 <= 0) goto L9;
        r8.A0W.AFS(this.A03, this.A00, this.A01, 0, r8.A0V);
        this.A02 = 0;
        return;
    }

    public final void A03(CE r8, long r9) {
        if (this.A04 == true) goto L5;
        return;
    L5:
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        if (r0 != 0) goto L9;
        this.A03 = r9;
    L9:
        if (r1 >= 16) goto L11;
        return;
    L11:
        r8.A0W.AFS(this.A03, this.A00, this.A01, 0, r8.A0V);
        this.A02 = 0;
    }
}
