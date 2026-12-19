package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T2 implements NS {
    public static byte[] A01;
    public final /* synthetic */ C3638Sx A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 6);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-36, -38, -52, -39, -58, -43, -56, -35, -48, -50, -56, -37, -48, -42, -43, -58, -48, -56, -55};
    }

    public T2(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACT(String r3) {
        C3638Sx.A0t(this.A00, false);
        C3638Sx.A0G(this.A00).setProgress(100);
        AbstractC3447Lo.A0N(C3638Sx.A0G(this.A00), 8);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACV(String r5) {
        C3638Sx.A0t(this.A00, true);
        AbstractC3447Lo.A0N(C3638Sx.A0G(this.A00), 0);
        C3638Sx.A0F(this.A00).setUrl(r5);
        if (C3638Sx.A0p(this.A00) == false) goto L5;
    L7:
        C3638Sx.A08(this.A00);
        return;
    L5:
        if (C3638Sx.A07(this.A00) <= 1) goto L7;
        C3638Sx.A0u(this.A00, true);
        C3638Sx.A0e(this.A00, A00(0, 19, 97));
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACn(int r2) {
        if (C3638Sx.A0o(this.A00) == false) goto L6;
        C3638Sx.A0G(this.A00).setProgress(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACq(String r2) {
        C3638Sx.A0F(this.A00).setTitle(r2);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACs() {
        this.A00.A09.AB0(14);
    }
}
