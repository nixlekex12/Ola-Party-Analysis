package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3906bS implements AnonymousClass61 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C3901bN A01;
    public final /* synthetic */ C3901bN A02;
    public final /* synthetic */ C8T A03;

    public C3906bS(C3901bN r1, int r2, C8T r3, C3901bN r4) {
        this.A01 = r1;
        this.A00 = r2;
        this.A03 = r3;
        this.A02 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAl() {
        C3901bN.A0E(this.A01, this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass61
    public final void AAm() {
        C3901bN.A00(this.A01).ABw(this.A02, C3386Jb.A00(AdErrorType.NO_FILL));
    }
}
