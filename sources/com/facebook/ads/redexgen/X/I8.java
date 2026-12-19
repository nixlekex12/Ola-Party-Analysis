package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class I8 implements Comparator<I9> {
    public I8() {
    }

    private final int A00(I9 r3, I9 r4) {
        if (r3.A00 >= r4.A00) goto L7;
        return -1;
    L7:
        if (r4.A00 >= r3.A00) goto L9;
        return 1;
    L9:
        return 0;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(I9 r2, I9 r3) {
        return A00(r2, r3);
    }
}
