package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TX extends KT {
    public static String[] A02;
    public final /* synthetic */ TT A00;
    public final /* synthetic */ boolean A01;

    static {
        A02 = new String[]{"rNojiCX4xbNIivpzxAZD5CGLpZSsB0cf", "gTQMgTVmh4ndJptIt2sMORjeQpSXRBHW", "eFvAsOcf4OUvtKLZ0zJ9A4a6xINuf65M", "zedo6J0UAAprXKggsrFcNuadwxMeMHbQ", "7", "DS8lWC61Mxa3ewGRcwm3azNk9qEARxSc", "rDtiV9g6xH5YbmosdU0JJzpAD7mTk2Ku", "p7bHcfGz1j3c8F8Ipm9kGqYxxb8HylgU"};
    }

    public TX(TT r1, boolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        MB r4 = TT.A0F(this.A00).A08();
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.A01 == false) goto L7;
    L13:
        boolean r0 = false;
    L9:
        r4.setPageDetailsVisible(r0);
        int r3 = this.A00.getCloseButtonStyle();
        String[] r2 = A02;
        String r1 = r2[2];
        String r5 = r2[7];
        if (r1.charAt(24) != r5.charAt(24)) goto L12;
        A02[5] = "wL2nmppPftTmZMu9Z6aXcUYY8F6iliST";
        r4.setToolbarActionMode(r3);
        return;
    L12:
        throw new RuntimeException();
    L7:
        if (r4.A07() == true) goto L13;
        r0 = true;
        goto L9
    }
}
