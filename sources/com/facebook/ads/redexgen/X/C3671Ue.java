package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3671Ue implements LU {
    public final LT A00;
    public final LU A01;

    public C3671Ue(LU r2, int r3, int r4) {
        this.A01 = r2;
        this.A00 = new LT(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void AE8(String r3) {
        this.A00.A04(r3);
        if (this.A00.A02() != null) goto L5;
        return;
    L5:
        if (LW.A09(this.A00) == false) goto L9;
        this.A01.AE8(this.A00.A02());
        return;
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void flush() {
        this.A00.A03();
    L4:
        if (this.A00.A02() == null) goto L9;
        if (LW.A09(this.A00) == false) goto L8;
        this.A01.AE8(this.A00.A02());
    L8:
        this.A00.A03();
        goto L4
    }
}
