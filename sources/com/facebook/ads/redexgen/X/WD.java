package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WD implements InterfaceC3300Fo {
    public final GB A00;
    public final Map<String, GH> A01;
    public final Map<String, GC> A02;
    public final long[] A03;

    public WD(GB r2, Map<String, GH> r3, Map<String, GC> r4) {
        this.A00 = r2;
        this.A02 = r4;
        if (r3 == null) goto L7;
        Map<String, GH> r0 = Collections.unmodifiableMap(r3);
    L5:
        this.A01 = r0;
        this.A03 = r2.A0F();
        return;
    L7:
        r0 = Collections.emptyMap();
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r4) {
        return this.A00.A0D(r4, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r3) {
        return this.A03[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r3) {
        int r1 = IF.A0A(this.A03, r3, false, false);
        int index = this.A03.length;
        if (r1 >= index) goto L5;
        return r1;
    L5:
        return -1;
    }
}
