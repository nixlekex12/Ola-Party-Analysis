package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SP extends RD {
    public final /* synthetic */ J2 A00;
    public final /* synthetic */ C3439Lg A01;
    public final /* synthetic */ C3552Pp A02;
    public final /* synthetic */ SN A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public SP(SN r1, String r2, C3552Pp r3, J2 r4, Map r5, C3439Lg r6) {
        this.A03 = r1;
        this.A04 = r2;
        this.A02 = r3;
        this.A00 = r4;
        this.A05 = r5;
        this.A01 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (SN.A08(this.A03).A0Z() == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.A04) == false) goto L7;
        return;
    L7:
        if (SN.A03(this.A03).get(this.A02.A02()) == true) goto L12;
        this.A00.A9g(this.A04, new C3493Ni(this.A05).A03(SN.A09(this.A03)).A02(this.A01).A05());
        C1U.A07(SN.A04(this.A03), SN.A07(this.A03));
        SN.A03(this.A03).put(this.A02.A02(), true);
        return;
    }
}
