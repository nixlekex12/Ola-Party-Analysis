package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SM extends AbstractC30344c<SK> {
    public final int A00;
    public final C3780Yn A01;
    public final ViewOnClickListenerC3652Tl A02;
    public final List<String> A03;

    public SM(C3780Yn r1, List<String> screenshotUrls, int r3, ViewOnClickListenerC3652Tl r4) {
        this.A03 = screenshotUrls;
        this.A00 = r3;
        this.A01 = r1;
        this.A02 = r4;
    }

    public static /* synthetic */ ViewOnClickListenerC3652Tl A01(SM r0) {
        return r0.A02;
    }

    private final SK A02(ViewGroup r3, int r4) {
        SL r1 = new SL(this.A01);
        if (C3369Ih.A12(this.A01) == false) goto L6;
        r1.setOnClickListener(new Q6(this));
    L6:
        return new SK(r1);
    }

    private final void A03(SK r6, int r7) {
        String r4 = this.A03.get(r7);
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-2, -1);
        int leftMargin = this.A00;
        int r0 = leftMargin * 4;
        if (r7 != 0) goto L6;
        leftMargin = r0;
    L6:
        if (r7 < (A0E() - 1)) goto L10;
        int r1 = this.A00 * 4;
    L8:
        r3.setMargins(leftMargin, 0, r1, 0);
        r6.A0j().setLayoutParams(r3);
        r6.A0j().A00(r4);
        return;
    L10:
        r1 = this.A00;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ AnonymousClass56 A0C(ViewGroup r2, int r3) {
        return A02(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ void A0D(AnonymousClass56 r1, int r2) {
        A03((SK) r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final int A0E() {
        return this.A03.size();
    }
}
