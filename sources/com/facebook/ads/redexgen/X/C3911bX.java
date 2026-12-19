package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3911bX extends AbstractC29370h {
    public static byte[] A01;
    public static final String A02 = null;
    public final Uri A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{88, 115, 123, 126, 119, 118, 50, -122, -127, 50, -127, -126, 119, -128, 50, 126, 123, -128, 125, 50, -121, -124, 126, 76, 50};
    }

    static {
        A01();
        A02 = C3911bX.class.getSimpleName();
    }

    public C3911bX(C3780Yn r1, J2 r2, String r3, Uri r4) {
        super(r1, r2, r3);
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29370h
    public final EnumC29360g A0C() {
        C3428Kv.A0D(new C3428Kv(), this.A00, this.A00, this.A02);     // Catch: Exception -> L3
    L5:
        return EnumC29360g.A08;
    L3:
        String r0 = A00(0, 25, 17) + this.A00.toString();
        goto L5
    }
}
