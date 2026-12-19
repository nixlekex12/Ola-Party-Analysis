package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FT extends AbstractC3883b5 {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[0].length() == 16) goto L11;
        A01[0] = "basKOcZiobbMvO07tra14WeVIAzrAzDF";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 105);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A04() {
        A00 = new byte[]{5, -8, 11, 0, 13, -4};
    }

    static {
        A01 = new String[]{"jMc", "F9KJU5nWCxEJfH1MtrJPQ98rlg2xhqhb", "7jNlYgKw34wypv3TsOCVRM97qni1IFkS", "W5gvHzH3tQhCbbf1Q7sr07NWbFeRHxz0", "QDsxhdyObZs2LD8uuSUlwesP8VUImdt4", "RqkZZA1TQwwc7Sj8gFRGBwQRvCLKOG1p", "3", "FXFS7BhAGvbRYPXLgdilxhgSLH2Ol13Z"};
        A04();
    }

    public FT(List<C1G> r1) {
        super(r1);
    }

    public static FT A02(JSONObject r2, C3780Yn r3) {
        FT r4 = new FT(AbstractC3883b5.A08(r2, r3, new C3879b1()));
        r4.A16(r2);
        r4.A0b(A03(0, 6, 46));
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0F() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.C1F
    public final int A0G() {
        return 0;
    }
}
