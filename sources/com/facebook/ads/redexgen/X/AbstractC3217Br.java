package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3217Br extends AbstractC3757Xq implements InterfaceC3300Fo {
    public long A00;
    public InterfaceC3300Fo A01;

    public abstract void A08();

    public AbstractC3217Br() {
    }

    @Override // com.facebook.ads.redexgen.X.B7
    public final void A07() {
        super.A07();
        this.A01 = null;
    }

    public final void A09(long r4, InterfaceC3300Fo r6, long r7) {
        this.A01 = r4;
        this.A01 = r6;
        if (r7 != Long.MAX_VALUE) goto L5;
        r7 = this.A01;
    L5:
        this.A00 = r7;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r4) {
        return this.A01.A6Z(r4 - this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r5) {
        return this.A01.A70(r5) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return this.A01.A71();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r4) {
        return this.A01.A7T(r4 - this.A00);
    }
}
