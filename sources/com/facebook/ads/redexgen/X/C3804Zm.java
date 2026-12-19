package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3804Zm extends C4Y {
    public C3804Zm(AbstractC30464o r2) {
        super(r2, null);
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A06() {
        return this.A02.A0h();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A07() {
        return this.A02.A0h() - this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A08() {
        return this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A09() {
        return this.A02.A0i();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0A() {
        return this.A02.A0e();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0B() {
        return (this.A02.A0h() - this.A02.A0e()) - this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0C(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A02.A0n(r4) + r2.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0D(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return (this.A02.A0m(r4) + r2.leftMargin) + r2.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0E(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return (this.A02.A0l(r4) + r2.topMargin) + r2.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0F(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A02.A0k(r4) - r2.leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0G(View r4) {
        this.A02.A1E(r4, true, this.A01);
        return this.A01.right;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final int A0H(View r4) {
        this.A02.A1E(r4, true, this.A01);
        return this.A01.left;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final void A0J(int r2) {
        this.A02.A0z(r2);
    }
}
