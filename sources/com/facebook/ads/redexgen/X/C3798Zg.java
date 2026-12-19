package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3798Zg implements AnonymousClass59 {
    public final /* synthetic */ AbstractC30464o A00;

    public C3798Zg(AbstractC30464o r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final View A6M(int r2) {
        return this.A00.A0t(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A6O(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A00.A0n(r4) + r2.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A6P(View r4) {
        C30474p r2 = (C30474p) r4.getLayoutParams();
        return this.A00.A0k(r4) - r2.leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A7a() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass59
    public final int A7b() {
        return this.A00.A0e();
    }
}
