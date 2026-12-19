package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XT extends CJ {
    public static byte[] A03;
    public final long A00;
    public final List<XT> A01;
    public final List<XS> A02;

    static {
        A05();
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A03 = new byte[]{12, 79, 67, 66, 88, 77, 69, 66, 73, 94, 95, 22, 12, 79, 3, 10, 14, 25, 10, 28, 85, 79};
    }

    public XT(int r2, long r3) {
        super(r2);
        this.A00 = r3;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final XT A06(int r5) {
        int r3 = this.A01.size();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        XT r1 = this.A01.get(r2);
        int childrenSize = r1.A00;
        if (childrenSize == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public final XS A07(int r5) {
        int r3 = this.A02.size();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        XS r1 = this.A02.get(r2);
        int childrenSize = r1.A00;
        if (childrenSize == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public final void A08(XT r2) {
        this.A01.add(r2);
    }

    public final void A09(XS r2) {
        this.A02.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.CJ
    public final String toString() {
        return CJ.A02(this.A00) + A04(13, 9, 69) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 6) + Arrays.toString(this.A01.toArray());
    }
}
