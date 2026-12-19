package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3292Fe extends AbstractC3913bZ {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {14, 41, 49, 52, 45, 44, -24, 60, 55, -24, 55, 56, 45, 54, -24, 52, 49, 54, 51, -24, 61, 58, 52, 2, -24, -14, -17, -12, -15};
        if (A03[0].length() == 23) goto L7;
        String[] r2 = A03;
        r2[3] = "z2LBMWL3UZ6mgEOfq1wT6wdWGhdUBaxY";
        r2[2] = "LNV6u0tAGiEAXpu6l5ZCQkq7c5KJBKxy";
        A02 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"EO73VH", "Qgz5bq7vpM6wgaeZrwJ0N", "K0RixItTLV229tIQ9volfY9Fr2yfBG4Z", "0XJd0xzB9RaoqzSBbOWrwbmO5Qd7B1Hm", "", "cDFQfUnzrKwrnb1BC8KnyL9IHyRAK9fC", "Q7Q0M0vYffDRrtcuJmKxnq", "hygqtGcON2Cep"};
        A01();
        A04 = C3292Fe.class.getSimpleName();
    }

    public C3292Fe(C3780Yn r7, J2 r8, String r9, Uri r10, Map<String, String> mExtraData, C29430o r12, boolean r13) {
        super(r7, r8, r9, r12, r13);
        this.A00 = r10;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3913bZ
    public final EnumC29360g A0D() {
        EnumC29360g r2 = EnumC29360g.A08;
        if (this.A02 == false) goto L6;
        r2 = A0G();
    L6:
        if (AbstractC3447Lo.A0e(this.A00, r2, this.A01) == true) goto L8;
        A0E(this.A01, r2);
    L8:
        return r2;
    }

    public final EnumC29360g A0G() {
        if (A0F(this.A00) == false) goto L9;
        EnumC29360g actionOutcome = EnumC29360g.A09;
        return actionOutcome;
    L9:
        EnumC29360g actionOutcome2 = C3428Kv.A05(new C3428Kv(), this.A00, AbstractC3431Ky.A00(this.A00.getQueryParameter(A00(25, 4, 35))), this.A02, this.A01);     // Catch: Exception -> L7
        return actionOutcome2;
    L7:
        String r0 = A00(0, 25, 101) + this.A00.toString();
        EnumC29360g actionOutcome3 = EnumC29360g.A03;
        return actionOutcome3;
    }
}
