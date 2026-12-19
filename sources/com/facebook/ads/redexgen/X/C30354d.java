package com.facebook.ads.redexgen.X;

import android.database.Observable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30354d extends Observable<AbstractC30364e> {
    public C30354d() {
    }

    public final void A00() {
        int r1 = this.mObservers.size() - 1;
    L3:
        if (r1 < 0) goto L5;
        ((AbstractC30364e) this.mObservers.get(r1)).A00();
        r1 = r1 - 1;
        goto L3
    }
}
