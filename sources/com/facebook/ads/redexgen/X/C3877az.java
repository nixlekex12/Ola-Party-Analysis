package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3877az implements InterfaceC29621h {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC3883b5 A01;
    public final /* synthetic */ C3881b3 A02;
    public final /* synthetic */ InterfaceC29621h A03;
    public final /* synthetic */ C29631i A04;
    public final /* synthetic */ C3780Yn A05;
    public final /* synthetic */ EnumSet A06;

    public C3877az(C29631i r1, C3780Yn r2, AbstractC3883b5 r3, C3881b3 r4, int r5, InterfaceC29621h r6, EnumSet r7) {
        this.A04 = r1;
        this.A05 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A03 = r6;
        this.A06 = r7;
    }

    private final void A00() {
        if ((this.A00 + 1) < this.A02.A0s()) goto L5;
        return;
    L5:
        C29631i r1 = this.A04;
        C3780Yn r2 = this.A05;
        EnumSet r3 = this.A06;
        C3881b3 r4 = this.A02;
        C29631i.A07(r1, r2, r3, r4, r4.A0v(this.A00 + 1), this.A00 + 1, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AAe(AdError r2) {
        if (this.A00 != 0) goto L6;
        this.A03.AAe(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AAf() {
        this.A05.A00().AFq(this.A01.A12(), this.A02.A0w());
        if (this.A00 != 0) goto L5;
        this.A03.AAf();
    L5:
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AES() {
        if (this.A00 != 0) goto L6;
        this.A03.AES();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AGm() {
        if (this.A00 != 0) goto L6;
        this.A03.AGm();
        return;
    }
}
