package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3617Sc implements InterfaceC3529Os {
    public final /* synthetic */ C3616Sb A00;

    public C3617Sc(C3616Sb r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3529Os
    public final void ADb(View r3) {
        if (this.A00.A09 == false) goto L6;
        this.A00.A07 = false;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3529Os
    public final void ADd(View r3) {
        TS r4 = (TS) r3;
        r4.A16();
        if (this.A00.A09 == false) goto L6;
        this.A00.A07 = true;
    L6:
        if (this.A00.A04.A0Z() == true) goto L8;
        return;
    L8:
        if (((Integer) r4.getTag(-1593835536)).intValue() != 0) goto L12;
        this.A00.A04.A0U();
        return;
    }
}
