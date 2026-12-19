package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3722Wh implements DY {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 87);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-61, -10, -10, -25, -17, -14, -10, -25, -26, -94, -10, -15, -94, -27, -12, -25, -29, -10, -25, -94, -26, -25, -27, -15, -26, -25, -12, -94, -24, -15, -12, -94, -9, -16, -11, -9, -14, -14, -15, -12, -10, -25, -26, -94, -24, -15, -12, -17, -29, -10, 8, 23, 23, 19, 16, 10, 8, 27, 16, 22, 21, -42, 16, 11, -38, -39, -24, -24, -28, -31, -37, -39, -20, -31, -25, -26, -89, -16, -91, -35, -27, -21, -33, -72, -57, -57, -61, -64, -70, -72, -53, -64, -58, -59, -122, -49, -124, -54, -70, -53, -68, -118, -116};
    }

    public C3722Wh() {
    }

    @Override // com.facebook.ads.redexgen.X.DY
    public final DW A4Y(Format r5) {
        String r3 = r5.A0O;
        switch(r3.hashCode()) {
            case -1248341703: goto L15;
            case 1154383568: goto L12;
            case 1652648887: goto L9;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            default: goto L7;
        };
    L7:
        throw new IllegalArgumentException(A00(0, 50, 43));
    L18:
        return new C3718Wa();
    L20:
        return new C3721Wf();
    L22:
        return new C3719Wd();
    L9:
        if (r3.equals(A00(83, 20, 0)) == false) goto L4;
        r0 = 2;
        goto L5
    L12:
        if (r3.equals(A00(65, 18, 33)) == false) goto L4;
        r0 = 1;
        goto L5
    L15:
        if (r3.equals(A00(50, 15, 80)) == false) goto L4;
        r0 = 0;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.DY
    public final boolean AGf(Format r5) {
        String r3 = r5.A0O;
        String mimeType = A00(50, 15, 80);
        if (mimeType.equals(r3) == true) goto L8;
        String mimeType2 = A00(65, 18, 33);
        if (mimeType2.equals(r3) == true) goto L8;
        String mimeType3 = A00(83, 20, 0);
        if (mimeType3.equals(r3) == true) goto L8;
        return false;
    L8:
        return true;
    }
}
