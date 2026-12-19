package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DE {
    public final int A00;
    public final long A01;

    public DE(int r1, long r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public static DE A00(InterfaceC3219Bt r3, C3361Hz r4) throws IOException, InterruptedException {
        r3.ADv(r4.A00, 0, 8);
        r4.A0Y(0);
        int r5 = r4.A08();
        long size = r4.A0K();
        return new DE(r5, size);
    }
}
