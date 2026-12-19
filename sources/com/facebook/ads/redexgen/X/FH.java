package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FH extends AbstractC3668Ub<C3858ag> {
    public static String[] A00;

    static {
        A00 = new String[]{"ByMq6MLqhjUJsdWB3RBIp", "zuOr3", "msyHKBX3wHVeYE5obxbctQprcgEzI02t", "I3sOgeRwcNYGF4oixOV5Q17", "dcB", "ibtCqc8qysdz0E5AMIDmPhuL1XZA", "mNtKCg4kzaH6sXUtb2oDuqx2", "ObFvkEusatMYzjWaq72f4FkWXHrQjerH"};
    }

    public FH(C3858ag r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        C3858ag r4 = A07();
        if (r4 != null) goto L5;
        return;
    L5:
        C3780Yn r3 = C3858ag.A01(r4);
        String[] r2 = A00;
        String r1 = r2[3];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L13;
        A00[5] = "SiVLKh";
        if (M5.A02(r3) == false) goto L11;
        r4.A07();
        return;
    L11:
        C3858ag.A00(r4).postDelayed(C3858ag.A02(r4), 5000);
        return;
    L13:
        throw new RuntimeException();
    }
}
