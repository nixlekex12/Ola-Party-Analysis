package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XK implements C1 {
    public final /* synthetic */ XJ A00;

    public XK(XJ r1) {
        this.A00 = r1;
    }

    public /* synthetic */ XK(XJ r1, C3231Ci r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return XJ.A08(this.A00).A03(XJ.A05(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long granule) {
        if (granule == 0) goto L5;
        long r3 = XJ.A08(this.A00).A04(granule);
        XJ r0 = this.A00;
        return new C0(new C2(granule, XJ.A06(r0, XJ.A04(r0), r3, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)));
    L5:
        return new C0(new C2(0, XJ.A04(this.A00)));
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }
}
