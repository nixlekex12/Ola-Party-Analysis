package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3733Ws implements D6 {
    public static byte[] A03;
    public C4 A00;
    public IB A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{90, 75, 75, 87, 82, 88, 90, 79, 82, 84, 85, 20, 67, 22, 72, 88, 79, 94, 8, 14};
    }

    public C3733Ws() {
    }

    @Override // com.facebook.ads.redexgen.X.D6
    public final void A4R(C3361Hz r9) {
        if (this.A02 == false) goto L5;
    L8:
        int r5 = r9.A04();
        this.A00.AFR(r9, r5);
        this.A00.AFS(this.A01.A04(), 1, r5, 0, null);
        return;
    L5:
        if (this.A01.A05() != (-9223372036854775807L)) goto L7;
        return;
    L7:
        C4 r6 = this.A00;
        long r1 = this.A01.A05();
        r6.A5n(Format.A02(null, A00(0, 20, 99), r1));
        this.A02 = true;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.D6
    public final void A8q(IB r6, InterfaceC3220Bu r7, DC r8) {
        this.A01 = r6;
        r8.A05();
        C4 r4 = r7.AGi(r8.A03(), 4);
        this.A00 = r4;
        r4.A5n(Format.A0B(r8.A04(), A00(0, 20, 99), null, -1, null));
    }
}
