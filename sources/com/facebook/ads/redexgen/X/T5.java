package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T5 implements L8 {
    public final /* synthetic */ T4 A00;

    public T5(T4 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        T4.A06(this.A00).ABH(T4.A03(this.A00));
        T4.A06(this.A00).AAu();
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r3) {
        float r1 = T4.A03(this.A00) - r3;
        if (T4.A0I(this.A00) == false) goto L11;
        int r0 = 0;
    L5:
        float totalForce = r1 + r0;
        if (T4.A0I(this.A00) == false) goto L10;
        int r2 = T4.A03(this.A00);
    L8:
        float seenTime = r2;
        T4.A06(this.A00).AGr(totalForce / seenTime);
        return;
    L10:
        r2 = T4.A04(this.A00);
        goto L8
    L11:
        r0 = T4.A07(this.A00).getDuration();
        goto L5
    }
}
