package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3928bo implements AnonymousClass03<String> {
    public C3928bo() {
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass03
    public final AnonymousClass02<String> A3M(File r4, C0L r5) {
        String r2 = C0M.A05(r4);
        if (r2 == null) goto L7;
        boolean r1 = true;
    L6:
        return new AnonymousClass02(r1, r2);
    L7:
        r1 = false;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass03
    public final void A4U(File r1, C0L r2) {
    }
}
