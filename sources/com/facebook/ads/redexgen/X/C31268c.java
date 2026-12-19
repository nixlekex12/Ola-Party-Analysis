package com.facebook.ads.redexgen.X;

import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31268c {
    public final double A00;
    public final double A01;
    public final String A02;

    public C31268c() {
        this.A01 = System.currentTimeMillis() / 1000.0d;
        this.A02 = UUID.randomUUID().toString();
        this.A00 = Math.random();
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }
}
