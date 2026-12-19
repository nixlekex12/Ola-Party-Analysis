package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VH implements InterfaceC3492Nh {
    public static String[] A01;
    public final /* synthetic */ VE A00;

    static {
        A01 = new String[]{"PnhhxO44eyGR", "6RYeLXmAClA1SiGKn201px", "WqNcg2MFF", "kFMGwY5yNNV", "mQRpAL1oxGJgw", "Eqf6jMIzeI3tCjJb", "9imsVe3tjkVzhTosgYrmf1lKW7QE2MSM", "NRYl8cTHkwcGHXULnCD2cakkWnkUWd4e"};
    }

    public VH(VE r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3492Nh
    public final void ABh(boolean r5) {
        VE.A08(this.A00).set(r5);
        if (VE.A07(this.A00).get() == true) goto L5;
        return;
    L5:
        if (VE.A03(this.A00) == null) goto L13;
        VE r3 = this.A00;
        String[] r2 = A01;
        String r1 = r2[5];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L11;
        A01[2] = "moHDWw2Q1";
        VE.A03(r3).ACX(r5);
        return;
    L11:
        throw new RuntimeException();
    }
}
