package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9D {
    public final int A00;
    public final C9A A01;

    public C9D(int r1, C9A r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final AnonymousClass91 A02(int r7, byte[] r8, int r9, int[] r10, int r11) throws IOException {
        return this.A01.A06(r7, r8, r9, r10, r11);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] r2) throws IOException {
        return this.A01.A09(r2);
    }
}
