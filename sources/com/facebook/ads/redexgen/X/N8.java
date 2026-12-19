package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N8 implements View.OnClickListener {
    public static String[] A02;
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U4 A01;

    static {
        A02 = new String[]{"0jbDV4SqpRnuIwDLdLhaSwFsy", "4CrQo2YdoWcqlYT3QJHt1izZuISw0o1a", "L1hOW0A7sRjLAVrGrG7yuKVrDUUFxwrZ", "r8z", "jBR", "EADx", "Dw2r3KoKizw7HI548vOXrftmgV6TcaYT", "JzZVJSkZeh7kJVI6l2oDTz"};
    }

    public N8(U4 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.ACI(C2U.A03);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        if (A02[7].length() == 1) goto L14;
        String[] r2 = A02;
        r2[4] = "wzs";
        r2[0] = "95EfxSbyIArn9raLN6CoppC7A";
        return;
    L14:
        throw new RuntimeException();
    }
}
