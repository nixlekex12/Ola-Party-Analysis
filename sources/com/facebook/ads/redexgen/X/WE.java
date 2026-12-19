package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WE implements InterfaceC3300Fo {
    public final long[] A00;
    public final C3299Fn[] A01;

    public WE(C3299Fn[] r1, long[] r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r4) {
        int r1 = IF.A0B(this.A00, r4, true, false);
        if (r1 == (-1)) goto L7;
        C3299Fn r0 = this.A01[r1];
        if (r0 == null) goto L7;
        return Collections.singletonList(r0);
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r3) {
        boolean r1 = true;
        if (r3 < 0) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r3 >= this.A00.length) goto L9;
    L7:
        AbstractC3336Ha.A03(r1);
        return this.A00[r3];
    L9:
        r1 = false;
        goto L7
    L10:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r3) {
        int r1 = IF.A0A(this.A00, r3, false, false);
        int index = this.A00.length;
        if (r1 >= index) goto L5;
        return r1;
    L5:
        return -1;
    }
}
