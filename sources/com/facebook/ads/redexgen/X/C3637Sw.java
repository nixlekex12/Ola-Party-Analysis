package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3637Sw extends RD {
    public final /* synthetic */ AbstractC3633Ss A00;

    public C3637Sw(AbstractC3633Ss r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (this.A00.A06.A07() == true) goto L8;
        this.A00.A06.A05();
        if (TextUtils.isEmpty(this.A00.A01.A12()) == true) goto L9;
        Map<String, String> r2 = new C3493Ni().A03(this.A00.A0A).A02(this.A00.A06).A04(this.A00.A01.A0O()).A05();
        this.A00.A04.A9g(this.A00.A01.A12(), r2);
        C1U.A07(this.A00.A01.A0y(), this.A00.A03);
        this.A00.A03.A0E().A2k();
        C2O.A00(this.A00.A01.A0N());
        this.A00.A08.A43(this.A00.A09.A7B());
        return;
    L9:
        return;
    }
}
