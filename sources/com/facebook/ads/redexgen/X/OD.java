package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OD implements Runnable {
    public final /* synthetic */ C1U A00;
    public final /* synthetic */ OG A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OD(OG r1, String r2, C1U r3, String r4) {
        this.A01 = r1;
        this.A03 = r2;
        this.A00 = r3;
        this.A02 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L24;
        return;
    L24:
    L21:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (OG.A07(this.A01) == true) goto L9;
        return;
    L9:
        boolean r4 = false;
        OG.A08(this.A01, false);     // Catch: Throwable -> L21
        Activity r3 = OG.A00(this.A01).A0D();     // Catch: Throwable -> L21
        boolean r2 = false;
        if (Build.VERSION.SDK_INT < 24) goto L16;
        if (r3 != null) goto L13;
    L15:
        r2 = r4;
        goto L16
    L13:
        if (r3.isInMultiWindowMode() == false) goto L15;
        r4 = true;
    L16:
        if (r2 == false) goto L18;
    L19:
        OG.A04(this.A01, this.A03, this.A00, this.A02);     // Catch: Throwable -> L21
        return;
    L18:
        if (C3422Kp.A00().A03() == false) goto L19;
    }
}
