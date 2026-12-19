package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SX extends RD {
    public static String[] A06;
    public final /* synthetic */ J2 A00;
    public final /* synthetic */ C3439Lg A01;
    public final /* synthetic */ C3552Pp A02;
    public final /* synthetic */ SV A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    static {
        A06 = new String[]{"9EcwbXL", "xSjvPMkgWWioBuUjephCpzaMcXmM2sD", "H", "Z0OwbQNEejaaYPjBGD9d9AX", "LifEXsQyKShCOMizwIOXiweZ0", "XJXBCYBKjtegaNwUZmi8zWUKmanAO", "UJgIUi3fLAa", "b39pUeydvHz6vxm1zIrt3qO8a47iYX"};
    }

    public SX(SV r1, String r2, C3552Pp r3, J2 r4, Map r5, C3439Lg r6) {
        this.A03 = r1;
        this.A04 = r2;
        this.A02 = r3;
        this.A00 = r4;
        this.A05 = r5;
        this.A01 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        if (SV.A08(this.A03).A0Z() == true) goto L14;
        String r3 = this.A04;
        if (A06[0].length() != 7) goto L7;
        A06[7] = "G0eOJNFPtps4qsYKpGpuAXPxSINW56";
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return;
    L11:
        if (SV.A03(this.A03).get(this.A02.A02()) == true) goto L16;
        this.A00.A9g(this.A04, new C3493Ni(this.A05).A03(SV.A09(this.A03)).A02(this.A01).A05());
        C1U.A07(SV.A04(this.A03), SV.A07(this.A03));
        SV.A03(this.A03).put(this.A02.A02(), true);
        return;
    L16:
        return;
    L7:
        throw new RuntimeException();
    }
}
