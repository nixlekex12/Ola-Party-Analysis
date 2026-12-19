package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3802Zk implements C5D {
    public final /* synthetic */ C3263Eb A00;

    public C3802Zk(C3263Eb r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final void AE9(AnonymousClass56 r2, C30414j r3, C30414j r4) {
        this.A00.A1j(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final void AEB(AnonymousClass56 r2, C30414j r3, C30414j r4) {
        this.A00.A0r.A0Y(r2);
        this.A00.A1k(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final void AED(AnonymousClass56 r2, C30414j r3, C30414j r4) {
        r2.A0X(false);
        if (this.A00.A0C == false) goto L9;
        if (this.A00.A05.A0H(r2, r2, r3, r4) == false) goto L11;
        this.A00.A1M();
        return;
    L11:
        return;
    L9:
        if (this.A00.A05.A0G(r2, r3, r4) == false) goto L12;
        this.A00.A1M();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final void AGo(AnonymousClass56 r4) {
        this.A00.A06.A1D(r4.A0H, this.A00.A0r);
    }
}
