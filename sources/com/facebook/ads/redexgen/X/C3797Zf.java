package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3797Zf implements AnonymousClass59 {
    public final /* synthetic */ AbstractC30464o A00;

    public C3797Zf(AbstractC30464o r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final View A6M(int r2) {
        return this.A00.A0t(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A6O(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A00.A0j(r4) + r2.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A6P(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A00.A0o(r4) - r2.topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A7a() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A7b() {
        return this.A00.A0g();
    }
}
