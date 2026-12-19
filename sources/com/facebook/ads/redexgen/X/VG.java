package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VG extends RD {
    public static String[] A01;
    public final /* synthetic */ VE A00;

    static {
        A01 = new String[]{"17VeHKqvAV3iPquTRFV5nkfekqPAOX2Y", "lAWAATHLIf1ZCLkldXz2HdhVco5hUmDN", "zF5", "DmLMY21jiUoRuKlWConaRVpMyfqBnv90", "gnaW18bfkM8k", "Xsqe1WvhzdEOHDRdZu2mXr6vcctMp9sP", "yZ63PHoRBoKgX7qS3XV5e7w7nB", "vlnJSN6CnOAejO47j4gW78Wzdr557VH0"};
    }

    public VG(VE r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A00() {
        if (VE.A04(this.A00) != null) goto L5;
        return;
    L5:
        VE.A04(this.A00).A0W();
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (VE.A04(this.A00) != null) goto L6;
        return;
    L6:
        if (VE.A0L(this.A00) == false) goto L8;
    L14:
        VE.A0P(this.A00, false);
        VE.A0O(this.A00, false);
        return;
    L8:
        if (VE.A0M(this.A00) == false) goto L10;
    L11:
        VE r4 = this.A00;
        QM r3 = QM.A02;
        if (A01[5].charAt(14) == 'd') goto L17;
        A01[3] = "6AVoG9MmguoU1vvLobA8P3uXYnnJUDvb";
        VE.A0H(r4, r3);
        goto L14
    L17:
        throw new RuntimeException();
    L10:
        if (VE.A0N(this.A00) == false) goto L14;
        goto L11
    }
}
