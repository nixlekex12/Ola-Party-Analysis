package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class HT implements S1 {
    public final EnumC3608Rt A00;
    public final AnonymousClass74 A01;

    public HT(AnonymousClass74 r1, EnumC3608Rt r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.S1
    public void A3Z(Map<InterfaceC3598Rj, S6> r3, Map<SyncModifiableBundle, EnumC3608Rt> r4) {
        r4.put(null, this.A00);
    }
}
