package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3929bp implements AnonymousClass03<File> {
    public C3929bp() {
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass03
    public final AnonymousClass02<File> A3M(File r4, C0L r5) {
        if (r4.exists() == false) goto L7;
        return new AnonymousClass02(true, r4);
    L7:
        return new AnonymousClass02(false, null);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass03
    public final void A4U(File r1, C0L r2) {
    }
}
