package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FX extends AbstractC3884b6 {
    public final C3780Yn A00;
    public final JR A01;

    public FX(C3780Yn r1, C3C r2, List<V2> r3, JR r4) {
        super(r2, r3, r1);
        this.A00 = r1;
        if (r4 == null) goto L6;
    L4:
        this.A01 = r4;
        return;
    L6:
        r4 = new JR();
        goto L4
    }

    private final UR A01(ViewGroup r4, int r5) {
        return new UR(new MI(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ AnonymousClass56 A0C(ViewGroup r2, int r3) {
        return A01(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ void A0D(AnonymousClass56 r1, int r2) {
        A0H((UR) r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3884b6
    public final void A0H(UR r4, int r5) {
        super.A0H(r4, r5);
        MI r2 = (MI) r4.A0j();
        A0F(r2.getImageCardView(), r5);
        if (this.A01.get(r5) == null) goto L5;
        r2.setTitle(this.A01.get(r5).getAdHeadline());
        r2.setSubtitle(this.A01.get(r5).getAdLinkDescription());
        r2.setButtonText(this.A01.get(r5).getAdCallToAction());
    L5:
        V2 r1 = this.A01.get(r5);
        ArrayList r0 = new ArrayList();
        r0.add(r2);
        r1.A1O(r2, r2, r0);
    }
}
