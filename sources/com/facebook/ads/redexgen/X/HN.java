package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class HN implements S1 {
    public final C3358Hw A00;
    public final S6 A01;

    public HN(C3358Hw r1, S6 r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.S1
    public void A3Z(Map<InterfaceC3598Rj, S6> r3, Map<SyncModifiableBundle, EnumC3608Rt> r4) {
        r3.put(this.A00, this.A01);
    }
}
