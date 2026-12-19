package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UH implements L8 {
    public static byte[] A01;
    public final /* synthetic */ UD A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{108, 120, 121, 98, 110, 97, 100, 110, 102};
    }

    public UH(UD r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        if (UD.A0f(this.A00) == false) goto L5;
        return;
    L5:
        if (UD.A0Y(this.A00) == true) goto L9;
        UD.A0T(this.A00, false, A00(0, 9, 108));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r1) {
    }
}
