package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3675Ui implements LU {
    public int A00;
    public final LU A01;
    public final LU A02;

    public C3675Ui(LU r1, int r2, LU r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void AE8(String r2) {
        if (this.A00 <= 0) goto L6;
        this.A01.AE8(r2);
        this.A01.flush();
        this.A00--;
        return;
    L6:
        this.A02.AE8(r2);
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void flush() {
        this.A02.flush();
    }
}
