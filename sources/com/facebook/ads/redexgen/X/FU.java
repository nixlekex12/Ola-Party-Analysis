package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FU extends AbstractC3883b5 implements Serializable {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772011L;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{72, 79, 85, 68, 83, 82, 85, 72, 85, 72, 64, 77};
    }

    public FU(List<C1G> r1) {
        super(r1);
    }

    public static FU A02(JSONObject r2, C3780Yn r3) {
        FU r4 = new FU(AbstractC3883b5.A08(r2, r3, new C3880b2()));
        r4.A16(r2);
        r4.A0b(A03(0, 12, 67));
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
