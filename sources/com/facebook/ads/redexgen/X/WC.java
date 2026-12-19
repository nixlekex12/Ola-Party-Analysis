package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WC implements InterfaceC3300Fo {
    public static final WC A01 = null;
    public final List<C3299Fn> A00;

    static {
        A01 = new WC();
    }

    public WC() {
        this.A00 = Collections.emptyList();
    }

    public WC(C3299Fn r2) {
        this.A00 = Collections.singletonList(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r4) {
        if (r4 < 0) goto L7;
        return this.A00;
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r3) {
        if (r3 != 0) goto L6;
        boolean r0 = true;
    L4:
        AbstractC3336Ha.A03(r0);
        return 0;
    L6:
        r0 = false;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r4) {
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return -1;
    }
}
