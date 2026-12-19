package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DA {
    public final int A00;
    public final String A01;
    public final List<D9> A02;
    public final byte[] A03;

    public DA(int r2, String r3, List<D9> r4, byte[] r5) {
        this.A00 = r2;
        this.A01 = r3;
        if (r4 != null) goto L7;
        List<D9> r0 = Collections.emptyList();
    L5:
        this.A02 = r0;
        this.A03 = r5;
        return;
    L7:
        r0 = Collections.unmodifiableList(r4);
        goto L5
    }
}
