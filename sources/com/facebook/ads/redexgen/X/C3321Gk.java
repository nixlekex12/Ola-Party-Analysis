package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3321Gk {
    public static String[] A04;
    public final int A00;
    public final C3318Gh A01;
    public final Object A02;
    public final AB[] A03;

    static {
        A04 = new String[]{"1e59kXQlLqMkYu", "73uDxCsdQKWLV7ukq8JJdZs18UKd6swo", "mCuMZDHsEtXcrT2f0", "82", "pR5c7vVXcuaoTTpQp", "OeCOW4uYvzA4LVqnaAabDbQ1U", "2mUnq0j6yY0W6wQrn1U3Lg5rNBUJPBqf", "6oWLaazoE5vpCSBDL9uHOzoNvgEAVE9"};
    }

    public C3321Gk(AB[] r2, InterfaceC3317Gg[] r3, Object r4) {
        this.A03 = r2;
        this.A01 = new C3318Gh(r3);
        this.A02 = r4;
        this.A00 = r2.length;
    }

    public final boolean A00(int r2) {
        if (this.A03[r2] == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A01(C3321Gk r4) {
        if (r4 != null) goto L5;
    L6:
        return false;
    L5:
        if (r4.A01.A01 != this.A01.A01) goto L6;
        int i = 0;
    L9:
        if (i >= this.A01.A01) goto L14;
        if (A02(r4, i) == false) goto L12;
        i = i + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    public final boolean A02(C3321Gk r6, int r7) {
        if (r6 != null) goto L5;
        return false;
    L5:
        AB[] r3 = this.A03;
        String[] r2 = A04;
        String r1 = r2[0];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L14;
        String[] r4 = A04;
        r4[0] = "XY11p18RHVDFci";
        r4[3] = "x2";
        if (IF.A0g(r3[r7], r6.A03[r7]) == true) goto L10;
        return false;
    L10:
        if (IF.A0g(this.A01.A00(r7), r6.A01.A00(r7)) == false) goto L16;
        return true;
    L16:
        return false;
    L14:
        throw new RuntimeException();
    }
}
