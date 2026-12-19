package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3727Wm implements InterfaceC3218Bs {
    public static byte[] A05;
    public static String[] A06;
    public static final InterfaceC3221Bv A07 = null;
    public int A00;
    public int A01;
    public InterfaceC3220Bu A02;
    public C4 A03;
    public C3726Wl A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{53, 78, 83, 85, 80, 80, 79, 82, 84, 69, 68, 0, 79, 82, 0, 85, 78, 82, 69, 67, 79, 71, 78, 73, 90, 69, 68, 0, 87, 65, 86, 0, 72, 69, 65, 68, 69, 82, 14, 52, 72, 55, 60, 66, 2, 69, 52, 74};
    }

    static {
        A06 = new String[]{"4UYaWsXN1cGpTlRGsO1EVWVYv3mJMVWU", "hbK8JAe0mxfaYRX1PJWZwY", "A0tXjRJ", "osk77A0r9", "0YYQ7Ec", "0ahCLR5uyRlwKx93emwBc8GJDT750HRT", "YIO", "F1mMZvBQ8EiEftVGCLgPL0zcj9avMacR"};
        A01();
        A07 = new C3728Wn();
    }

    public C3727Wm() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r3) {
        this.A02 = r3;
        this.A03 = r3.AGi(0, 1);
        this.A04 = null;
        r3.A5Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r19, C3223Bz r20) throws IOException, InterruptedException {
        if (this.A04 != null) goto L7;
        C3726Wl r5 = DF.A00(r19);
        this.A04 = r5;
        if (r5 == null) goto L24;
        this.A03.A5n(Format.A06(null, A00(39, 9, 113), null, r5.A00(), 32768, this.A04.A03(), this.A04.A04(), this.A04.A02(), null, null, 0, null));
        this.A00 = this.A04.A01();
        goto L7
    L24:
        throw new C31699v(A00(0, 39, 126));
    L7:
        C3726Wl r6 = this.A04;
        if (A06[0].charAt(24) != 'v') goto L10;
        String[] r4 = A06;
        r4[6] = "XBd";
        r4[3] = "hS3DTCCH9";
        if (r6.A07() == true) goto L14;
        DF.A03(r19, this.A04);
        this.A02.AFi(this.A04);
    L14:
        int r7 = this.A03.AFQ(r19, 32768 - this.A01, true);
        if (r7 == (-1)) goto L17;
        this.A01 += r7;
    L17:
        int r8 = this.A01 / this.A00;
        if (r8 <= 0) goto L20;
        long r9 = this.A04.A05(r19.A7i() - ((long) this.A01));
        int r12 = this.A00 * r8;
        int r13 = this.A01 - r12;
        this.A01 = r13;
        this.A03.AFS(r9, 1, r12, r13, null);
    L20:
        if (r7 != (-1)) goto L22;
        return -1;
    L22:
        return 0;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r2, long r4) {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        if (DF.A00(r2) == null) goto L6;
        return true;
    L6:
        return false;
    }
}
