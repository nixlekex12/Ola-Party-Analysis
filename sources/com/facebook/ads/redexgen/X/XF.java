package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XF implements InterfaceC3218Bs {
    public static byte[] A03;
    public static final InterfaceC3221Bv A04 = null;
    public InterfaceC3220Bu A00;
    public AbstractC3237Co A01;
    public boolean A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 37);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{108, -121, -113, -110, -117, -118, 70, -102, -107, 70, -118, -117, -102, -117, -104, -109, -113, -108, -117, 70, -120, -113, -102, -103, -102, -104, -117, -121, -109, 70, -102, -97, -106, -117};
    }

    static {
        A02();
        A04 = new XG();
    }

    public XF() {
    }

    public static C3361Hz A00(C3361Hz r1) {
        r1.A0Y(0);
        return r1;
    }

    private boolean A03(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        C3233Ck r2 = new C3233Ck();
        if (r2.A03(r6, true) == true) goto L5;
    L6:
        return false;
    L5:
        if ((r2.A04 & 2) != 2) goto L6;
        int length = Math.min(r2.A00, 8);
        C3361Hz r1 = new C3361Hz(length);
        r6.ADv(r1.A00, 0, length);
        if (XH.A04(A00(r1)) == false) goto L12;
        this.A01 = new XH();
    L10:
        return true;
    L12:
        if (XC.A06(A00(r1)) == false) goto L15;
        this.A01 = new XC();
        goto L10
    L15:
        if (XE.A04(A00(r1)) == false) goto L17;
        this.A01 = new XE();
        goto L10
    L17:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r5, C3223Bz r6) throws IOException, InterruptedException {
        if (this.A01 != null) goto L8;
        if (A03(r5) == false) goto L13;
        r5.AFM();
        goto L8
    L13:
        throw new C31699v(A01(0, 34, 1));
    L8:
        if (this.A02 == true) goto L11;
        C4 r2 = this.A00.AGi(0, 1);
        this.A00.A5Y();
        this.A01.A06(this.A00, r2);
        this.A02 = true;
    L11:
        return this.A01.A02(r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r2, long r4) {
        AbstractC3237Co r0 = this.A01;
        if (r0 == null) goto L6;
        r0.A05(r2, r4);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return A03(r2);
    L4:
        return false;
    }
}
