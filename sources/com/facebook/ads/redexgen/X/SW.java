package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SW implements InterfaceC3527Oq {
    public static String[] A02;
    public final /* synthetic */ C3552Pp A00;
    public final /* synthetic */ SV A01;

    static {
        A02 = new String[]{"z07VqEjGvJ", "HVUavbLQzawZdZVBJZvs2mdfMmVurwko", "OXCJr9QWCT6iNhGP7b2SKXpA8jzUGtxO", "XfWPaMhvYm", "d0mI5Otk4DkPTVLBqA06pYB2qhxVYO4x", "4lS6eLthtLYEvbxsvILcFz16jeQVP", "9TNy9PrFUeRgfy9Rk5pKZK4U", "r8zM3TRfMT7OJmVxj71ND5jlCBdKG"};
    }

    public SW(SV r1, C3552Pp r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3527Oq
    public final void AAn() {
        if (this.A00.A02() != 0) goto L8;
        RE r3 = SV.A08(this.A01);
        String[] r2 = A02;
        String r1 = r2[3];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L12;
        String[] r4 = A02;
        r4[3] = "rJocaZsUv9";
        r4[6] = "3nzpDtzjz9tePwbisyAfJiul";
        r3.A0U();
        goto L8
    L12:
        throw new RuntimeException();
    L8:
        if (SV.A09(this.A01) == null) goto L13;
        SV.A09(this.A01).A0U();
        return;
    }
}
