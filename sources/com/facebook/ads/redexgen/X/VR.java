package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VR extends AbstractC31438t<String> {
    public static String[] A02;
    public final /* synthetic */ C3385Iz A00;
    public final /* synthetic */ VQ A01;

    static {
        A02 = new String[]{"xQVAjQZ1vrbfa69C4j4bPtPCINo3IkZn", "ydI7DitxCMxfM", "bkUQG7GA2aJBb6cDnBq69fsuRMwmnDg2", "9ZusqsfGCdV0r3h5qzrAqFVeGE6w5Mzv", "KydMYgLy4pR1xg0alDIOHDDspqU3nVp3", "1NHCYH4JBFoBoF5f68cVl8q6XKp7AQPh", "vjIjcgdbqXp7yohvgLwdx6SRT3sEICgr", "E8pem93"};
    }

    public VR(VQ r1, C3385Iz r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    private final void A00(String r5) {
        super.A02(r5);
        if (this.A00.A0B() == false) goto L8;
        VQ r3 = this.A01;
        if (A02[6].charAt(8) == '0') goto L10;
        String[] r2 = A02;
        r2[2] = "CcFxoRZkmmrsHogpG32kApsQp2TYxNNh";
        r2[0] = "TzhCUhwXqLUoF7oKc9iRpLTkpZOss8PK";
        VQ.A00(r3).A5C();
        return;
    L10:
        throw new RuntimeException();
    L8:
        VQ.A00(this.A01).A5B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31438t
    public final void A01(int r1, String r2) {
        super.A01(r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31438t
    public final /* bridge */ /* synthetic */ void A02(String r1) {
        A00(r1);
    }
}
