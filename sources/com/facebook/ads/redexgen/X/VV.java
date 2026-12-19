package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VV extends KT {
    public static String[] A01;
    public final /* synthetic */ VT A00;

    static {
        A01 = new String[]{"Ghau2wrk1frvp21ETj6mp24XqInrZhWz", "17fIRlTyn5cqQeNpKhzMID", "pR32sk291HY6M3I9Rqv7DOtrmJFLMHGG", "lklFRXjqHO02dLIfiJk5MunT6DW2lX4u", "pu6rG6tzkOYAls8kWhwJFGkhlkg8qDKn", "lnKlSHHeiiV2wTMqAgm3Jfjv4MIuVQTY", "NrilDOC5Woxhobx5Zl8i48KFnKR1bBLL", "sE8NFlpROkCeKIAQdfQPoEsulpgCWNDW"};
    }

    public VV(VT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        VT.A00(this.A00);
        if (VT.A01(this.A00) > 0) goto L12;
    L5:
        this.A00.A0B();
        String[] r2 = A01;
        String r1 = r2[5];
        String r3 = r2[6];
        if (r1.charAt(14) == r3.charAt(14)) goto L10;
        String[] r4 = A01;
        r4[5] = "LjJXLz5e9h3DI08dt7Kr5SwInwXqLWiO";
        r4[6] = "Pc0bl4Jkvuydlkjlb12SvYG2JTb7UQAm";
        return;
    L10:
        throw new RuntimeException();
    L12:
        Thread.sleep(VT.A01(this.A00));     // Catch: InterruptedException -> L11
        goto L5
    }
}
