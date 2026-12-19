package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SD extends KT {
    public static String[] A04;
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ SA A02;
    public final /* synthetic */ RB A03;

    static {
        A04 = new String[]{"pUIboC8CwdUMtM1tPR8iEtPz8p", "ladzvmq", "gZiIZXhhpFNWaRiPv", "vQtAVDGFp8M", "7j30UYRlUEXcM4Kd2wK", "XchzO9Mtzl1GyvdPdWlZd1J0iwZmFx3H", "VTwPVxpRcW0", "YPnzN72MuP4y3lnuBhqZ0NoSyY"};
    }

    public SD(SA r1, RB r2, int r3, int r4) {
        this.A02 = r1;
        this.A03 = r2;
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (this.A03 != RB.A07) goto L7;
        SA.A0O(this.A02, J9.A0q);
        SA.A08(this.A02).A0E().A38();
        SA.A09(this.A02).A02(SA.A0C());
        return;
    L7:
        if (this.A03 != RB.A03) goto L9;
        SA.A0O(this.A02, J9.A0l);
        SA.A0U(this.A02, true);
        SA.A09(this.A02).A02(SA.A0A());
        SA.A0N(this.A02, this.A00);
        return;
    L9:
        RB r6 = this.A03;
        RB r5 = RB.A06;
        String[] r2 = A04;
        String r1 = r2[0];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L12;
        A04[5] = "Wlqb3PCyph61UkVVxo7ng7VZa1hYfmo4";
        if (r6 != r5) goto L17;
        SA.A0O(this.A02, J9.A0k);
        SA.A08(this.A02).A0E().A30();
        SA.A0U(this.A02, true);
        SA.A07(this.A02).removeCallbacksAndMessages(null);
        C31418r r3 = SA.A09(this.A02);
        int r4 = this.A01;
        r3.A02(new C9H(r4, r4));
        SA.A0N(this.A02, this.A01);
        return;
    L17:
        if (this.A03 != RB.A0A) goto L23;
        if (C3369Ih.A1W(SA.A08(this.A02)) == false) goto L21;
        SA.A08(this.A02).A0A().ADg();
    L21:
        SA.A0O(this.A02, J9.A0o);
        SA.A08(this.A02).A0E().A3F();
        SA.A09(this.A02).A02(SA.A0B());
        SA.A07(this.A02).removeCallbacksAndMessages(null);
        SA.A0M(this.A02);
        return;
    L23:
        if (this.A03 != RB.A05) goto L26;
        SA.A0O(this.A02, J9.A0n);
        SA.A08(this.A02).A0E().A34();
        C31418r r7 = SA.A09(this.A02);
        final int r8 = this.A00;
        r7.A02(new AnonymousClass98(r8));
        SA.A07(this.A02).removeCallbacksAndMessages(null);
        SA.A0N(this.A02, this.A00);
        return;
    L26:
        if (this.A03 != RB.A04) goto L29;
        SA.A0O(this.A02, J9.A0m);
        SA.A08(this.A02).A0E().A31();
        SA.A09(this.A02).A02(SA.A0E());
        SA.A07(this.A02).removeCallbacksAndMessages(null);
        return;
    L29:
        if (this.A03 != RB.A09) goto L36;
        SA.A0O(this.A02, J9.A0k);
        SA.A08(this.A02).A0E().A3A();
        SA.A0U(this.A02, true);
        SA.A07(this.A02).removeCallbacksAndMessages(null);
        SA.A09(this.A02).A02(new C9H(this.A00, this.A01));
        SA.A0N(this.A02, this.A00);
        return;
    L36:
        return;
    L12:
        throw new RuntimeException();
    }
}
