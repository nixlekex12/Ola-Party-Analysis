package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SS extends RD {
    public final /* synthetic */ C9P A00;

    public SS(C9P r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (C9P.A06(this.A00).A07() == true) goto L8;
        C9P r1 = this.A00;
        C9P.A0G(r1, C9P.A06(r1));
        if (TextUtils.isEmpty(C9P.A0A(this.A00)) == true) goto L9;
        Map<String, String> r2 = new C3493Ni().A03(C9P.A08(this.A00)).A02(C9P.A06(this.A00)).A04(C9P.A01(this.A00).A0O()).A05();
        C9P.A05(this.A00).A9g(C9P.A0A(this.A00), r2);
        C1U.A07(C9P.A02(this.A00).A0y(), C9P.A04(this.A00));
        C9P.A04(this.A00).A0E().A2k();
        C2O.A00(C9P.A03(this.A00).A0N());
        return;
    L9:
        return;
    }
}
