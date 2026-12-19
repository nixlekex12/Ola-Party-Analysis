package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X7 implements InterfaceC3218Bs {
    public static byte[] A04;
    public static String[] A05;
    public static final InterfaceC3221Bv A06 = null;
    public static final int A07 = 0;
    public boolean A00;
    public final long A01;
    public final X6 A02;
    public final C3361Hz A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A05;
        String r1 = r2[2];
        String r9 = r2[4];
        if (r1.charAt(21) == r9.charAt(21)) goto L11;
        String[] r10 = A05;
        r10[6] = "6nR4pRT1Z5KTQHbqvhpghrBhlvQkSoKV";
        r10[5] = "SkXTa4uQceGhkSQtr6wVij7rDC15CMq5";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 67);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A04 = new byte[]{66, 79, 56};
    }

    static {
        A05 = new String[]{"zdP8mq1V4qx9ZCdsfAD4NG7cLFVpQAAe", "koAkuIv", "fyRTvmHGGGsRl9BV6D3JToZwd0QymLEV", "Ol6FmQC", "pWzJ4KWOtVeOprDRKRooJjLfCIz1i7Yl", "FaGWZpOEFJ3DEiDU22ljd64Ld5pUV9HD", "txEKQBUTk3v9kOkzxdvVTnLo1IME9gDG", "VQ1knBpCfCAoSCLl3kVfN2N5wBdN5LBp"};
        A01();
        A06 = new X8();
        A07 = IF.A08(A00(0, 3, 72));
    }

    public X7() {
        this(0);
    }

    public X7(long r3) {
        this.A01 = r3;
        this.A02 = new X6(true);
        this.A03 = new C3361Hz(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r5) {
        this.A02.A4p(r5, new DC(0, 1));
        r5.A5Y();
        r5.AFi(new C3750Xj(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r6, C3223Bz r7) throws IOException, InterruptedException {
        int r1 = r6.read(this.A03.A00, 0, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        if (r1 != (-1)) goto L5;
        return -1;
    L5:
        this.A03.A0Y(0);
        this.A03.A0X(r1);
        if (this.A00 == true) goto L8;
        this.A02.ADt(this.A01, true);
        this.A00 = true;
    L8:
        this.A02.A4R(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r2, long r4) {
        this.A00 = false;
        this.A02.AFg();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r10) throws IOException, InterruptedException {
        C3361Hz r5 = new C3361Hz(10);
        C3360Hy r4 = new C3360Hy(r5.A00);
        int startPosition = 0;
    L3:
        r10.ADv(r5.A00, 0, 10);
        r5.A0Y(0);
        if (r5.A0G() != A07) goto L5;
        r5.A0Z(3);
        int r1 = r5.A0D();
        startPosition = startPosition + (r1 + 10);
        r10.A3W(r1);
        goto L3
    L5:
        r10.AFM();
        r10.A3W(startPosition);
        int syncBytes = startPosition;
        int validFramesCount = 0;
        int r2 = 0;
    L6:
        r10.ADv(r5.A00, 0, 2);
        r5.A0Y(0);
        int headerPosition = 65526 & r5.A0I();
        if (headerPosition != 65520) goto L8;
        r2 = r2 + 1;
        if (r2 >= 4) goto L15;
    L18:
        r10.ADv(r5.A00, 0, 4);
        r4.A07(14);
        int headerPosition2 = r4.A04(13);
        if (headerPosition2 <= 6) goto L20;
        r10.A3W(headerPosition2 - 6);
        validFramesCount = validFramesCount + headerPosition2;
        goto L6
    L20:
        return false;
    L15:
        if (validFramesCount <= 188) goto L18;
        return true;
    L8:
        r2 = 0;
        validFramesCount = 0;
        r10.AFM();
        syncBytes = syncBytes + 1;
        int headerPosition3 = syncBytes - startPosition;
        if (headerPosition3 >= 8192) goto L10;
        r10.A3W(syncBytes);
        goto L6
    L10:
        return false;
    }
}
