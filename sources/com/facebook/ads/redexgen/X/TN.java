package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TN implements P2 {
    public static byte[] A01;
    public final /* synthetic */ B3 A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 23);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-49, -53, -64, -40};
    }

    public TN(B3 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.P2
    public final void ADY(String r4, JSONObject r5) {
        if (r4.equals(A00(0, 4, 72)) == false) goto L7;
        this.A00.AGY();
        if (C3369Ih.A1W(B3.A02(this.A00)) == false) goto L7;
        B3.A02(this.A00).A0A().ABG();
    L7:
        B3.A09(this.A00).A0h(r4, r5);
    }
}
