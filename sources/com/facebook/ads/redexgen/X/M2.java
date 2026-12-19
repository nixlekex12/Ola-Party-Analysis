package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M2 {
    public static M2 A02;
    public final UY A00;
    public final M4 A01;

    public M2(C3780Yn r2, Executor r3, C8S r4) {
        this.A01 = new M4(r2);
        this.A00 = new UY(r3, r4, r2);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C3780Yn r1, Executor r2, C8S r3) {
        if (C3369Ih.A1C(r1) == true) goto L5;
        return;
    L5:
        M2 r0 = A02;
        if (r0 != null) goto L9;
        M2 r4 = new M2(r1, r2, r3);
        A02 = r4;
        r4.A00();
        return;
    L9:
        r0.A02(r3);
    }

    private void A02(C8S r2) {
        UY.A08(this.A00, r2);
    }
}
