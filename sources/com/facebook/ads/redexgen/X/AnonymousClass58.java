package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.58, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnonymousClass58 {
    public static String[] A05;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    static {
        A05 = new String[]{"IS69BmVCyt3r7rCL06vW", "i2lfi3JYyaWanuhNA9EoVixSZwQkBGPJ", "IP2snh2DbdtJP84nmUNUnat", "M7qM02aMAAjP0VsgCoHzcI67snq6Xoz6", "g2Y2aWNGMjfm3AzRUQfTQ", "z59QBS9AE5GFtdBn17xV89BNaNN5ntVX", "icRlwMXc031dCVyQa9g0z", "JdVLDxEugZkBcdzJI35N90WET0E7DRJI"};
    }

    public AnonymousClass58() {
        this.A00 = 0;
    }

    private final int A00(int r2, int r3) {
        if (r2 <= r3) goto L5;
        return 1;
    L5:
        if (r2 != r3) goto L8;
        return 2;
    L8:
        return 4;
    }

    public final void A01() {
        this.A00 = 0;
    }

    public final void A02(int r2) {
        this.A00 |= r2;
    }

    public final void A03(int r1, int r2, int r3, int r4) {
        this.A04 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A01 = r4;
    }

    public final boolean A04() {
        int r2 = this.A00;
        if ((r2 & 7) != 0) goto L5;
    L7:
        int r3 = this.A00;
        int r4 = r3 & 112;
        String[] r5 = A05;
        String r1 = r5[5];
        String r6 = r5[7];
        if (r1.charAt(13) != r6.charAt(13)) goto L10;
        A05[0] = "xw0gZhFc6GA1WyK2bJob";
        if (r4 != 0) goto L14;
    L16:
        int r7 = this.A00;
        if ((r7 & 1792) != 0) goto L19;
    L21:
        int r8 = this.A00;
        if ((r8 & 28672) != 0) goto L24;
        return true;
    L24:
        if ((r8 & (A00(this.A01, this.A03) << 12)) != 0) goto L28;
        return false;
    L28:
        return true;
    L19:
        if ((r7 & (A00(this.A01, this.A04) << 8)) != 0) goto L21;
        return false;
    L14:
        if ((r3 & (A00(this.A02, this.A03) << 4)) != 0) goto L16;
        return false;
    L10:
        throw new RuntimeException();
    L5:
        if ((r2 & (A00(this.A02, this.A04) << 0)) != 0) goto L7;
        return false;
    }
}
