package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3209Bj implements V1 {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C3209Bj(NativeAdListener r1, NativeAdBase r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.JH
    public final void AAc() {
        KK.A00(new C3689Ux(this));
    }

    @Override // com.facebook.ads.redexgen.X.JH
    public final void AAg() {
        KK.A00(new C3690Uy(this));
    }

    @Override // com.facebook.ads.redexgen.X.JH
    public final void ABR(C3386Jb r2) {
        KK.A00(new V0(this, r2));
    }

    @Override // com.facebook.ads.redexgen.X.JH
    public final void ACA() {
        KK.A00(new C3688Uw(this));
    }

    @Override // com.facebook.ads.redexgen.X.V1
    public final void ACF() {
        KK.A00(new C3691Uz(this));
    }
}
