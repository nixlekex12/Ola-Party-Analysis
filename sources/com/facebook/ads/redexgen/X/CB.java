package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CB extends WW implements InterfaceC3273El {
    public long A00;
    public boolean A01;
    public final int A02;
    public final int A03;
    public final Uri A04;
    public final InterfaceC3221Bv A05;
    public final InterfaceC3330Gt A06;
    public final Object A07;
    public final String A08;

    public CB(Uri r3, InterfaceC3330Gt r4, InterfaceC3221Bv r5, int r6, String r7, int r8, Object r9) {
        this.A04 = r3;
        this.A06 = r4;
        this.A05 = r5;
        this.A03 = r6;
        this.A08 = r7;
        this.A02 = r8;
        this.A00 = -9223372036854775807L;
        this.A07 = r9;
    }

    public /* synthetic */ CB(Uri r1, InterfaceC3330Gt r2, InterfaceC3221Bv r3, int r4, String r5, int r6, Object r7, C3274Em r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    private void A00(long r8, boolean r10) {
        this.A00 = r8;
        this.A01 = r10;
        A01(new WN(this.A00, this.A01, false, this.A07), null);
    }

    @Override // com.facebook.ads.redexgen.X.WW
    public final void A02() {
    }

    @Override // com.facebook.ads.redexgen.X.WW
    public final void A03(Y6 r4, boolean r5) {
        A00(this.A00, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final WP A4k(C3276Eo r12, InterfaceC3323Gm r13) {
        if (r12.A02 != 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        return new CD(this.A04, this.A06.A4X(), this.A05.A4b(), this.A03, A00(r12), this, r13, this.A08, this.A02);
    L7:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void AAO() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3273El
    public final void AD9(long r4, boolean r6) {
        if (r4 != (-9223372036854775807L)) goto L6;
        r4 = this.A00;
    L6:
        if (this.A00 == r4) goto L8;
    L10:
        A00(r4, r6);
        return;
    L8:
        if (this.A01 != r6) goto L10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3278Eq
    public final void AEa(WP r1) {
        ((CD) r1).A0R();
    }
}
