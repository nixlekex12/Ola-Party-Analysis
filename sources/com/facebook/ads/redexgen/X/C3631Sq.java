package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3631Sq implements InterfaceC3540Pd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C3629So A01;

    public C3631Sq(C3629So r1, int r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void AAu() {
        C3629So.A0P(this.A01, false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void ABH(int r2) {
        C3629So.A02(this.A01, r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void ABY(float r2) {
        if (C3629So.A0W(this.A01) == true) goto L6;
        C3629So.A0M(this.A01, r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void AD7(boolean r2) {
        C3629So.A0O(this.A01, r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void ADX(String r3) {
        C3629So.A03(this.A01).A0E().A2z(r3);
        C3629So.A04(this.A01).A43(C3629So.A07(this.A01).A6y());
        C3629So.A0N(this.A01, 3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void AGq() {
        C3629So.A0X(this.A01, false);
        C3629So.A06(this.A01).setProgressImmediate(0.0f);
        C3629So.A06(this.A01).setToolbarActionMode(2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3540Pd
    public final void AGr(float r3) {
        C3629So.A06(this.A01).setProgress(100.0f * r3);
    }
}
