package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TB extends RD {
    public static byte[] A01;
    public final /* synthetic */ PQ A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 51);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{90, 81, 88, 80, 87, 92, 93, 102, 88, 93, 102, 80, 87, 93, 92, 65};
    }

    public TB(PQ r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (this.A00.A08.A07() == true) goto L13;
        this.A00.A08.A05();
        if (TextUtils.isEmpty(this.A00.A05.A12()) == true) goto L14;
        Map<String, String> r4 = new C3493Ni().A03(this.A00.A0B).A02(this.A00.A08).A04(this.A00.A05.A0O()).A05();
        r4.put(A00(0, 16, 10), A00(0, 0, 11) + PQ.A00(this.A00));
        this.A00.A07.A9g(this.A00.A05.A12(), r4);
        C1U.A07(this.A00.A05.A0y(), this.A00.A06);
        this.A00.A06.A0E().A2k();
        if (PQ.A01(this.A00) == true) goto L10;
        C2O.A00(this.A00.A05.A0N());
    L10:
        if (PQ.A02(this.A00) == true) goto L15;
        this.A00.A09.A43(this.A00.A0A.A7B());
        return;
    L15:
        return;
    L14:
        return;
    }
}
