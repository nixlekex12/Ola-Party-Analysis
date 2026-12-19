package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3752Xl implements C4 {
    public C3752Xl() {
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final void A5n(Format r1) {
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final int AFQ(InterfaceC3219Bt r3, int r4, boolean r5) throws IOException, InterruptedException {
        int r1 = r3.AGM(r4);
        if (r1 != (-1)) goto L8;
        if (r5 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final void AFR(C3361Hz r1, int r2) {
        r1.A0Z(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final void AFS(long r1, int r3, int r4, int r5, C3 r6) {
    }
}
