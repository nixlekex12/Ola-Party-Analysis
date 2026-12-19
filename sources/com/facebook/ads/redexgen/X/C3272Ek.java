package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3272Ek {
    public static byte[] A03;
    public static String[] A04;
    public InterfaceC3218Bs A00;
    public final InterfaceC3220Bu A01;
    public final InterfaceC3218Bs[] A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 47);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        String[] r2 = A04;
        String r1 = r2[6];
        String r3 = r2[7];
        if (r1.charAt(23) != r3.charAt(23)) goto L5;
        String[] r4 = A04;
        r4[2] = "BFR1v4rNBeEaqGbowcf";
        r4[5] = "QYASgTnFJ";
        A03 = new byte[]{-52, -61, 6, 18, 24, 15, 7, -61, 21, 8, 4, 7, -61, 23, 11, 8, -61, 22, 23, 21, 8, 4, 16, -47, -17, 16, 15, 6, -63, 16, 7, -63, 21, 9, 6, -63, 2, 23, 2, 10, 13, 2, 3, 13, 6, -63, 6, 25, 21, 19, 2, 4, 21, 16, 19, 20, -63, -55};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"UShKNNFg87kJKFq9zZ4MXrM1TZqBqByP", "bNbNgwYs44UALuoZhh", "UOZFjFwmfZ6Uk9K0z0C", "pvrkJysKsIVU", "ICsDSmeasSqv6BvMkmxncpzNQ0k3b5KN", "yTEFvUo2j", "amPx4bchTjSSxZ8pJApIWlQt7YwmxhXF", "zL4iYMzloDmr1aHfk19k2KMtR5ocnLoy"};
        A01();
    }

    public C3272Ek(InterfaceC3218Bs[] r1, InterfaceC3220Bu r2) {
        this.A02 = r1;
        this.A01 = r2;
    }

    public final InterfaceC3218Bs A02(InterfaceC3219Bt r6, Uri r7) throws IOException, InterruptedException {
        InterfaceC3218Bs r0 = this.A00;
        if (r0 == null) goto L5;
        return r0;
    L5:
        InterfaceC3218Bs[] r4 = this.A02;
        int r3 = r4.length;
        int r2 = 0;
    L6:
        if (r2 >= r3) goto L16;
        InterfaceC3218Bs r1 = r4[r2];
    L12:
        th = move-exception;
        r6.AFM();
        throw th;
    L9:
        if (r1.AGR(r6) == false) goto L11;
        this.A00 = r1;     // Catch: EOFException -> L22 Throwable -> L12
        goto L11
    L15:
        r6.AFM();
    L11:
        r6.AFM();
        r2 = r2 + 1;
    L16:
        InterfaceC3218Bs r5 = this.A00;
        if (r5 == null) goto L21;
        r5.A8o(this.A01);
        return this.A00;
    L21:
        throw new WM(A00(24, 34, 114) + IF.A0S(this.A02) + A00(0, 24, 116), r7);
    }

    public final void A03() {
        if (this.A00 == null) goto L6;
        this.A00 = null;
        return;
    }
}
