package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FW extends AbstractC3884b6 {
    public final C3780Yn A00;

    public FW(C3C r1, List<V2> r2, C3780Yn r3) {
        super(r1, r2, r3);
        this.A00 = r3;
    }

    private final UR A01(ViewGroup r3, int r4) {
        return new UR(new MN(this.A00));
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
    public final void A0H(UR r5, int r6) {
        super.A0H(r5, r6);
        MN r3 = (MN) r5.A0j();
        MZ imageView = (MZ) r3.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, r6);
        V2 childAd = this.A01.get(r6);
        childAd.A11().A0K(this.A00);
        childAd.A1N(r3, r3);
    }
}
