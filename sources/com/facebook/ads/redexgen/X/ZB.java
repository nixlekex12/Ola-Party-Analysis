package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZB implements C6U {
    public final List<C3898bK> A00;
    public final /* synthetic */ ZA A01;

    public ZB(ZA r1, List<C3898bK> r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    private void A00() {
        ZA.A00(this.A01).A05(true);
        ZA.A00(this.A01).A02();
        ZA.A00(this.A01).A03(0);
        Iterator<C3898bK> r3 = this.A00.iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        C3898bK r6 = r3.next();
        V2 r4 = new V2(ZA.A01(this.A01), r6, null, V2.A0K(), ZA.A00(this.A01).A01());
        if (r4.A0y() == null) goto L10;
        if (r4.A0y().A0F() == null) goto L10;
        ((AbstractC3859ah) r4.A0y().A0F()).A00(r4);
    L10:
        ZA.A00(this.A01).A04(new NativeAd(ZA.A01(this.A01), r4));
        goto L4
    L11:
        KK.A00(new ZC(this));
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        A00();
    }
}
