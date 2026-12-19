package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T0 extends KT {
    public static byte[] A01;
    public final /* synthetic */ C3638Sx A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{35, 54, 49, 50, 60, -19, 68, 46, 64, -19, 59, 50, 67, 50, Utf8.REPLACEMENT_BYTE, -19, 61, Utf8.REPLACEMENT_BYTE, 50, 61, 46, Utf8.REPLACEMENT_BYTE, 50, 49};
    }

    public T0(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (C3638Sx.A0q(this.A00) == true) goto L6;
        C3638Sx.A0J(this.A00).ADX(A00(0, 24, 79));
        return;
    }
}
