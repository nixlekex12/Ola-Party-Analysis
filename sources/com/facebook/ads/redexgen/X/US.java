package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class US extends AbstractC30514t {
    public static String[] A01;
    public final /* synthetic */ C30243r A00;

    static {
        A01 = new String[]{"8Yn2PgyedH1iX", "R67HljoZMbsPm0e6EtybvG", "", "R8Pp2uuVTku92bGxcvFWCvwfHASfPd1y", "2y5E80sPhAjkTDK", "Itturke", "abRBLy2wdT4xlnoMDCf2vtSzdY3x1mV2", "QG421Xj1ReSIzqeVHucrcoJTP843GzsJ"};
    }

    public US(C30243r r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30514t
    public final void A0L(C3263Eb r5, int r6) {
        super.A0L(r5, r6);
        C3806Zo linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager != null) goto L5;
        return;
    L5:
        int scrollPosition = linearLayoutManager.A23();
        if (scrollPosition >= 0) goto L8;
        return;
    L8:
        if (this.A00.getAdapter() != null) goto L10;
        return;
    L10:
        if (scrollPosition >= this.A00.getAdapter().A0E()) goto L22;
        MJ r3 = (MJ) r5.A1F(scrollPosition);
        if (A01[1].length() == 0) goto L20;
        String[] r2 = A01;
        r2[5] = "EBOsosi";
        r2[2] = "";
        if (r3 != null) goto L17;
        return;
    L17:
        r3.AFr();
        return;
    L20:
        throw new RuntimeException();
    }
}
