package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VC extends AbstractC29450q {
    public static byte[] A01;
    public final /* synthetic */ V2 A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 109);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{23, 42, 61, 50, Utf8.REPLACEMENT_BYTE, 46, -23, 42, 45, 60, -23, 54, 42, 55, 42, 48, 46, 59, -23, 61, 49, 46, 50, 59, -23, 56, 64, 55, -23, 50, 54, 57, 59, 46, 60, 60, 50, 56, 55, 60, -9};
    }

    public VC(V2 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0B(C3898bK r2) {
        this.A00.A1T(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0C() {
        if (V2.A0N(this.A00) == null) goto L6;
        V2.A0N(this.A00).AAc();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0F(InterfaceC29440p r2) {
        if (V2.A0H(this.A00) == null) goto L6;
        V2.A0H(this.A00).A0J();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0G(C3386Jb r6) {
        this.A00.A11().A0E().A2m(C3438Lf.A01(V2.A04(this.A00)), r6.A03().getErrorCode(), r6.A04());
        if (V2.A0N(this.A00) == null) goto L6;
        V2.A0N(this.A00).ABR(r6);
        return;
    }
}
