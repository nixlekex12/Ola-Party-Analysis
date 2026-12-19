package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class I7 implements Comparator<I9> {
    public I7() {
    }

    private final int A00(I9 r3, I9 r4) {
        return r3.A01 - r4.A01;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(I9 r2, I9 r3) {
        return A00(r2, r3);
    }
}
