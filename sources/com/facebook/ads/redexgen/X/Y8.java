package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y8 implements InterfaceC3352Hq {
    public static byte[] A04;
    public static String[] A05;
    public Y5 A00;
    public InterfaceC3352Hq A01;
    public final C9Z A02;
    public final C3696Ve A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{-84, -44, -53, -45, -56, -49, -53, -60, 127, -47, -60, -51, -61, -60, -47, -60, -47, 127, -52, -60, -61, -56, -64, 127, -62, -53, -50, -62, -54, -46, 127, -60, -51, -64, -63, -53, -60, -61, -115};
    }

    static {
        A05 = new String[]{"Xobc5aSRFsnlTfq950Hm2L3uP2yqTx5R", "l", "qpzLH3olNTSgnmEJfqgMoILAygrv9Gvu", "rA2kHVtwjUdxF3LXQtoL786BdYvsVYLD", "0rBDFyThd5IBv1Jp4I3rS", "drj1vvUtkoX3RGiyI02l8il3i3aSfPCy", "cZlTLMFk7RrLemAAhuy1ARzIYrj9DMLk", "NSM"};
        A02();
    }

    public Y8(C9Z r2, InterfaceC3339Hd r3) {
        this.A02 = r2;
        this.A03 = new C3696Ve(r3);
    }

    private void A01() {
        long r1 = this.A01.A7k();
        this.A03.A02(r1);
        C31719x r2 = this.A01.A7h();
        if (r2.equals(this.A03.A7h()) == true) goto L6;
        this.A03.AGA(r2);
        this.A02.ACb(r2);
        return;
    }

    private boolean A03() {
        Y5 r0 = this.A00;
        if (r0 != null) goto L5;
    L14:
        return false;
    L5:
        if (r0.A91() == true) goto L14;
        boolean r3 = this.A00.A9C();
        if (A05[1].length() == 23) goto L16;
        A05[1] = "Da4vHoBMew1xMnwVwhw0NxQudcM";
        if (r3 == false) goto L11;
    L12:
        return true;
    L11:
        if (this.A00.A8a() == true) goto L14;
    L16:
        throw new RuntimeException();
    }

    public final long A04() {
        if (A03() == false) goto L11;
        A01();
        long r3 = this.A01.A7k();
        if (A05[7].length() == 18) goto L9;
        A05[7] = "L098bBK7xK";
        return r3;
    L9:
        throw new RuntimeException();
    L11:
        return this.A03.A7k();
    }

    public final void A05() {
        this.A03.A00();
    }

    public final void A06() {
        this.A03.A01();
    }

    public final void A07(long r2) {
        this.A03.A02(r2);
    }

    public final void A08(Y5 r2) {
        if (r2 != this.A00) goto L6;
        this.A01 = null;
        this.A00 = null;
        return;
    }

    public final void A09(Y5 r6) throws C31519c {
        InterfaceC3352Hq r3 = r6.A7N();
        if (r3 == null) goto L15;
        InterfaceC3352Hq r4 = this.A01;
        if (A05[0].charAt(12) != 'T') goto L7;
        String[] r2 = A05;
        r2[6] = "G6KpX7Ur5Z0x6RCw4xSrHpY3l6NonZ5O";
        r2[3] = "DkiI2Rz4cuYvxyrSRslfvXTI6PdAzLXl";
        if (r3 == r4) goto L16;
        if (r4 != null) goto L14;
        this.A01 = r3;
        this.A00 = r6;
        InterfaceC3352Hq rendererMediaClock = this.A03;
        r3.AGA(rendererMediaClock.A7h());
        A01();
        return;
    L14:
        throw C31519c.A02(new IllegalStateException(A00(0, 39, 31)));
    L16:
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x A7h() {
        InterfaceC3352Hq r0 = this.A01;
        if (r0 == null) goto L7;
        return r0.A7h();
    L7:
        return this.A03.A7h();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final long A7k() {
        if (A03() == false) goto L7;
        return this.A01.A7k();
    L7:
        return this.A03.A7k();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x AGA(C31719x r2) {
        InterfaceC3352Hq r0 = this.A01;
        if (r0 == null) goto L5;
        r2 = r0.AGA(r2);
    L5:
        this.A03.AGA(r2);
        this.A02.ACb(r2);
        return r2;
    }
}
