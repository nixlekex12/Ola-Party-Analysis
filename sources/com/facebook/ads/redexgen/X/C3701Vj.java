package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3701Vj implements InterfaceC3330Gt {
    public static byte[] A06;
    public final int A00;
    public final InterfaceC3328Gr A01;
    public final InterfaceC3330Gt A02;
    public final InterfaceC3330Gt A03;
    public final HK A04;
    public final HM A05;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A06 = new byte[]{106, 123, 108, 104, 125, 108, 77, 104, 125, 104, 90, 96, 103, 98};
    }

    public C3701Vj(HK r1, InterfaceC3330Gt r2, InterfaceC3330Gt r3, InterfaceC3328Gr r4, int r5, HM r6) {
        this.A04 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
        this.A05 = r6;
    }

    private final C3702Vk A00() {
        HK r2 = this.A04;
        InterfaceC3331Gu r3 = this.A03.A4X();
        InterfaceC3331Gu r4 = this.A02.A4X();
        if (0 == 0) goto L7;
        throw new NullPointerException(A01(0, 14, 37));
    L7:
        return new C3702Vk(r2, r3, r4, null, this.A00, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3330Gt
    public final /* bridge */ /* synthetic */ InterfaceC3331Gu A4X() {
        return A00();
    }
}
