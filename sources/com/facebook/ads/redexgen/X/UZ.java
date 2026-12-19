package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UZ extends KT {
    public static String[] A02;
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ M1 A01;

    static {
        A02 = new String[]{"r", "tRYI", "7UJuVMqBcP2QEoAe5I9ReZPElv0qEy55", "leQvAr8Bdm", "IrxDcEzjLLQBxw", "x58zC904VQqUCNnuzCjkyAfM", "58DZzAqOGTGaE", "1xO3"};
    }

    public UZ(M1 r1, DialogInterface r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (UY.A01(this.A01.A01) == null) goto L5;
        UY.A01(this.A01.A01).ADz(K9.A03(UY.A00(this.A01.A01)), new RY().A05(UY.A04(this.A01.A01, this.A01.A00.getText().toString())).A08());
    L5:
        DialogInterface r3 = this.A00;
        if (A02[6].length() != 13) goto L8;
        A02[6] = "1hADnGgCLejuT";
        r3.cancel();
        return;
    L8:
        throw new RuntimeException();
    }
}
