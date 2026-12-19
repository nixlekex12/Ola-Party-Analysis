package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GU implements Comparator<Format> {
    public GU() {
    }

    public /* synthetic */ GU(GT r1) {
        this();
    }

    private final int A00(Format r3, Format r4) {
        return r4.A04 - r3.A04;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Format r2, Format r3) {
        return A00(r2, r3);
    }
}
