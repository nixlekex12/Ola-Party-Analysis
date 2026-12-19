package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3885b7 implements InterfaceC3492Nh {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC3884b6 A01;
    public final /* synthetic */ V2 A02;

    public C3885b7(AbstractC3884b6 r1, int r2, V2 r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3492Nh
    public final void ABh(boolean r3) {
        if (this.A00 != 0) goto L5;
        this.A02.A1Z(AbstractC3884b6.A04(this.A01));
    L5:
        this.A02.A1c(r3, true);
    }
}
