package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D7 {
    public static byte[] A02;
    public final List<Format> A00;
    public final C4[] A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-107, -70, -62, -83, -72, -75, -80, 108, -81, -72, -69, -65, -79, -80, 108, -81, -83, -68, -64, -75, -69, -70, 108, -71, -75, -71, -79, 108, -64, -59, -68, -79, 108, -68, -66, -69, -62, -75, -80, -79, -80, -122, 108, -17, -2, -2, -6, -9, -15, -17, 2, -9, -3, -4, -67, -15, -13, -17, -69, -60, -66, -58, -4, 11, 11, 7, 4, -2, -4, 15, 4, 10, 9, -54, -2, 0, -4, -56, -46, -53, -45};
    }

    public D7(List<Format> closedCaptionFormats) {
        this.A00 = closedCaptionFormats;
        this.A01 = new C4[closedCaptionFormats.size()];
    }

    public final void A02(long r2, C3361Hz r4) {
        AbstractC3310Fy.A03(r2, r4, this.A01);
    }

    public final void A03(InterfaceC3220Bu r16, DC r17) {
        int r2 = 0;
    L3:
        int i = this.A01.length;
        if (r2 >= i) goto L16;
        r17.A05();
        C4 output = r16.AGi(r17.A03(), 3);
        Format r3 = this.A00.get(r2);
        String r8 = r3.A0O;
        if (A00(43, 19, 86).equals(r8) == false) goto L8;
    L9:
        boolean r7 = true;
    L10:
        AbstractC3336Ha.A05(r7, A00(0, 43, 20) + r8);
        if (r3.A0M == null) goto L14;
        String r9 = r3.A0M;
    L13:
        output.A5n(Format.A08(r9, r8, null, -1, r3.A0D, r3.A0N, r3.A03, null));
        this.A01[r2] = output;
        r2 = r2 + 1;
        goto L3
    L14:
        r9 = r17.A04();
        goto L13
    L8:
        if (A00(62, 19, 99).equals(r8) == true) goto L9;
        r7 = false;
        goto L10
    }
}
