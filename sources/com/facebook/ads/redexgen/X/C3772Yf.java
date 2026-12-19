package com.facebook.ads.redexgen.X;

import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3772Yf extends KT {
    public final /* synthetic */ C3779Ym A00;

    public C3772Yf(C3779Ym r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        Iterator r5 = AnonymousClass84.A02().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        AnonymousClass85 r0 = (AnonymousClass85) r5.next();
        AnonymousClass84.A0B(this.A00, r0.A02(), r0.A00(), r0.A01(), false);
        goto L4
    L6:
        AnonymousClass84.A02().clear();
    }
}
