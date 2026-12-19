package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WS implements FB {
    public final int A00;
    public final /* synthetic */ CD A01;

    public WS(CD r1, int r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    public static /* synthetic */ int A00(WS r0) {
        return r0.A00;
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final boolean A9C() {
        return this.A01.A0S(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final void AAM() throws IOException {
        this.A01.A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final int AEK(C31639p r3, C3758Xr r4, boolean r5) {
        return this.A01.A0P(this.A00, r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final int AGO(long r3) {
        return this.A01.A0O(this.A00, r3);
    }
}
