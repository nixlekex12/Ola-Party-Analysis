package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NA implements View.OnClickListener {
    public static String[] A02;
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U4 A01;

    static {
        A02 = new String[]{"9sVCZE1JzKyNlgcXamStOEuF7vpp11q7", "2ezkH3kSqCf8dvr0XQnySHd1TgVVvlpb", "j6uQAgvGWfRMr40VSzlVsWkcoISldlVB", "dNEMzbO6BFzdIEcJ0MNYA8UShcXW2fNX", "CiFQ7cnsU8a2IY039", "of093nELJxDtvmpwlx40Sj96vTqfYWfZ", "89mnR6KKQKsitukE0pK0FSEAWYYgI9MC", "iqJuIXwOIBXLoaWKOF5L6veUHjclhPcL"};
    }

    public NA(U4 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.A9O();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        String[] r2 = A02;
        String r1 = r2[7];
        String r3 = r2[1];
        if (r1.charAt(23) == r3.charAt(23)) goto L14;
        A02[3] = "erh4HILEwUj6GeiKdMF57q4cd8pDAg7o";
        return;
    L14:
        throw new RuntimeException();
    }
}
