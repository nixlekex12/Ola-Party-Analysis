package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31057c {
    public final AtomicBoolean A00;

    public C31057c() {
        this.A00 = new AtomicBoolean(false);
    }

    public final void A00(boolean r2) {
        this.A00.set(r2);
    }

    public final boolean A01() {
        return this.A00.get();
    }
}
