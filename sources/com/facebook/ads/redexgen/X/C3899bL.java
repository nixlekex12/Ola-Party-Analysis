package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3899bL extends KT {
    public final /* synthetic */ C3898bK A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public C3899bL(C3898bK r1, Map r2, Map r3) {
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (TextUtils.isEmpty(C3898bK.A00(this.A00).A0Y()) == true) goto L6;
        HashMap r2 = new HashMap();
        Map<String, String> extraData = this.A02;
        r2.putAll(extraData);
        Map<String, String> extraData2 = this.A01;
        r2.putAll(extraData2);
        C3898bK.A01(this.A00).A09().AA4(C3898bK.A00(this.A00).A0Y(), r2);
        return;
    }
}
