package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TO implements PA {
    public static String[] A01;
    public final /* synthetic */ B3 A00;

    static {
        A01 = new String[]{"6yggy6FybIGdpRI3DS4WW7tepofNToAb", "S31T", "6c9TLBINpg88iNq3FN91R7CLNtwRad1Y", "KO9xH89jeqlfoBWqanAkWeIk6", "Nb", "H8x5nkbl4f4vnuHtgVHSbcMNz2PttDfe", "4EAz2KWUcZm47ms6fC2V4lG5QKy6fuwF", "irLDgKcBEUkOpCO6O7enribbBgc8M1cm"};
    }

    public TO(B3 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final void ACl() {
        if (B3.A01(this.A00) == null) goto L10;
        C5V r3 = B3.A01(this.A00);
        if (A01[3].length() == 31) goto L9;
        String[] r2 = A01;
        r2[2] = "qWd9M7aPSc5J80x3mh41N2lFPraENDEh";
        r2[0] = "SOgg4EmIRdcOctH3bkV9tPeItLg7Yf7i";
        r3.finish(13);
        return;
    L9:
        throw new RuntimeException();
    }
}
