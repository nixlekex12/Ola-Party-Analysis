package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3827aB implements InterfaceC29862f {
    public Drawable A00;
    public final /* synthetic */ AbstractC29852e A01;

    public C3827aB(AbstractC29852e r1) {
        this.A01 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final Drawable A6J() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final AbstractC29852e A6K() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final boolean A7l() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final boolean A8G() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final void AFu(Drawable r2) {
        this.A00 = r2;
        this.A01.setBackgroundDrawable(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final void AG7(int r2, int r3) {
        if (r2 <= this.A01.A01) goto L6;
        AbstractC29852e.A00(this.A01, r2);
    L6:
        if (r3 <= this.A01.A00) goto L9;
        AbstractC29852e.A01(this.A01, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29862f
    public final void AGE(int r6, int r7, int r8, int r9) {
        this.A01.A05.set(r6, r7, r8, r9);
        AbstractC29852e r4 = this.A01;
        AbstractC29852e.A02(r4, r4.A04.left + r6, this.A01.A04.top + r7, this.A01.A04.right + r8, this.A01.A04.bottom + r9);
    }
}
