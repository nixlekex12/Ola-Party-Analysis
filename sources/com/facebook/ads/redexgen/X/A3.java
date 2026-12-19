package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class A3 extends AbstractC3557Pu {
    public static String[] A01;
    public final /* synthetic */ T4 A00;

    static {
        A01 = new String[]{"WHlfg22LQewOceL2LP0nfjs", "MLczN6H9d0ts9YHCrKUbmxW9Pv4xX40Z", "bfgAoKxvo7gEuP52Z2EO408IJ8JPPLb2", "8W4TrLCVwT5pN341HhH6D3mP2byMMwpU", "ScQcjv0hvXE5sqpvLhFnJdo", "ew857MaMURY893GG0hi3zO6RFtTWvxkk", "kzrdBoT0QozH1fOZ2V6a3FXV0JrhAD1i", "6tn8KSSYbJPeTKsUVc3lRKjtLiYgy0EC"};
    }

    public A3(T4 r1) {
        this.A00 = r1;
    }

    private final void A00(C9H r5) {
        T4.A06(this.A00).ABH(T4.A07(this.A00).getDuration());
        if (this.A00.A14() == false) goto L6;
        this.A00.A10();
        return;
    L6:
        T4 r3 = this.A00;
        String[] r2 = A01;
        String r1 = r2[6];
        String r4 = r2[1];
        if (r1.charAt(31) == r4.charAt(31)) goto L10;
        A01[2] = "b2r5SY6tJEDKh19k0rBQmCTxaUfC6Ghy";
        T4.A06(r3).AAu();
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C9H) r1);
    }
}
