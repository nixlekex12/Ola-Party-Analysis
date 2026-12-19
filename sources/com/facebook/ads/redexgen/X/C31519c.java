package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31519c extends Exception {
    public final int A00;
    public final int A01;

    public C31519c(int r1, String r2, Throwable r3, int r4) {
        super(r2, r3);
        this.A01 = r1;
        this.A00 = r4;
    }

    public static C31519c A00(IOException r4) {
        return new C31519c(0, null, r4, -1);
    }

    public static C31519c A01(Exception r3, int r4) {
        return new C31519c(1, null, r3, r4);
    }

    public static C31519c A02(RuntimeException r4) {
        return new C31519c(2, null, r4, -1);
    }
}
