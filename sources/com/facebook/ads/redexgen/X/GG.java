package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GG extends AbstractC3926bm {
    public static byte[] A01;
    public static String[] A02;
    public final long A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A02;
        if (r2[1].charAt(11) == r2[7].charAt(11)) goto L11;
        A02[2] = "gnOcZLWDvxdPQhFZXDuJbQjlKnJrGFNK";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 84);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{-71, -51, -28, -116, -33, -43, -26, -47, -116, -39, -31, -33, -32, -116, -50, -47, -116, -36, -37, -33, -43, -32, -43, -30, -47, -116, -38, -31, -39, -50, -47, -34, -115};
    }

    static {
        A02 = new String[]{"rUhg5nWIULCK5t0gW05eAQLFFSPSWMvZ", "IWlot4Qxgt9kC5cL8sfJp7UuHzQVcIMi", "pyGO9NZUXO3VfNbPYY8A9lbBjy3aVFuI", "BR2eyutWjUUloqp0GJ1CKmWpDC9ci7iC", "R8", "7OIMX1dy42ob61A4JIfUI17XWGQLX3ws", "f7SraaJMsc9s0A0ZVYKOMxYCK6pogew2", "N778iUAZTctb3pJ5Cpi07oq2oMO9GnTO"};
        A01();
    }

    public GG(long r4) {
        if (r4 <= 0) goto L7;
        this.A00 = r4;
        return;
    L7:
        throw new IllegalArgumentException(A00(0, 33, 24));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3926bm
    public final boolean A08(File r4, long r5, int r7) {
        if (r5 > this.A00) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3926bm, com.facebook.ads.redexgen.X.C0B
    public final /* bridge */ /* synthetic */ void AGh(File r1) throws IOException {
        super.AGh(r1);
    }
}
