package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AX extends AbstractC3557Pu {
    public static byte[] A01;
    public final /* synthetic */ P3 A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 77);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{20, 32, 30, 33, 29, 22, 37, 22, 21};
    }

    public AX(P3 r1) {
        this.A00 = r1;
    }

    private final void A02(C9H r6) {
        P3.A0E(this.A00);
        P2 r4 = P3.A00(this.A00);
        P3 r1 = this.A00;
        JSONObject r3 = P3.A06(r1, P3.A01(r1).getDuration());
        r4.ADY(A00(0, 9, 100), r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A02((C9H) r1);
    }
}
