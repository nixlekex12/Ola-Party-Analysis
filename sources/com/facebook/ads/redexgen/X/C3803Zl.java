package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3803Zl extends C4Y {
    public C3803Zl(AbstractC30464o r2) {
        super(r2, null);
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A06() {
        return this.A02.A0X();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A07() {
        return this.A02.A0X() - this.A02.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A08() {
        return this.A02.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A09() {
        return this.A02.A0Y();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0A() {
        return this.A02.A0g();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0B() {
        return (this.A02.A0X() - this.A02.A0g()) - this.A02.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0C(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A02.A0j(r4) + r2.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0D(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return (this.A02.A0l(r4) + r2.topMargin) + r2.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0E(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return (this.A02.A0m(r4) + r2.leftMargin) + r2.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0F(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A02.A0o(r4) - r2.topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0G(View r4) {
        this.A02.A1E(r4, true, this.A01);
        return this.A01.bottom;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0H(View r4) {
        this.A02.A1E(r4, true, this.A01);
        return this.A01.top;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final void A0J(int r2) {
        this.A02.A10(r2);
    }
}
