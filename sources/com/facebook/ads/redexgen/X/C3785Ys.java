package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ys, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3785Ys extends KT {
    public final /* synthetic */ C6U A00;
    public final /* synthetic */ C6V A01;
    public final /* synthetic */ C30856c A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C3785Ys(C30856c r1, ArrayList r2, C6V r3, C6U r4, ArrayList r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A00 = r4;
        this.A04 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        AtomicBoolean r4 = C30856c.A0E(this.A03);
        if ((C30856c.A07(this.A02) instanceof C3780Yn) == false) goto L9;
        C3780Yn r2 = (C3780Yn) C30856c.A07(this.A02);
        if (this.A01.A00 != (-1)) goto L13;
        if (r4.get() == false) goto L11;
        r2.A0E().A48(C3438Lf.A01(C30856c.A00(this.A02)));
        goto L9
    L11:
        r2.A0E().A46(C3438Lf.A01(C30856c.A00(this.A02)));
        goto L9
    L13:
        if (r4.get() == false) goto L15;
        r2.A0E().A49(C3438Lf.A01(C30856c.A00(this.A02)), this.A01.A00);
        goto L9
    L15:
        r2.A0E().A47(C3438Lf.A01(C30856c.A00(this.A02)), this.A01.A00);
    L9:
        C30856c.A01(this.A02).post(new C3786Yt(this, r4));
        C30856c.A0E(this.A04);
    }
}
